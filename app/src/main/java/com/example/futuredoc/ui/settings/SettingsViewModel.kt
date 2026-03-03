package com.example.futuredoc.ui.settings

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor() : ViewModel() {
    val darkMode = MutableLiveData(true)
    val animationSpeed = MutableLiveData(100)
    val liquidEnabled = MutableLiveData(true)
    val autoSummary = MutableLiveData(true)
    val apiKey = MutableLiveData("")
}
