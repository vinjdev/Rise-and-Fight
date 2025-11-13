package com.example.riseandfight.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.riseandfight.data.model.StatEntity

@Database(
    entities = [StatEntity::class],
    version = 1, exportSchema = false
)
abstract class StatDatabase : RoomDatabase() {
    abstract fun getStatDao(): StatDao
}