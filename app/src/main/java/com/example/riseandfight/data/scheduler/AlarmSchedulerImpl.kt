package com.example.riseandfight.data.scheduler

import android.content.Context
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Intent
import javax.inject.Inject

/**
 * Implementation of AlarmScheduler using Android's AlarmManager for scheduling exact alarms.
 * Handles scheduling and canceling alarms that wake the device.
 */
class AlarmSchedulerImpl @Inject constructor(
    private val context: Context
) : AlarmScheduler {
    companion object {
        // Unique request code for pending intents to avoid conflicts
        private const val ALARM_REQUEST_CODE = 1001
    }

    // AlarmManager instance for scheduling alarms
    private val alarmManager = context.getSystemService(AlarmManager::class.java)


    /**
     * Schedules an exact alarm at the specified time that wakes the device.
     * @param time The trigger time in milliseconds since epoch.
     * @param message The message to pass to the AlarmReceiver.
     */
    override fun schedule(time: Long, message: String) {
        // Create intent targeting AlarmReceiver with the message
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            putExtra("message", message)
        }

        // Create pending intent for broadcast; flags ensure update and immutability
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        // Schedule exact alarm that allows execution while idle, waking device if needed
        alarmManager?.setExactAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            time,
            pendingIntent
        )
    }

    /**
     * Cancels the scheduled alarm by canceling its pending intent.
     */
    override fun cancel() {
        val intent = Intent(context, AlarmReceiver::class.java)

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            ALARM_REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager?.cancel(pendingIntent)
    }
}