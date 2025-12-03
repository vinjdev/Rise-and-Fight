package com.example.riseandfight.domain

import com.example.riseandfight.domain.scheduler.AlarmScheduler
import com.example.riseandfight.domain.usecases.CancelAlarmUseCase
import io.mockk.mockk
import io.mockk.verify
import org.junit.Before
import org.junit.Test

class CancelAlarmUseCaseTest {

    private lateinit var scheduler: AlarmScheduler
    private lateinit var useCase: CancelAlarmUseCase

    @Before
    fun setUp() {
        scheduler = mockk(relaxed = true)
        useCase = CancelAlarmUseCase(scheduler)
    }

    @Test
    fun `invoke should call scheduler cancel with correct id`() {
        // Arrange
        val id = 10L

        // Act
        useCase(id)

        // Assert
        verify(exactly = 1) { scheduler.cancel(id) }
    }

    // ---------- EDGE CASE TESTS ---------- //

    @Test
    fun `invoke should handle id equal to zero`() {
        val id = 0L

        useCase(id)

        verify { scheduler.cancel(id) }
    }

    @Test
    fun `invoke should handle negative id`() {
        val id = -5L

        useCase(id)

        verify { scheduler.cancel(id) }
    }

    @Test
    fun `invoke should handle very large id`() {
        val id = Long.MAX_VALUE

        useCase(id)

        verify { scheduler.cancel(id) }
    }

    @Test
    fun `invoke should handle very small id`() {
        val id = Long.MIN_VALUE

        useCase(id)

        verify { scheduler.cancel(id) }
    }
}