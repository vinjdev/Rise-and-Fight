package com.example.riseandfight.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Room does not support localTime (java class)
// so its converted to a string
@Entity(tableName = "alarms")
data class AlarmEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val label: String = "",
    val hour: Int = 0,
    val minute: Int = 0,
    val enabled: Boolean
)