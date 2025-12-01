package com.example.riseandfight.data.scheduler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat
import com.example.riseandfight.app.AlarmService

/**
 * BroadcastReceiver that handles alarm broadcasts by displaying a full-screen notification
 * and launching the alarm activity.
 */
class AlarmReceiver : BroadcastReceiver() {

    @Suppress("MissingPermission")

    override fun onReceive(context: Context, intent: Intent?) {
        val alarmId = intent?.getIntExtra("alarm_id", 0)
        val serviceIntent = Intent(context, AlarmService::class.java).apply{
            putExtra("alarm_id", alarmId)
        }
        ContextCompat.startForegroundService(context, serviceIntent)
    }
}