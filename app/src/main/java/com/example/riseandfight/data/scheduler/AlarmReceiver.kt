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
 * Enabled through android manifest
 */
@AndroidEntryPoint // for hilt to inject the alarm player, android construct this
class AlarmReceiver : BroadcastReceiver() {
    @Inject
    lateinit var playAlarm: PlayAlarmPlayerUseCase // late inject by hilt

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