package com.example.riseandfight.data.database

import androidx.room.*
import com.example.riseandfight.data.model.AlarmEntity
import kotlinx.coroutines.flow.Flow

// Dao defines the database operations
@Dao
interface AlarmDao {
    @Query("SELECT * FROM alarms")
    fun getAllAlarms(): Flow<List<AlarmEntity>>

    @Query("SELECT * FROM alarms")
    suspend fun getAllAlarmsOnce(): List<AlarmEntity>

    @Query("SELECT * FROM alarms WHERE id = :id")
    suspend fun getAlarmById(id: Long): AlarmEntity  // will never be null, is handled in AlarmsScreen

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(alarmEntity: AlarmEntity): Long // returns id of alarm

    @Update
    suspend fun update(alarmEntity: AlarmEntity)

    @Delete
    suspend fun delete(alarmEntity: AlarmEntity)
}