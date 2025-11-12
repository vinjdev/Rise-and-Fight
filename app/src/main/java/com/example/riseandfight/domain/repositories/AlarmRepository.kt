package com.example.riseandfight.domain.repositories

import com.example.riseandfight.domain.models.AlarmModel

interface AlarmRepository {
    suspend fun insert(alarm: AlarmModel)
    suspend fun update(alarm: AlarmModel)
    suspend fun delete(alarm: AlarmModel)
    suspend fun getAllAlarms(): List<AlarmModel>
    suspend fun getOneAlarm(id: Int): AlarmModel
}