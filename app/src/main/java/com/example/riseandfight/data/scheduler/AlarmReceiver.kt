package com.example.riseandfight.data.scheduler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.example.riseandfight.app.AlarmService
import com.example.riseandfight.domain.scheduler.AlarmPlayer
import com.example.riseandfight.domain.usecases.sound.PlayAlarmPlayerUseCase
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
     * Receives the alarm broadcast and starts the foreground alarm service.
     *
     * Extracts the `alarm_id` from the incoming intent, forwards it to
     * [AlarmService], and triggers the custom alarm sound. The service is started
     * as a foreground service to ensure it can run reliably even when the app is
     * in the background.
     *
     * The `@Suppress("MissingPermission")` annotation is applied because
     * `startForegroundService` requires the POST_NOTIFICATIONS permission on
     * Android 13+, and this receiver is assumed to be invoked only when the app
     * has already been granted the necessary permissions.
     *
     * @param context The context in which the receiver is running.
     * @param intent The broadcast intent containing alarm details.
     */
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