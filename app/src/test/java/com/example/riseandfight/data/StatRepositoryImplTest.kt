package com.example.riseandfight.data

import com.example.riseandfight.data.database.StatDao
import com.example.riseandfight.data.mappers.toDomain
import com.example.riseandfight.data.mappers.toEntity
import com.example.riseandfight.data.model.StatEntity
import com.example.riseandfight.data.repositories.StatRepositoryImpl
import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import io.mockk.*
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class StatRepositoryImplTest {

    private lateinit var statDao: StatDao
    private lateinit var repository: StatRepository

    @Before
    fun setup() {
        statDao = mockk(relaxed = true)
        repository = StatRepositoryImpl(statDao)
    }

    // ---------------------------------------------------------
    // getAllStats
    // ---------------------------------------------------------
    @Test
    fun `getAllStats returns mapped list`() = runBlocking {
        val entity = StatEntity(1, "2025-12-03", 120, 60)
        coEvery { statDao.getAllStatsOnce() } returns listOf(entity)

        val result = repository.getAllStats()

        assertEquals(listOf(entity.toDomain()), result)
    }

    @Test
    fun `getAllStats returns empty list when dao returns empty`() = runBlocking {
        coEvery { statDao.getAllStatsOnce() } returns emptyList()

        val result = repository.getAllStats()

        assertEquals(0, result.size)
    }

    @Test(expected = Exception::class)
    fun `getAllStats throws when dao throws`() {
        runBlocking {
            coEvery { statDao.getAllStatsOnce() } throws Exception("DB error")
            repository.getAllStats()
        }
    }

    // ---------------------------------------------------------
    // insert
    // ---------------------------------------------------------
    @Test
    fun `insert calls dao with correct entity`() = runBlocking {
        val model = StatModel(0, "2025-12-03", 30, 15)
        val entity = model. toEntity()

        repository.insert(model)

        coVerify { statDao.insert(entity) }
    }

    @Test(expected = Exception::class)
    fun `insert throws when dao throws`() {
        runBlocking {
            val model = StatModel(1, "2025-12-03", 50, 20)
            val entity = model.toEntity()
            coEvery { statDao.insert(entity) } throws Exception("Insert fail")

            repository.insert(model)
        }
    }
}