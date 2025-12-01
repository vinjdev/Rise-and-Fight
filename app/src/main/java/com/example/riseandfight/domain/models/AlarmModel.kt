package com.example.riseandfight.domain.models

import android.util.Log
import com.example.riseandfight.utils.toReadableTime
import java.util.Calendar

/**
 * Domain model representing an alarm.
 *
 * @property id Unique identifier for the alarm. Used as primary key in Room.
 * @property label The label or title of the alarm.
 * @property days A string of 7 characters representing selected weekdays
 *                starting from Monday ('1' = selected, '0' = unselected).
 * @property hour The hour of the alarm (0-23).
 * @property minute The minute of the alarm (0-59).
 * @property enabled Whether the alarm is enabled or disabled.
 */
data class AlarmModel(
    val id: Long = 0L, // alarm id, ROOM uses 64 bit row for primary keys
    val label: String = "",
    val days: String = "0000000",
    val hour: Int = 0,
    val minute: Int = 0,
    val enabled: Boolean = false,
) {
    /**
     * Computes the next trigger time of this alarm in milliseconds since epoch.
     *
     * - Considers the selected days in [days] for repeating alarms.
     * - Returns the time in the future that matches the alarm settings.
     *
     * @return The next alarm time in milliseconds.
     */
    fun toMillisInMillis(): Long {
        val now = Calendar.getInstance()
        val alarmTime = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        // Behaves like a one time alarm
        /*
        if (!days.contains("1")) {
            Log.d("androidDebug", "alarm time ${alarmTime.timeInMillis.toReadableTime()}")
            Log.d("androidDebug", "time now ${now.timeInMillis.toReadableTime()}")
            if (alarmTime.timeInMillis <= now.timeInMillis) {
                alarmTime.add(Calendar.DAY_OF_YEAR, 1)
            }
            return alarmTime.timeInMillis
        }
        */
        // Repeating alarm
        for (dayOffset in 0..6) {
            val check = Calendar.getInstance()
            check.timeInMillis = alarmTime.timeInMillis
            check.add(Calendar.DAY_OF_YEAR, dayOffset)

            val dayOfWeek = check.get(Calendar.DAY_OF_WEEK)
            val index = when(dayOfWeek) {
                Calendar.MONDAY -> 0
                Calendar.TUESDAY -> 1
                Calendar.WEDNESDAY -> 2
                Calendar.THURSDAY -> 3
                Calendar.FRIDAY -> 4
                Calendar.SATURDAY -> 5
                Calendar.SUNDAY -> 6
                else -> 0
            }
            val isSelectedDay = days[index] == '1'
            val isFuture = check.timeInMillis > now.timeInMillis

            if (isSelectedDay && isFuture) {
                return check.timeInMillis
            }
        }
        Log.d("androidDebug", "alarm time ${alarmTime.timeInMillis.toReadableTime()}")
        Log.d("androidDebug", "time now ${now.timeInMillis.toReadableTime()}")
        // should never reach here
        return alarmTime.timeInMillis
    }
}