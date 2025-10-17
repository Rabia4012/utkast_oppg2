package com.example.utkast_oppg2.repositories

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.utkast_oppg2.data.AppPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class PreferencesRepository(private val context: Context) {
    companion object {
        private val SMS_SERVICE_ENABLED = booleanPreferencesKey("sms_service_enabled")
        private val DEFAULT_SMS_MESSAGE = stringPreferencesKey("default_sms_message")
    }

    val appPreferences: Flow<AppPreferences> = context.dataStore.data.map { preferences ->
        AppPreferences(
            isSmsServiceEnabled = preferences[SMS_SERVICE_ENABLED] ?: false,
            defaultSmsMessage = preferences[DEFAULT_SMS_MESSAGE] ?: "Gratulerer med dagen!"
        )
    }

    suspend fun updateSmsServiceEnabled(enabled: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SMS_SERVICE_ENABLED] = enabled
        }
    }

    suspend fun updateDefaultSmsMessage(message: String) {
        context.dataStore.edit { preferences ->
            preferences[DEFAULT_SMS_MESSAGE] = message
        }
    }
}