package com.example.riseandfight.data.scheduler

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.riseandfight.R
import com.example.riseandfight.app.MainActivity
import com.example.riseandfight.core.core_navigation.Routes

/**
 * BroadcastReceiver that handles alarm broadcasts by displaying a notification.
 * Triggered when an alarm scheduled by AlarmSchedulerImpl fires.
 */
class AlarmReceiver : BroadcastReceiver() {
    /**
     * Called when the alarm broadcast is received.
     * Extracts the message from the intent and shows a high-priority notification.
     */
    @Suppress("MissingPermission") // The error is wrong in this context
    override fun onReceive(context: Context, intent: Intent) {
        // Get the custom message and alarm id
        createNotificationChannel(context)
        val msg = intent.getStringExtra("message") ?: "Alarm!"
        val alarmId = intent.getLongExtra("alarm_id",0L)
        // Notification channel ID (must match the one created in the app)
        val channelId = "alarm_channel_id"

        // Launch the full-screen alarm activity
        val fullScreenIntent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("destination", Routes.FIGHT) // Pass the route
            putExtra("from_alarm", true) // Mark as alarm trigger
        }

        val fullScreenPendingIntent = PendingIntent.getActivity(
            context,
            0,
            fullScreenIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Build the notification with title, text, and MAX priority
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.baseline_alarm_24)
            .setContentTitle("Rise and Fight!")
            .setContentText(msg)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setFullScreenIntent(fullScreenPendingIntent, true)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(alarmId.toInt(), notification)
        Log.d("androidDebug", "Alarm triggered for id $alarmId")


        context.startActivity(fullScreenIntent)
    }

    private fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "alarm_channel_id",
                "Alarm Notifications",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Channel for alarm notifications"
                setBypassDnd(true)
            }

            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

}