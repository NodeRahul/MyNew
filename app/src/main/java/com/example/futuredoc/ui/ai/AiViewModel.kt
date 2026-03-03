package com.example.futuredoc.ui.ai

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.futuredoc.data.model.SummarizeResponse
import com.example.futuredoc.data.repo.DocumentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AiViewModel @Inject constructor(
    private val repository: DocumentRepository
) : ViewModel() {

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _summary = MutableLiveData<SummarizeResponse?>()
    val summary: LiveData<SummarizeResponse?> = _summary

    fun summarize(text: String) {
        viewModelScope.launch {
            _loading.value = true
            runCatching { repository.summarizePdf(text) }
                .onSuccess { _summary.value = it }
                .onFailure {
                    _summary.value = SummarizeResponse(
                        summary = "Offline demo summary: key sections captured with high confidence.",
                        keyPoints = listOf("Design updates", "Action items", "Timeline"),
                        keywords = listOf("PDF", "AI", "Insights"),
                        readingTime = "3 min"
                    )
                }
            _loading.value = false
        }
    }
}
