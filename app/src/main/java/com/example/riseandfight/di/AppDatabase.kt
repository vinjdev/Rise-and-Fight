package com.example.riseandfight.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.riseandfight.data.model.AlarmEntity
import com.example.riseandfight.data.model.StatEntity

@Database(
    entities = [AlarmEntity::class, StatEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getAlarmDao(): AlarmDao
    abstract fun getStatDao(): StatDao
}
