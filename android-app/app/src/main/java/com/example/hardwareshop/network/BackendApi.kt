package com.example.hardwareshop.network

import okhttp3.MultipartBody
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

data class SttResponse(val transcript: String?)
data class Label(val description: String, val score: Float)
data class VisionResponse(val labels: List<Label>?)

interface BackendApi {
    @Multipart
    @POST("/stt")
    suspend fun stt(@Part file: MultipartBody.Part): SttResponse

    @Multipart
    @POST("/vision")
    suspend fun vision(@Part file: MultipartBody.Part): VisionResponse
}
