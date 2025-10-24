package com.example.riseandfight.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalTime

// Room does not support localTime (java class)
// so its converted to a string
@Entity(tableName = "alarms")
data class Alarm(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val label: String = "",
    //val time: LocalTime
)