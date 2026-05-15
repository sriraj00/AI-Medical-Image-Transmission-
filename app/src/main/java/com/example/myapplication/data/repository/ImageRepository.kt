package com.example.myapplication.data.repository

import com.example.myapplication.data.api.RetrofitClient
import com.example.myapplication.data.model.OptimizationResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class ImageRepository {
    private val api = RetrofitClient.apiService

    suspend fun uploadAndOptimize(file: File, type: String): OptimizationResponse? {
        return try {
            val requestFile = file.readBytes().toRequestBody()
            val body = MultipartBody.Part.createFormData("file", file.name, requestFile)
            val typeBody = type.toRequestBody()
            
            val response = api.optimizeImage(body, typeBody)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}
