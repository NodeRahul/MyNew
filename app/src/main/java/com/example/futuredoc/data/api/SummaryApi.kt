package com.example.futuredoc.data.api

import com.example.futuredoc.data.model.SummarizeRequest
import com.example.futuredoc.data.model.SummarizeResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface SummaryApi {
    @POST("summarize")
    suspend fun summarize(@Body body: SummarizeRequest): SummarizeResponse
}
