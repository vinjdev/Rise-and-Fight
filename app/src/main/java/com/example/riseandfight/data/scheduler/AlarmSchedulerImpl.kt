package com.example.riseandfight.data.scheduler

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.provider.AlarmClock
import android.util.Log
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import com.example.riseandfight.utils.toReadableTime
import javax.inject.Inject

/**
 * Implementation of [AlarmScheduler] using Android's [AlarmManager] for scheduling exact alarms.
 *
 * Handles scheduling and canceling alarms that wake the device and trigger [AlarmReceiver].
 *
 * @property context The [Context] used to access system services.
 */
class AlarmSchedulerImpl @Inject constructor(
    private val context: Context
) : AlarmScheduler {

    // AlarmManager instance for scheduling alarms
    private val alarmManager = context.getSystemService(AlarmManager::class.java)

    /**
     * Schedules an exact alarm at the specified time that wakes the device if necessary.
     *
     * @param id Unique identifier for the alarm.
     * @param time The trigger time in milliseconds since epoch.
     * @param message The message to pass to [AlarmReceiver] for the notification.
     */
    override fun schedule(id: Long, time: Long, message: String) {
        Log.d("androidDebug", "Starting scheduling for $id")
        // Create intent targeting AlarmReceiver with the message
        val intent = Intent(context, AlarmReceiver::class.java).apply {
            putExtra("alarm_id", id)
        }


        // Create pending intent for broadcast; flags ensure update and immutability
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            id.toInt(), // unique id for alarm
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )

        // Schedule exact alarm that allows execution while idle, waking device if needed
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            if (alarmManager?.canScheduleExactAlarms() == true) {
                alarmManager.setExactAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    time,
                    pendingIntent
                )
                Log.d("androidDebug", "Exact alarm scheduled for ${time.toReadableTime()}")
            }
        } else {
            alarmManager?.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                time,
                pendingIntent
            )
            Log.d("androidDebug", "Exact alarm scheduled for ${time.toReadableTime()}")
        }

        Log.d("androidDebug", "Alarm is active handler: ${isAppRegisteredAsAlarmApp(context)}")
    }

    /**
     * Cancels a previously scheduled alarm by its [id].
     *
     * @param id The unique identifier of the alarm to cancel.
     */
    override fun cancel(id: Long) {
        val intent = Intent(context, AlarmReceiver::class.java)

        val pendingIntent = PendingIntent.getBroadcast(
            context,
            id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        alarmManager?.cancel(pendingIntent)
        Log.d("androidDebug", "Cancelled alarmId: $id")
    }
}

/**
 * Checks whether the current app is registered as the system's default alarm app.
 *
 * This is determined by resolving the `ACTION_SET_ALARM` intent and comparing
 * the resulting activity’s package name with the application's package name.
 *
 * @param context The context used to access package and system services.
 * @return `true` if this app is the registered alarm app, `false` otherwise.
 */
fun isAppRegisteredAsAlarmApp(context: Context): Boolean {
    val pm = context.packageManager
    val myPackage = context.packageName

    val alarmIntent = Intent(AlarmClock.ACTION_SET_ALARM)
    val resolved = pm.resolveActivity(alarmIntent, PackageManager.MATCH_DEFAULT_ONLY)

    return resolved?.activityInfo?.packageName == myPackage
}