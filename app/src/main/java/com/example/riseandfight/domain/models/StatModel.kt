package com.example.riseandfight.domain.models

/**
 * Domain model representing a statistics record for an alarm and task.
 *
 * @property id Unique identifier for the stat. Used as primary key in Room.
 * @property date The date of the record, stored as a string (e.g., "YYYY-MM-DD").
 * @property taskTime The duration of the task in seconds.
 * @property alarmTime The duration or time related to the alarm in seconds.
 */
data class StatModel(
    val id: Int = 0,
    val date: String = "",
    val taskTime: Int = 0,
    val alarmTime: Int = 0
)