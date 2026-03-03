package com.example.futuredoc.data.repo

import com.example.futuredoc.data.api.SummaryApi
import com.example.futuredoc.data.model.Document
import com.example.futuredoc.data.model.SummarizeRequest
import javax.inject.Inject

class DocumentRepository @Inject constructor(
    private val summaryApi: SummaryApi
) {
    fun mockDocuments() = listOf(
        Document("1", "Adobe Design Spec.pdf", "2.1 MB • May 10", "Futuristic typography and spacing guidelines", "Sample PDF content for AI summary."),
        Document("2", "Q2 Strategy.pdf", "1.6 MB • May 03", "Revenue trends and product recommendations", "Second sample PDF content for AI summary.")
    )

    suspend fun summarizePdf(text: String) = summaryApi.summarize(SummarizeRequest(text))
}
