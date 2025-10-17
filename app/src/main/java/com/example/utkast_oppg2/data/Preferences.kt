package com.example.utkast_oppg2.data

data class AppPreferences(
    val isSmsServiceEnabled: Boolean = false,
    val defaultSmsMessage: String = "Gratulerer med dagen!"
)