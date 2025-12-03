package com.example.riseandfight.domain

import com.example.riseandfight.domain.scheduler.AlarmScheduler
import com.example.riseandfight.domain.usecases.SetAlarmUseCase
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Test

class SetAlarmUseCaseTest {

    private lateinit var scheduler: AlarmScheduler
    private lateinit var useCase: SetAlarmUseCase

    @Before
    fun setUp() {
        scheduler = mockk(relaxed = true)
        useCase = SetAlarmUseCase(scheduler)
    }

    @Test
    fun `invoke should call scheduler with correct parameters`() {
        // Arrange
        val id = 10L
        val time = 1735699200000L
        val msg = "Wake up!"

        // Act
        useCase(id, time, msg)

        // Assert
        verify(exactly = 1) { scheduler.schedule(id, time, msg) }
    }

    // ---------- EDGE CASES ---------- //

    @Test
    fun `invoke should handle zero time`() {
        val id = 1L
        val time = 0L
        val msg = "Zero time"

        useCase(id, time, msg)

        verify { scheduler.schedule(id, time, msg) }
    }

    @Test
    fun `invoke should handle negative time`() {
        val id = 2L
        val time = -1000L
        val msg = "Negative time"

        useCase(id, time, msg)

        verify { scheduler.schedule(id, time, msg) }
    }

    @Test
    fun `invoke should handle empty message`() {
        val id = 3L
        val time = 1000L
        val msg = ""

        useCase(id, time, msg)

        verify { scheduler.schedule(id, time, msg) }
    }

    @Test
    fun `invoke should handle very large id and time`() {
        val id = Long.MAX_VALUE
        val time = Long.MAX_VALUE
        val msg = "Huge values"

        useCase(id, time, msg)

        verify { scheduler.schedule(id, time, msg) }
    }

    @Test
    fun `invoke should handle negative id`() {
        val id = -5L
        val time = 5000L
        val msg = "Negative ID"

        useCase(id, time, msg)

        verify { scheduler.schedule(id, time, msg) }
    }
}

