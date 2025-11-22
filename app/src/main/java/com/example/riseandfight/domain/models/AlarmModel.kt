package com.example.riseandfight.domain.models

import java.util.Calendar


data class AlarmModel(
    val id: Long = 0L, // alarm id, ROOM uses 64 bit row for primary keys
    val label: String = "",
    val days: String = "0000000",
    val hour: Int = 0,
    val minute: Int = 0,
    val enabled: Boolean = false,
) {
    fun toMillisInMillis(): Long {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        // if time is passed, schedule for tomorrow
        return calendar.timeInMillis
    }
}