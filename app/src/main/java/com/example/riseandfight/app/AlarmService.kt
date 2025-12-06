package com.example.riseandfight.app

import android.app.ActivityOptions
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat

/**
 * Foreground service responsible for triggering the alarm UI and
 * delivering a full-screen notification that launches [AlarmActivity].
 *
 * This service:
 * - Extracts the alarm ID from the incoming intent.
 * - Creates a full-screen intent and pending intent to display the alarm UI,
 *   even if the app is in the background or the device is locked.
 * - Builds and posts a high-priority alarm notification.
 * - Runs in the foreground to ensure reliability while the alarm is active.
 * - As of Android restrictions only a toast notification is launched,
 *   which then dispalys the alarm
 */

class AlarmService : Service() {


    /**
     * Handles the start request for the alarm.
     *
     * Sets up and displays a full-screen alarm notification that launches
     * [AlarmActivity]. The service is promoted to a foreground service to
     * guarantee execution while the alarm is active.
     *
     * @param intent The incoming intent containing alarm data (e.g., `alarm_id`).
     * @param flags Additional data about the start request.
     * @param startId A unique integer representing this specific start request.
     *
     * @return `START_STICKY` so the system recreates the service if
     * it is killed while the alarm is active.
     */
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        val alarmId = intent?.getLongExtra("alarm_id", -1L) ?: -1L
        Log.d("androidDebug", "alarmService hello id: $alarmId")

        if (alarmId == -1L) {
            Log.e("androidDebug", "AlarmReceiver triggered but alarm_id was missing!")
            return -1;
        }

        val fullScreenIntent = Intent(this, AlarmActivity::class.java).apply {
            this.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("alarm_id", alarmId)
        }

        // Background activity permission
        val options = ActivityOptions.makeBasic()

        // Android added activity restrictions for SDK 34
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            options.pendingIntentCreatorBackgroundActivityStartMode = ActivityOptions.MODE_BACKGROUND_ACTIVITY_START_ALLOWED
        }

        val fullScreenPendingIntent = PendingIntent.getActivity(
            this,
            alarmId.toInt(),
            fullScreenIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
            options.toBundle()
        )

        val notification = NotificationCompat.Builder(this, "alarm_channel")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("Rise and Fight")
            .setContentText("Time to wake up!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setFullScreenIntent(fullScreenPendingIntent, true)
            .setOngoing(true)
            .build()

        //notification ID for the ForegroundService
        startForeground(1, notification)

        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        stopForeground(true) // removes the notification
        Log.d("androidDebug", "AlarmService destroyed, foreground stopped")
    }


     /**
     * This service does not support binding; it operates only as a
     * started foreground service.
     *
     * @return Always returns `null`.
     */
    override fun onBind(intent: Intent?): IBinder? = null
}
