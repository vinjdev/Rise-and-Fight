package com.example.riseandfight.data

import android.util.Log
import com.example.riseandfight.data.database.AlarmDao
import com.example.riseandfight.data.mappers.toDomain
import com.example.riseandfight.data.mappers.toEntity
import com.example.riseandfight.data.model.AlarmEntity
import com.example.riseandfight.data.repositories.AlarmRepositoryImpl
import com.example.riseandfight.domain.models.AlarmModel
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test
import io.mockk.*
import junit.framework.Assert.assertEquals

class AlarmRepositoryImplTest {

    private lateinit var alarmDao: AlarmDao
    private lateinit var repository: AlarmRepositoryImpl

    @Before
    fun setup() {
        alarmDao = mockk(relaxed = true)
        repository = AlarmRepositoryImpl(alarmDao)
        mockkStatic(Log::class)
        every { Log.d(any(), any()) } returns 0
    }

    // ---------------------------------------------------------
    // getAllAlarms (Flow)
    // ---------------------------------------------------------
    @Test
    fun `getAllAlarms should map entity list to domain list`() = runBlocking {
        val entity = AlarmEntity(
            id = 1,
            label = "Test",
            days = "1110000",
            hour = 7,
            minute = 30,
            enabled = true
        )

        every { alarmDao.getAllAlarms() } returns flowOf(listOf(entity))

        val emitted = repository.getAllAlarms()

        emitted.collect { list ->
            assertEquals(1, list.size)
            assertEquals(entity.toDomain(), list[0])
        }
    }

    // ---------------------------------------------------------
    // getAllAlarmsOnce
    // ---------------------------------------------------------
    @Test
    fun `getAllAlarmsOnce returns mapped domain list`() = runBlocking {
        val entity = AlarmEntity(2, "A", "0000000", 6, 0, false)

        coEvery { alarmDao.getAllAlarmsOnce() } returns listOf(entity)

        val result = repository.getAllAlarmsOnce()

        assertEquals(listOf(entity.toDomain()), result)
    }

    @Test
    fun `getAllAlarmsOnce returns empty list`() = runBlocking {
        coEvery { alarmDao.getAllAlarmsOnce() } returns emptyList()

        val result = repository.getAllAlarmsOnce()

        assertEquals(0, result.size)
    }

    // ---------------------------------------------------------
    // getOneAlarm
    // ---------------------------------------------------------
    @Test
    fun `getOneAlarm returns mapped domain model`() = runBlocking {
        val entity = AlarmEntity(3, "X", "1111111", 8, 15, true)

        coEvery { alarmDao.getAlarmById(3) } returns entity

        val result = repository.getOneAlarm(3)

        assertEquals(entity.toDomain(), result)
    }

    @Test(expected = Exception::class)
    fun `getOneAlarm throws when dao throws`() {
        runBlocking {
            coEvery { alarmDao.getAlarmById(any()) } throws Exception("DB error")

            repository.getOneAlarm(99)
        }
    }

    // ---------------------------------------------------------
    // insert
    // ---------------------------------------------------------
    @Test
    fun `insert returns id from dao`() = runBlocking {
        val model = AlarmModel(
            id = 0,
            label = "Insert",
            days = "1010101",
            hour = 9,
            minute = 45,
            enabled = true
        )
        val entity = model.toEntity()

        coEvery { alarmDao.insert(entity) } returns 55L

        val result = repository.insert(model)

        assertEquals(55L, result)
    }

    @Test
    fun `insert returns 0 when dao throws`() = runBlocking {
        val model = AlarmModel(
            id = 10,
            label = "Bad",
            days = "0000000",
            hour = 5,
            minute = 5,
            enabled = false
        )
        val entity = model.toEntity()

        coEvery { alarmDao.insert(entity) } throws RuntimeException("Insert fail")

        val result = repository.insert(model)

        assertEquals(0L, result)
    }

    // ---------------------------------------------------------
    // update
    // ---------------------------------------------------------
    @Test
    fun `update calls dao update`() = runBlocking {
        val model = AlarmModel(
            id = 11,
            label = "Upd",
            days = "1110000",
            hour = 10,
            minute = 0,
            enabled = true
        )
        val entity = model.toEntity()

        repository.update(model)

        coVerify { alarmDao.update(entity) }
    }

    @Test
    fun `update does not throw when dao throws`() = runBlocking {
        val model = AlarmModel(
            id = 12,
            label = "ErrUpd",
            days = "0000001",
            hour = 6,
            minute = 30,
            enabled = true
        )
        val entity = model.toEntity()

        coEvery { alarmDao.update(entity) } throws RuntimeException("Update error")

        // Should **not** throw
        repository.update(model)
    }

    // ---------------------------------------------------------
    // delete
    // ---------------------------------------------------------
    @Test
    fun `delete calls dao delete`() = runBlocking {
        val model = AlarmModel(
            id = 13,
            label = "Del",
            days = "0101010",
            hour = 4,
            minute = 20,
            enabled = false
        )
        val entity = model.toEntity()

        repository.delete(model)

        coVerify { alarmDao.delete(entity) }
    }

    @Test(expected = Exception::class)
    fun `delete throws when dao throws`() {
        runBlocking {
            val model = AlarmModel(
                id = 14,
                label = "DelErr",
                days = "1111111",
                hour = 12,
                minute = 0,
                enabled = false
            )
            val entity = model.toEntity()

            coEvery { alarmDao.delete(entity) } throws RuntimeException("Delete fail")

            repository.delete(model)
        }
    }
}