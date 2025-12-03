package com.example.riseandfight.domain.repositories

import com.example.riseandfight.domain.models.StatModel

/**
 * Repository interface for managing statistics records in the domain layer.
 *
 * Defines the contract for retrieving and inserting statistical data.
 * Implementations may use Room or other storage mechanisms.
 */
interface StatRepository {
    /**
     * Inserts a new statistics record into the repository.
     *
     * @param stat The [StatModel] to insert.
     */
    suspend fun insert(stat: StatModel)

    /**
     * Returns all statistics records as a list.
     *
     * @return A list of [StatModel].
     */
    suspend fun getAllStats(): List<StatModel>
}