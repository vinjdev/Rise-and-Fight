package com.example.riseandfight.domain.repositories

import com.example.riseandfight.domain.models.AlarmModel
import kotlinx.coroutines.flow.Flow

interface AlarmRepository {
    // Auto updates when room changes
    fun getAllAlarms(): Flow<List<AlarmModel>>
    suspend fun getAllAlarmsOnce(): List<AlarmModel>
    suspend fun getOneAlarm(id: Long): AlarmModel
    suspend fun insert(alarm: AlarmModel): Long
    suspend fun update(alarm: AlarmModel)
    suspend fun delete(alarm: AlarmModel)

}