package com.example.riseandfight.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.riseandfight.data.model.AlarmEntity
import com.example.riseandfight.data.model.StatEntity

/**
 * The main Room database for the RiseAndFight app.
 *
 * Holds the database configuration and serves as the app's main access point
 * to the persisted data. Contains tables for alarms and statistics.
 *
 * @property entities The list of entity classes included in this database:
 *  - [AlarmEntity] — Stores alarm information
 *  - [StatEntity] — Stores statistics information
 *
 * @version 1
 * @exportSchema false
 */
@Database(
    entities = [AlarmEntity::class, StatEntity::class],
    version = 1, exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    /**
     * Returns the [AlarmDao] for performing database operations on alarms.
     */
    abstract fun getAlarmDao(): AlarmDao

    /**
     * Returns the [StatDao] for performing database operations on statistics.
     */
    abstract fun getStatDao(): StatDao
}