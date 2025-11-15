package com.example.hardwareshop.repo

import com.example.hardwareshop.network.ApiClient
import com.example.hardwareshop.network.BackendApi
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.File

class VoiceRepository {
    private val api = ApiClient.retrofit.create(BackendApi::class.java)

    suspend fun sendAudioFile(file: File): String? {
        val reqFile = RequestBody.create("audio/wav".toMediaTypeOrNull(), file)
        val part = MultipartBody.Part.createFormData("file", file.name, reqFile)
        val resp = api.stt(part)
        return resp.transcript
    }
}
