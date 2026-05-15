package com.example.myapplication.network

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

/**
 * Retrofit API interface for AI-Based Rural Medical Image Transmission Optimization.
 */
interface ApiService {

    /**
     * Uploads a medical image and network parameters to the backend using multipart/form-data.
     * 
     * @param file The image file wrapped as a [MultipartBody.Part]. The name MUST be "file".
     * @param currentSpeedMbps The current network speed as [RequestBody].
     * @param prevSpeedMbps The previous network speed as [RequestBody].
     * @param latencyMs The network latency as [RequestBody].
     * @param fluctuationPercent The network fluctuation as [RequestBody].
     * @return The [ProcessResponse] data.
     */
    @Multipart
    @POST("optimize")
    suspend fun uploadImage(
        @Part file: MultipartBody.Part,
        @Part("current_speed_mbps") currentSpeedMbps: RequestBody,
        @Part("prev_speed_mbps") prevSpeedMbps: RequestBody,
        @Part("latency_ms") latencyMs: RequestBody,
        @Part("fluctuation_percent") fluctuationPercent: RequestBody
    ): Response<ProcessResponse>
}
