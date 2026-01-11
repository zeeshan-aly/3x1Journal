package com.example.a3x1journal.domain.notification

import android.content.Context
import androidx.work.Worker
import androidx.work.WorkerParameters

class DailyReminderWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
        return try {
            val notificationManager = JournalNotificationManager(context)
            notificationManager.showDailyReminder()
            Result.success()
        } catch (e: Exception) {
            Result.failure()
        }
    }
}
