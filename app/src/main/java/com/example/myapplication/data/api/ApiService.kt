package com.example.myapplication.data.api

import com.example.myapplication.data.model.OptimizationResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiService {
    @Multipart
    @POST("optimize")
    suspend fun optimizeImage(
        @Part image: MultipartBody.Part,
        @Part("image_type") imageType: RequestBody
    ): Response<OptimizationResponse>
}
