package com.example.riseandfight.data.repositories

import com.example.riseandfight.data.database.StatDao
import com.example.riseandfight.data.mappers.toDomain
import com.example.riseandfight.data.mappers.toEntity
import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import javax.inject.Inject

// Implements domain repository interface

class StatRepositoryImpl @Inject constructor(
    private val statDao: StatDao,
) : StatRepository {

    override suspend fun getAllStats(): List<StatModel> {
        return statDao.getAllStatsOnce().map { it.toDomain() }
    }

    override suspend fun insert(stat: StatModel) {
        statDao.insert(stat.toEntity())
    }
}