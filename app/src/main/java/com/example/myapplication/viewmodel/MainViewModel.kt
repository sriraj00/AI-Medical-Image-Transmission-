package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.OptimizationResponse
import com.example.myapplication.data.repository.ImageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.io.File

class MainViewModel : ViewModel() {
    private val repository = ImageRepository()

    private val _optimizationResult = MutableStateFlow<OptimizationResponse?>(null)
    val optimizationResult = _optimizationResult.asStateFlow()

    private val _isProcessing = MutableStateFlow(false)
    val isProcessing = _isProcessing.asStateFlow()

    fun optimizeImage(file: File, type: String) {
        viewModelScope.launch {
            _isProcessing.value = true
            val result = repository.uploadAndOptimize(file, type)
            _optimizationResult.value = result
            _isProcessing.value = false
        }
    }
}
