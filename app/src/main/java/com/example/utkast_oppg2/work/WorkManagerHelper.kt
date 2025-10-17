package com.example.utkast_oppg2.work

import android.content.Context
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

class WorkManagerHelper {
    companion object {
        private const val BIRTHDAY_WORK_NAME = "daily_birthday_check"

        fun scheduleDailyBirthdayCheck(context: Context) {
            val constraints = Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build()

            val birthdayWorkRequest = PeriodicWorkRequestBuilder<BirthdayWorker>(
                24, TimeUnit.HOURS
            )
                .setConstraints(constraints)
                .build()

            WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                BIRTHDAY_WORK_NAME,
                ExistingPeriodicWorkPolicy.KEEP,
                birthdayWorkRequest
            )
        }

        fun cancelDailyBirthdayCheck(context: Context) {
            WorkManager.getInstance(context).cancelUniqueWork(BIRTHDAY_WORK_NAME)
        }
    }
}