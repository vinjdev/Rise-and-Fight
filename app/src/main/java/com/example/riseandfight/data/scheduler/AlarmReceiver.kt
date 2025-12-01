package com.example.riseandfight.data.scheduler

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.riseandfight.R
import com.example.riseandfight.domain.scheduler.AlarmPlayer
import com.example.riseandfight.domain.usecases.PlayAlarmPlayerUseCase
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * BroadcastReceiver that handles alarm broadcasts by displaying a notification.
 *
 * Triggered when an alarm scheduled by [AlarmSchedulerImpl] fires.
 * The receiver is enabled through the Android manifest.
 *
 * Uses [PlayAlarmPlayerUseCase] to play the alarm sound when triggered.
 */
@AndroidEntryPoint // for hilt to inject the alarm player, android construct this
class AlarmReceiver : BroadcastReceiver() {
    /**
     * Late-injected [PlayAlarmPlayerUseCase] to play the alarm sound.
     */
    @Inject
    lateinit var playAlarm: PlayAlarmPlayerUseCase // late inject by hilt

    /**
     * Called when the alarm broadcast is received.
     *
     * Extracts the message and alarm ID from the [Intent], displays a high-priority
     * notification, and triggers the alarm sound.
     *
     * @param context The [Context] in which the receiver is running.
     * @param intent The [Intent] received, containing optional extras:
     *  - "message": Custom alarm message (default: "Alarm!")
     *  - "alarm_id": Unique identifier for the alarm (default: 0L)
     */
    @Suppress("MissingPermission") // The error is wrong in this context
    override fun onReceive(context: Context, intent: Intent) {
        // Get the custom message and alarm id
        val msg = intent.getStringExtra("message") ?: "Alarm!"
        val alarmId = intent.getLongExtra("alarm_id",0L)
        // Notification channel ID (must match the one created in the app)
        val channelId = "alarm_channel_id"

        // Build the notification with title, text, and high priority
        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.baseline_alarm_24)
            //.setContentTitle("Rise and Fight!")
            .setContentText(msg)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        // Post the notification using NotificationManagerCompat
        NotificationManagerCompat
            .from(context)
            .notify(alarmId.toInt(), notification)
        Log.d("androidDebug", "Alarm triggered for id $alarmId")

        playAlarm.invoke() // play custom alarm sound
    }


}