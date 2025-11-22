package com.example.riseandfight.data.scheduler

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.riseandfight.R

/**
 * BroadcastReceiver that handles alarm broadcasts by displaying a notification.
 * Triggered when an alarm scheduled by AlarmSchedulerImpl fires.
 */
class AlarmReceiver : BroadcastReceiver() {
    companion object {
        // Unique ID for the alarm notification
        private const val NOTIFICATION_ID = 999
    }

    /**
     * Called when the alarm broadcast is received.
     * Extracts the message from the intent and shows a high-priority notification.
     */
    @Suppress("MissingPermission") // The error is wrong in this context
    override fun onReceive(context: Context, intent: Intent) {
        // Get the custom message or default to "Alarm!"
        val msg = intent.getStringExtra("message") ?: "Alarm!"
        // Notification channel ID (must match the one created in the app)
        val channelId = "alarm_channel_id"

        // Build the notification with title, text, and high priority
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Rise and Fight!")
            .setContentText(msg)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        // Post the notification using NotificationManagerCompat
        NotificationManagerCompat
            .from(context)
            .notify(NOTIFICATION_ID, notification)
    }
}