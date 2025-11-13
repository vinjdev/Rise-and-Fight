package com.example.riseandfight.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalTime
import java.time.ZoneId

// Room does not support localTime (java class)
// so its converted to a string
@Entity(tableName = "stats")
data class StatEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val date: String = "",
    val taskTime: Int = 0,
    val alarmTime: Int = 0
)