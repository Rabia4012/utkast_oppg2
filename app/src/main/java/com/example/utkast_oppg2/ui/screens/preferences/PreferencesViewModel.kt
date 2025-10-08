package com.example.utkast_oppg2.ui.screens.preferences

import android.app.Application
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel

class PreferencesViewModel(application: Application) : AndroidViewModel(application) {
    private val _defaultSmsText = mutableStateOf("Hallo fra min app!")
    val defaultSmsText: State<String> = _defaultSmsText

    private val _serviceEnabled = mutableStateOf(false)
    val serviceEnabled: State<Boolean> = _serviceEnabled

    fun updateSmsText(text: String) {
        _defaultSmsText.value = text
    }

    fun toggleService() {
        _serviceEnabled.value = !_serviceEnabled.value
    }
}