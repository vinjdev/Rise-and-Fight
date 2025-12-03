package com.example.riseandfight.data.database

import androidx.room.*
import com.example.riseandfight.data.model.StatEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for performing operations on the statistics database table.
 *
 * Provides methods to query and insert [StatEntity] objects.
 */
@Dao
interface StatDao {
    /**
     * Retrieves all statistics as a [Flow], allowing observation of changes in real-time.
     *
     * @return A [Flow] emitting a list of all [StatEntity] objects.
     */
    @Query("SELECT * FROM stats")
    fun getAllStats(): Flow<List<StatEntity>>

    /**
     * Retrieves all statistics once, as a one-time suspend function.
     *
     * @return A list of all [StatEntity] objects.
     */
    @Query("SELECT * FROM stats")
    suspend fun getAllStatsOnce(): List<StatEntity>

    /**
     * Retrieves a single statistic entry by its ID.
     *
     * @param id The unique ID of the statistic to retrieve.
     * @return The [StatEntity] corresponding to the provided ID, or null if not found.
     */
    @Query("SELECT * FROM stats WHERE id = :id")
    suspend fun getStatById(id: Int): StatEntity?

    /**
     * Inserts a new statistic into the database.
     *
     * If a statistic with the same primary key already exists, the insert is ignored.
     *
     * @param statEntity The [StatEntity] to insert.
     */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(statEntity: StatEntity)
}