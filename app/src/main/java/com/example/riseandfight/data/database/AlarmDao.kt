package com.example.riseandfight.data.database

import androidx.room.*
import com.example.riseandfight.data.model.AlarmEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for performing operations on the alarms database table.
 *
 * Provides methods to query, insert, update, and delete [AlarmEntity] objects.
 */
@Dao
interface AlarmDao {
    /**
     * Retrieves all alarms as a [Flow], allowing observation of changes in real-time.
     *
     * @return A [Flow] emitting a list of all [AlarmEntity] objects.
     */
    @Query("SELECT * FROM alarms")
    fun getAllAlarms(): Flow<List<AlarmEntity>>

    /**
     * Retrieves all alarms once, as a one-time suspend function.
     *
     * @return A list of all [AlarmEntity] objects.
     */
    @Query("SELECT * FROM alarms")
    suspend fun getAllAlarmsOnce(): List<AlarmEntity>

    /**
     * Retrieves a single alarm by its ID.
     *
     * @param id The unique ID of the alarm to retrieve.
     * @return The [AlarmEntity] corresponding to the provided ID.
     * @note Will never return null; this is handled in [AlarmsScreen].
     */
    @Query("SELECT * FROM alarms WHERE id = :id")
    suspend fun getAlarmById(id: Long): AlarmEntity  // will never be null, is handled in AlarmsScreen

    /**
     * Inserts a new alarm into the database.
     *
     * If an alarm with the same ID already exists, it will be replaced.
     *
     * @param alarmEntity The [AlarmEntity] to insert.
     * @return The ID of the inserted alarm.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(alarmEntity: AlarmEntity): Long // returns id of alarm

    /**
     * Updates an existing alarm in the database.
     *
     * @param alarmEntity The [AlarmEntity] to update.
     */
    @Update
    suspend fun update(alarmEntity: AlarmEntity)

    /**
     * Deletes an alarm from the database.
     *
     * @param alarmEntity The [AlarmEntity] to delete.
     */
    @Delete
    suspend fun delete(alarmEntity: AlarmEntity)
}