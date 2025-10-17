package com.example.utkast_oppg2

import android.app.Application
import com.example.utkast_oppg2.data.AppDatabase

class MyApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
}