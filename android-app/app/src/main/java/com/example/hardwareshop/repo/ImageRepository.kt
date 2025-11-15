package com.example.hardwareshop.repo

import com.example.hardwareshop.network.ApiClient
import com.example.hardwareshop.network.BackendApi
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File

class ImageRepository {
    private val api = ApiClient.retrofit.create(BackendApi::class.java)

    suspend fun sendImageFile(file: File) = try {
        val reqFile = RequestBody.create("image/jpeg".toMediaTypeOrNull(), file)
        val part = MultipartBody.Part.createFormData("file", file.name, reqFile)
        api.vision(part)
    } catch (e: Exception) {
        null
    }
}
