package com.example.riseandfight.domain.repositories

import com.example.riseandfight.domain.models.AlarmModel
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for managing alarms in the domain layer.
 *
 * Defines the contract for retrieving, inserting, updating, and deleting
 * alarms. Implementations may use Room, network, or other storage mechanisms.
 */
interface AlarmRepository {
    /**
     * Returns a [Flow] of all alarms.
     *
     * The list automatically updates when the underlying database changes.
     *
     * @return A flow emitting lists of [AlarmModel].
     */
    fun getAllAlarms(): Flow<List<AlarmModel>>

    /**
     * Returns all alarms as a one-time snapshot.
     *
     * @return A list of [AlarmModel].
     */
    suspend fun getAllAlarmsOnce(): List<AlarmModel>

    /**
     * Retrieves a single alarm by its [id].
     *
     * @param id The unique identifier of the alarm.
     * @return The corresponding [AlarmModel].
     */
    suspend fun getOneAlarm(id: Long): AlarmModel

    /**
     * Inserts a new alarm into the repository.
     *
     * @param alarm The [AlarmModel] to insert.
     * @return The generated ID of the inserted alarm.
     */
    suspend fun insert(alarm: AlarmModel): Long

    /**
     * Updates an existing alarm.
     *
     * @param alarm The [AlarmModel] to update.
     */
    suspend fun update(alarm: AlarmModel)

    /**
     * Deletes an existing alarm.
     *
     * @param alarm The [AlarmModel] to delete.
     */
    suspend fun delete(alarm: AlarmModel)

}