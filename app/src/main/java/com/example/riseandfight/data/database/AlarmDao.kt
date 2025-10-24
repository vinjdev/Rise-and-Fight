package com.example.riseandfight.data.database

import androidx.room.*
import com.example.riseandfight.data.model.Alarm

@Dao
interface AlarmDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(alarm: Alarm)
}