package com.example.myapplication.ui.screens.upload

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.network.ProcessResponse
import com.example.myapplication.network.RetrofitClient
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File
import java.io.FileOutputStream

sealed interface UploadUiState {
    object Idle : UploadUiState
    object Loading : UploadUiState
    data class Success(val response: ProcessResponse) : UploadUiState
    data class Error(val message: String) : UploadUiState
}

class MedicalImageViewModel : ViewModel() {
    var uiState: UploadUiState by mutableStateOf(UploadUiState.Idle)
        private set

    fun processImage(context: Context, imageUri: Uri) {
        viewModelScope.launch {
            uiState = UploadUiState.Loading
            try {
                // 1. Safe File creation from URI
                val file = getFileFromUri(context, imageUri)
                if (file == null) {
                    uiState = UploadUiState.Error("Failed to process image file")
                    return@launch
                }
                
                // 2. Create RequestBody for the file
                val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
                
                // 3. IMPORTANT: Field name MUST be "file" for FastAPI UploadFile
                val body = MultipartBody.Part.createFormData("file", file.name, requestFile)

                // 4. Stable RequestBody creation for text parameters
                val textMediaType = "text/plain".toMediaTypeOrNull()
                val currentSpeed = "12.6".toRequestBody(textMediaType)
                val prevSpeed = "10.2".toRequestBody(textMediaType)
                val latency = "120".toRequestBody(textMediaType)
                val fluctuation = "15".toRequestBody(textMediaType)

                // 5. Stable API Call
                val response = RetrofitClient.api.uploadImage(
                    file = body,
                    currentSpeedMbps = currentSpeed,
                    prevSpeedMbps = prevSpeed,
                    latencyMs = latency,
                    fluctuationPercent = fluctuation
                )
                
                if (response.isSuccessful) {
                    val processResponse = response.body()
                    if (processResponse != null) {
                        Log.d("UPLOAD_SUCCESS", "Response: $processResponse")
                        uiState = UploadUiState.Success(processResponse)
                    } else {
                        Log.e("UPLOAD_ERROR", "Response body was null")
                        uiState = UploadUiState.Error("Server returned empty response")
                    }
                } else {
                    val errorMsg = response.errorBody()?.string() ?: "Unknown server error"
                    Log.e("UPLOAD_ERROR", "Error Code: ${response.code()}, Message: $errorMsg")
                    uiState = UploadUiState.Error("Server Error: $errorMsg")
                }
            } catch (e: Exception) {
                // 6. Improved crash debugging with full stack trace
                Log.e("CRASH_ERROR", e.stackTraceToString())
                uiState = UploadUiState.Error("App Error: ${e.localizedMessage}")
            }
        }
    }

    private fun getFileFromUri(context: Context, uri: Uri): File? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri)
            if (inputStream == null) {
                Log.e("UPLOAD_ERROR", "InputStream is null for URI: $uri")
                return null
            }
            
            val file = File(context.cacheDir, "upload_image_${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(file)
            
            inputStream.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }
            file
        } catch (e: Exception) {
            Log.e("FILE_ERROR", "Error copying file: ${e.message}")
            null
        }
    }
    
    fun resetState() {
        uiState = UploadUiState.Idle
    }
}
