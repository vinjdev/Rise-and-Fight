package com.example.riseandfight.data.repositories

import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.mappers.toDomain
import com.example.riseandfight.data.mappers.toEntity
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

// Implements domain repository interface

class AlarmRepositoryImpl @Inject constructor(
    private val alarmDao: AlarmDao,
) : AlarmRepository {

    override fun getAllAlarms(): Flow<List<AlarmModel>> =
        alarmDao.getAllAlarms().map { entities -> entities.map { it.toDomain() } }

    override suspend fun getAllAlarmsOnce(): List<AlarmModel> {
        return alarmDao.getAllAlarmsOnce().map { it.toDomain() }
    }
    override suspend fun getOneAlarm(id: Int): AlarmModel {
        val alarm = alarmDao.getAlarmById(id)
        return alarm.toDomain()
    }

    override suspend fun insert(alarm: AlarmModel) {
        alarmDao.insert(alarm.toEntity())
    }
    override suspend fun update(alarm: AlarmModel) {
        alarmDao.update(alarm.toEntity())
    }
    override suspend fun delete(alarm: AlarmModel) {
        alarmDao.delete(alarm.toEntity())
    }
}