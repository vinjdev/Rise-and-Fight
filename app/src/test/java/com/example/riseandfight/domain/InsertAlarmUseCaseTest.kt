package com.example.riseandfight.domain

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.InsertAlarmUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class InsertAlarmUseCaseTest {

    private lateinit var repository: AlarmRepository
    private lateinit var useCase: InsertAlarmUseCase

    @Before
    fun setup() {
        repository = mockk()
        useCase = InsertAlarmUseCase(repository)
    }

    @Test
    fun `invoke inserts alarm and returns generated id`() = runTest {
        // GIVEN
        val alarm = AlarmModel(
            label = "Morning",
            hour = 7,
            minute = 30,
            days = "1111100",
            enabled = true
        )

        coEvery { repository.insert(alarm) } returns 123L

        // WHEN
        val result = useCase(alarm)

        // THEN
        assert(result == 123L)
        coVerify(exactly = 1) { repository.insert(alarm) }
    }

    @Test
    fun `invoke inserts default alarm`() = runTest {
        // GIVEN default model
        val defaultAlarm = AlarmModel()

        coEvery { repository.insert(defaultAlarm) } returns 1L

        // WHEN
        val result = useCase(defaultAlarm)

        // THEN
        assert(result == 1L)
        assert(defaultAlarm.id == 0L) // ID ignored on insert
    }

    @Test
    fun `invoke handles disabled alarm insert`() = runTest {
        val disabledAlarm = AlarmModel(
            label = "Disabled Alarm",
            enabled = false
        )

        coEvery { repository.insert(disabledAlarm) } returns 44L

        val result = useCase(disabledAlarm)

        assert(result == 44L)
    }

    @Test
    fun `invoke handles repository returning negative id`() = runTest {
        // Some databases use -1 to signal a failed insert
        val alarm = AlarmModel(label = "Bad Insert")

        coEvery { repository.insert(alarm) } returns -1L

        val result = useCase(alarm)

        assert(result == -1L)
    }

    @Test
    fun `invoke handles insert with extreme time values`() = runTest {
        val alarm = AlarmModel(
            label = "Weird Late Alarm",
            hour = 23,
            minute = 59
        )

        coEvery { repository.insert(alarm) } returns 99L

        val result = useCase(alarm)

        assert(result == 99L)
        assert(alarm.hour == 23)
        assert(alarm.minute == 59)
    }

    @Test(expected = Exception::class)
    fun `invoke propagates repository exceptions`() = runTest {
        val alarm = AlarmModel(label = "Crash Test")

        coEvery { repository.insert(alarm) } throws Exception("DB error")

        // WHEN – THEN (exception is expected)
        useCase(alarm)
    }
}
