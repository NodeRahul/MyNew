package com.example.futuredoc.data.model

data class Document(
    val id: String,
    val title: String,
    val sizeAndDate: String,
    val preview: String,
    val content: String
)

data class SummarizeRequest(val text: String)

data class SummarizeResponse(
    val summary: String,
    val keyPoints: List<String>,
    val keywords: List<String>,
    val readingTime: String
)
