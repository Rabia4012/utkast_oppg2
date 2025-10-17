package com.example.utkast_oppg2.work

import android.content.Context
import android.telephony.SmsManager
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.utkast_oppg2.data.AppDatabase
import com.example.utkast_oppg2.repositories.PreferencesRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BirthdayWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return try {
            Log.d("BirthdayWorker", "Checking for birthdays...")

            // Get database and repository
            val database = AppDatabase.getDatabase(applicationContext)
            val friendDao = database.friendDao()
            val preferencesRepository = PreferencesRepository(applicationContext)

            // Check if SMS service is enabled
            val preferences = preferencesRepository.appPreferences
            var isEnabled = false
            var defaultMessage = ""

            preferences.collect { prefs ->
                isEnabled = prefs.isSmsServiceEnabled
                defaultMessage = prefs.defaultSmsMessage
            }

            if (!isEnabled) {
                Log.d("BirthdayWorker", "SMS service is disabled")
                return Result.success()
            }

            // Get today's date in MM-dd format
            val today = SimpleDateFormat("MM-dd", Locale.getDefault()).format(Date())
            Log.d("BirthdayWorker", "Checking for birthdays on: $today")

            // Find friends with birthday today
            val birthdayFriends = friendDao.getFriendsWithBirthdayToday(today)

            Log.d("BirthdayWorker", "Found ${birthdayFriends.size} friends with birthday today")

            // Send SMS to each friend
            birthdayFriends.forEach { friend ->
                sendBirthdaySMS(friend.phone, friend.name, defaultMessage)
            }

            Result.success()
        } catch (e: Exception) {
            Log.e("BirthdayWorker", "Error in birthday worker", e)
            Result.failure()
        }
    }

    private fun sendBirthdaySMS(phoneNumber: String, friendName: String, message: String) {
        try {
            val smsManager = SmsManager.getDefault()
            val finalMessage = "$message $friendName!"
            smsManager.sendTextMessage(phoneNumber, null, finalMessage, null, null)
            Log.d("BirthdayWorker", "SMS sent to $friendName: $finalMessage")
        } catch (e: Exception) {
            Log.e("BirthdayWorker", "Failed to send SMS to $phoneNumber", e)
        }
    }
}