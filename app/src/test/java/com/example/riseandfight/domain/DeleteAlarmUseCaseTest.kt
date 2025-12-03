package com.example.riseandfight.domain

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.DeleteAlarmUseCase
import io.mockk.MockKAnnotations
import io.mockk.coVerify
import io.mockk.coEvery
import io.mockk.impl.annotations.MockK
import io.mockk.confirmVerified
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class DeleteAlarmUseCaseTest {

    @MockK(relaxed = true)
    lateinit var repository: AlarmRepository

    private lateinit var useCase: DeleteAlarmUseCase

    @Before
    fun setup() {
        MockKAnnotations.init(this)
        useCase = DeleteAlarmUseCase(repository)
    }

    @Test
    fun `invoke should delete a valid alarm`() = runTest {
        val alarm = AlarmModel(
            id = 1L,
            label = "Morning Alarm",
            days = "1111111",
            hour = 7,
            minute = 30,
            enabled = true
        )

        useCase(alarm)

        coVerify(exactly = 1) { repository.delete(alarm) }
        confirmVerified(repository)
    }

    @Test
    fun `invoke should delete alarm with default values (edge case)`() = runTest {
        val defaultAlarm = AlarmModel()

        useCase(defaultAlarm)

        coVerify(exactly = 1) { repository.delete(defaultAlarm) }
        confirmVerified(repository)
    }

    @Test
    fun `invoke should delete disabled alarm`() = runTest {
        val alarm = AlarmModel(enabled = false)

        useCase(alarm)

        coVerify(exactly = 1) { repository.delete(alarm) }
        confirmVerified(repository)
    }

    @Test
    fun `invoke should delete alarm with unusual day string (edge case)`() = runTest {
        val alarm = AlarmModel(days = "1010101")

        useCase(alarm)

        coVerify(exactly = 1) { repository.delete(alarm) }
        confirmVerified(repository)
    }

    @Test(expected = RuntimeException::class)
    fun `invoke should propagate exception from repository`() = runTest {
        val alarm = AlarmModel(id = 100)

        coEvery { repository.delete(alarm) } throws RuntimeException("DB error")

        useCase(alarm) // should throw
    }
}
