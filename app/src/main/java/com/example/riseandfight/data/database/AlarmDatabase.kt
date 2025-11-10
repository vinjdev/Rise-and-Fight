package com.example.riseandfight.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.riseandfight.data.model.AlarmEntity

@Database(
    entities = [AlarmEntity::class],
    version = 2, exportSchema = false
)
abstract class AlarmDatabase : RoomDatabase() {
    abstract fun getAlarmDao(): AlarmDao
}