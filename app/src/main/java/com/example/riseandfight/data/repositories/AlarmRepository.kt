package com.example.riseandfight.data.repositories

import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.model.Alarm
import kotlinx.coroutines.flow.distinctUntilChanged
import javax.inject.Inject

class AlarmRepository @Inject constructor(
    private val alarmDao: AlarmDao,
) {
    val alarmList = alarmDao.getAllAlarms().distinctUntilChanged()
    suspend fun insert(alarm: Alarm) = alarmDao.insert(alarm)
    suspend fun update(alarm: Alarm) = alarmDao.update(alarm)
    suspend fun delete(alarm: Alarm) = alarmDao.delete(alarm)
}