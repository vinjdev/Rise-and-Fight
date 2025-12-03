package com.example.riseandfight.domain

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.UpdateAlarmUseCase
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test

class UpdateAlarmUseCaseTest {

    private lateinit var repository: AlarmRepository
    private lateinit var useCase: UpdateAlarmUseCase

    @Before
    fun setUp() {
        repository = mockk(relaxed = true)
        useCase = UpdateAlarmUseCase(repository)
    }

    @Test
    fun `invoke should update alarm in repository`() = runBlocking {
        // Arrange
        val alarm = AlarmModel(
            id = 1L,
            label = "Morning Alarm",
            days = "1111100",
            hour = 7,
            minute = 30,
            enabled = true
        )

        // Act
        useCase.invoke(alarm)

        // Assert
        coVerify(exactly = 1) { repository.update(alarm) }
    }

    // ---------- EDGE CASE TESTS ---------- //

    @Test
    fun `invoke should update alarm even if label is empty`() = runBlocking {
        val alarm = AlarmModel(
            id = 2L,
            label = "",
            days = "0000000",
            hour = 0,
            minute = 0,
            enabled = false
        )

        useCase(alarm)

        coVerify { repository.update(alarm) }
    }

    @Test
    fun `invoke should update alarm with invalid days string`() = runBlocking {
        val alarm = AlarmModel(
            id = 3L,
            label = "Invalid days",
            days = "XYZ123", // malformed but should still be passed through
            hour = 12,
            minute = 0,
            enabled = true
        )

        useCase(alarm)

        coVerify { repository.update(alarm) }
    }

    @Test
    fun `invoke should update alarm with negative time values`() = runBlocking {
        val alarm = AlarmModel(
            id = 4L,
            label = "Negative time",
            days = "1111111",
            hour = -1,
            minute = -10,
            enabled = true
        )

        useCase(alarm)

        coVerify { repository.update(alarm) }
    }

    @Test
    fun `invoke should update alarm with hour and minute at upper edges`() = runBlocking {
        val alarm = AlarmModel(
            id = 5L,
            label = "Upper limits",
            days = "1111111",
            hour = 23,
            minute = 59,
            enabled = true
        )

        useCase(alarm)

        coVerify { repository.update(alarm) }
    }

    @Test
    fun `invoke should update alarm with disabled state`() = runBlocking {
        val alarm = AlarmModel(
            id = 6L,
            label = "Disabled alarm",
            days = "1010101",
            hour = 8,
            minute = 20,
            enabled = false
        )

        useCase(alarm)

        coVerify { repository.update(alarm) }
    }

    @Test
    fun `invoke should update alarm even if id is zero`() = runBlocking {
        val alarm = AlarmModel(
            id = 0L,
            label = "Zero ID alarm",
            days = "1110000",
            hour = 9,
            minute = 45,
            enabled = true
        )

        useCase(alarm)

        coVerify { repository.update(alarm) }
    }
}