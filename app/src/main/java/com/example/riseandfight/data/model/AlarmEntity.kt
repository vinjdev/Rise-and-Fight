package com.example.riseandfight.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Room does not support localTime (java class)
// so its converted to a string
@Entity(tableName = "alarms")
data class AlarmEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Long = 0L,
    val label: String = "",
    val days: String = "0000000",
    val hour: Int = 0,
    val minute: Int = 0,
    val enabled: Boolean
)