package com.example.riseandfight.data.scheduler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.example.riseandfight.app.AlarmService
import com.example.riseandfight.domain.scheduler.AlarmPlayer
import com.example.riseandfight.domain.usecases.PlayAlarmPlayerUseCase
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * BroadcastReceiver that handles alarm broadcasts by displaying a full-screen notification
 * and launching the alarm activity.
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

    @Suppress("MissingPermission")

    override fun onReceive(context: Context, intent: Intent?) {
        val alarmId = intent?.getIntExtra("alarm_id", 0)
        val serviceIntent = Intent(context, AlarmService::class.java).apply{
            putExtra("alarm_id", alarmId)
        }
        ContextCompat.startForegroundService(context, serviceIntent)

        playAlarm.invoke() // play custom alarm sound
    }


}