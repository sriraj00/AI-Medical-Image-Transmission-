package com.example.myapplication.network

import com.google.gson.annotations.SerializedName

/**
 * Root response from the FastAPI backend.
 */
data class ProcessResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("pipeline_results")
    val pipelineResults: PipelineResults?,
    
    @SerializedName("compressed_image_base64")
    val compressedImageBase64: String?
)

/**
 * Nested metrics inside "pipeline_results"
 */
data class PipelineResults(
    @SerializedName("predicted_bandwidth_category")
    val predictedBandwidth: String? = "Unknown",
    
    @SerializedName("predicted_speed_mbps")
    val predictedSpeedMbps: Double? = 0.0,
    
    @SerializedName("selected_compression")
    val compressionStrategy: String? = "N/A",
    
    @SerializedName("compression_percent")
    val compressionPercentage: Double? = 0.0,
    
    @SerializedName("compression_ratio")
    val compressionRatio: Double? = 1.0,
    
    @SerializedName("quality_score")
    val qualityScore: Double? = 0.0,
    
    @SerializedName("quality_status")
    val qualityStatus: String? = "Unknown",
    
    @SerializedName("upload_time_saved_sec")
    val uploadTimeSavedSeconds: Double? = 0.0
)
