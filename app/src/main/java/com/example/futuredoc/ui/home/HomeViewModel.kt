package com.example.futuredoc.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.futuredoc.data.model.Document
import com.example.futuredoc.data.repo.DocumentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    repository: DocumentRepository
) : ViewModel() {
    private val _documents = MutableLiveData<List<Document>>(repository.mockDocuments())
    val documents: LiveData<List<Document>> = _documents
}
