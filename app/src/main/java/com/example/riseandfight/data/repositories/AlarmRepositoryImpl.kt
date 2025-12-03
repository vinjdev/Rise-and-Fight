package com.example.riseandfight.data.repositories

import android.util.Log
import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.mappers.toDomain
import com.example.riseandfight.data.mappers.toEntity
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Implementation of [AlarmRepository] that interacts with [AlarmDao]
 * to perform database operations for alarms.
 *
 * Uses mappers to convert between database [AlarmEntity] objects and
 * domain [AlarmModel] objects.
 *
 * @property alarmDao The DAO used for accessing alarm data.
 */
class AlarmRepositoryImpl @Inject constructor(
    private val alarmDao: AlarmDao,
) : AlarmRepository {
    /**
     * Retrieves all alarms as a [Flow] of [AlarmModel], allowing observation of changes.
     *
     * @return A [Flow] emitting a list of all alarms in the domain model.
     */
    override fun getAllAlarms(): Flow<List<AlarmModel>> =
        alarmDao.getAllAlarms().map { entities -> entities.map { it.toDomain() } }

    /**
     * Retrieves all alarms once as a one-time suspend function.
     *
     * @return A list of all alarms in the domain model.
     */
    override suspend fun getAllAlarmsOnce(): List<AlarmModel> {
        return alarmDao.getAllAlarmsOnce().map { it.toDomain() }
    }

    /**
     * Retrieves a single alarm by its ID.
     *
     * @param id The unique ID of the alarm to retrieve.
     * @return The [AlarmModel] corresponding to the provided ID.
     */
    override suspend fun getOneAlarm(id: Long): AlarmModel {
        val alarm = alarmDao.getAlarmById(id)
        return alarm.toDomain()
    }

    /**
     * Inserts a new alarm into the database.
     *
     * @param alarm The [AlarmModel] to insert.
     * @return The ID of the inserted alarm. Returns 0 if insertion fails.
     */
    override suspend fun insert(alarm: AlarmModel): Long {
        var id: Long = 0L
        try {
            id = alarmDao.insert(alarm.toEntity())
        } catch (e: Exception) {
            Log.d("androidDebug", "Error inserting alarm with id: ${alarm.id}")
        }
        return id
    }

    /**
     * Updates an existing alarm in the database.
     *
     * @param alarm The [AlarmModel] to update.
     */
    override suspend fun update(alarm: AlarmModel) {
        try {
            alarmDao.update(alarm.toEntity())
        } catch (e: Exception) {
            Log.d("androidDebug", "Error updating alarm with id: ${alarm.id}")
        }
    }

    /**
     * Deletes an alarm from the database.
     *
     * @param alarm The [AlarmModel] to delete.
     */
    override suspend fun delete(alarm: AlarmModel) {
        alarmDao.delete(alarm.toEntity())
    }
}