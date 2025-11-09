package com.example.riseandfight.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Room does not support localTime (java class)
// so its converted to a string
@Entity(tableName = "alarms")
data class AlarmEntity(
    @PrimaryKey(autoGenerate = true)
    val id: String = "",
    val label: String = "",
    val hour: String = "",
    val minute: String = "",
    val enabled: Boolean
)