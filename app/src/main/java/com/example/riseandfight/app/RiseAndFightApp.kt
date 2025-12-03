package com.example.riseandfight.app

import android.app.Application
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.util.Log
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for the Rise and Fight app.
 *
 * Initializes global application state and sets up required system
 * resources on startup. Annotated with `@HiltAndroidApp` to enable
 * Hilt dependency injection across the app.
 */
@HiltAndroidApp
class RiseAndFightApp : Application()
{
    
    /**
     * Application class for the Rise and Fight app.
     *
     * Initializes global application state and sets up required system
     * resources on startup. Annotated with `@HiltAndroidApp` to enable
     * Hilt dependency injection across the app.
     */
    override fun onCreate() {
        super.onCreate()
        createAlarmNotificationChannel()
    }

    /**
     * Creates the notification channel used for alarm notifications.
     *
     * On Android Oreo (API 26) and above, notification channels are required
     * for posting notifications. This channel is configured with:
     * - High importance to allow full-screen alerts
     * - Public lock-screen visibility so alarms appear over the lock screen
     * - Vibration enabled for stronger alerting
     *
     * If the OS version is below 26, this method performs no action.
     */
    private fun createAlarmNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "alarm_channel",
                "Alarms",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alarm notifications"
                enableVibration(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }

            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
            Log.d("AlarmDebug", "Alarm channel created")
        }
    }
}