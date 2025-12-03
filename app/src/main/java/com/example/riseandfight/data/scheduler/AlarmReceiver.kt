package com.example.riseandfight.data.scheduler

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.icu.util.Calendar
import android.util.Log
import androidx.core.content.ContextCompat
import com.example.riseandfight.app.AlarmService
import com.example.riseandfight.domain.usecases.GetOneAlarmUseCase
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import com.example.riseandfight.domain.usecases.sound.PlayAlarmPlayerUseCase
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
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
     * Late-injected [getOneAlarmUseCase] to receive the triggered alarm
     */
    @Inject
    lateinit var getOneAlarmUseCase: GetOneAlarmUseCase

    /**
     * Late-injected [scheduler] to schedule the next alarm trigger for repeating alarms
     */
    @Inject
    lateinit var scheduler: AlarmScheduler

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
        val alarmId = intent?.getLongExtra("alarm_id", -1) ?: -1L

        if (alarmId == -1L) {
            Log.e("androidDebug", "AlarmReceiver triggered but alarm_id was missing!")
            return
        }

        Log.d("androidDebug", "Receiver got alarm ID: $alarmId")


        val serviceIntent = Intent(context, AlarmService::class.java).apply{
            putExtra("alarm_id", alarmId)
        }
        ContextCompat.startForegroundService(context, serviceIntent)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val alarm = getOneAlarmUseCase(alarmId)
                if (alarm.days == "0000000") {
                    return@launch
                }
                val time = getNextWeekdayTriggerTime(alarm.hour, alarm.minute, alarm.days)

                scheduler.schedule(alarmId, time, "Rise And Fight!")
            } catch (e: Exception) {
                Log.d("androidDebug", "Error rescheduling")
            }

        }

        playAlarm.invoke() // play custom alarm sound
    }

    /**
     * Calculates the next upcoming trigger time for an alarm based on a selected weekday mask.
     *
     * The weekday mask is a 7-character string representing the days Monday–Sunday:
     *
     * ```
     * Index:  0 1 2 3 4 5 6
     * Day:    M T W T F S S
     * Mask:   1 = active, 0 = inactive
     * Example: "1010100" → Monday, Wednesday, Friday
     * ```
     *
     * The function determines the nearest future day (including today if the scheduled
     * time has not passed) that is active in the mask, and returns its trigger time
     * in milliseconds since epoch.
     *
     * ### How it works
     * - Converts the weekday mask into a list of `Calendar.DAY_OF_WEEK` constants
     * - Creates a `Calendar` set to the requested hour/minute today
     * - Iterates up to 7 days forward
     * - Returns the first matching day whose time is strictly in the future
     *
     * @param hour The hour (0–23) at which the alarm should trigger.
     * @param minute The minute (0–59) at which the alarm should trigger.
     * @param weekdays A 7-character mask string where `'1'` means the alarm is active on that weekday.
     *                 Index 0 corresponds to Monday, index 6 to Sunday.
     *
     * @return The next valid trigger time in milliseconds since epoch.
     *
     * @throws IllegalArgumentException If the mask is not 7 characters long or contains no active days.
     * @throws IllegalStateException If no valid trigger time can be found (should never occur).
     */
    fun getNextWeekdayTriggerTime(
        hour: Int,
        minute: Int,
        weekdays: String // Calendar.MONDAY, Calendar.WEDNESDAY...
    ): Long {
        require(weekdays.length == 7) { "weekdayMask must be exactly 7 characters" }

        // Convert mask string → list of Calendar weekday constants
        val selectedDays: List<Int> = weekdays.mapIndexedNotNull { index, c ->
            if (c == '1') (index + Calendar.MONDAY) else null
        }

        if (selectedDays.isEmpty()) {
            throw IllegalArgumentException("No weekdays selected in mask: $weekdays")
        }

        val now = Calendar.getInstance()
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        // Check today + the next 7 days
        for (i in 0..7) {
            val dayOfWeek = cal.get(Calendar.DAY_OF_WEEK)
            if (dayOfWeek in selectedDays && cal.timeInMillis > now.timeInMillis) {
                return cal.timeInMillis
            }
            cal.add(Calendar.DAY_OF_YEAR, 1)
        }

        throw IllegalStateException("Could not compute next trigger time.")
    }

}