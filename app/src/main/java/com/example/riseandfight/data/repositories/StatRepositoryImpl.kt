package com.example.riseandfight.data.repositories

import com.example.riseandfight.data.database.StatDao
import com.example.riseandfight.data.mappers.toDomain
import com.example.riseandfight.data.mappers.toEntity
import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import javax.inject.Inject

/**
 * Implementation of [StatRepository] that interacts with [StatDao]
 * to perform database operations for statistics.
 *
 * Uses mappers to convert between database [StatEntity] objects and
 * domain [StatModel] objects.
 *
 * @property statDao The DAO used for accessing statistics data.
 */
class StatRepositoryImpl @Inject constructor(
    private val statDao: StatDao,
) : StatRepository {
    /**
     * Retrieves all statistics from the database as a list of [StatModel].
     *
     * @return A list of all statistics in the domain model.
     */
    override suspend fun getAllStats(): List<StatModel> {
        return statDao.getAllStatsOnce().map { it.toDomain() }
    }

    /**
     * Inserts a new statistic into the database.
     *
     * @param stat The [StatModel] to insert.
     */
    override suspend fun insert(stat: StatModel) {
        statDao.insert(stat.toEntity())
    }
}