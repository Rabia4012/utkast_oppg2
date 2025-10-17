package com.example.utkast_oppg2.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.utkast_oppg2.repositories.PreferencesRepository
import com.example.utkast_oppg2.work.WorkManagerHelper
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PreferencesViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = PreferencesRepository(application)

    val appPreferences: StateFlow<com.example.utkast_oppg2.data.AppPreferences>
        get() = repository.appPreferences

    fun updateSmsServiceEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateSmsServiceEnabled(enabled)
            if (enabled) {
                WorkManagerHelper.scheduleDailyBirthdayCheck(getApplication())
            } else {
                WorkManagerHelper.cancelDailyBirthdayCheck(getApplication())
            }
        }
    }

    fun updateDefaultSmsMessage(message: String) {
        viewModelScope.launch {
            repository.updateDefaultSmsMessage(message)
        }
    }
}