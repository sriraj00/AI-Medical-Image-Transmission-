package com.example.myapplication.data.model

data class OptimizationResponse(
    val original_size: Double,
    val compressed_size: Double,
    val compression_ratio: Double,
    val bandwidth_mbps: Double,
    val predicted_trend: String,
    val quality_score: Double,
    val processing_time: Double
)
