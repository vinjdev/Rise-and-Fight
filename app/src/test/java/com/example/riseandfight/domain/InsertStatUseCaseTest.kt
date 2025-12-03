package com.example.riseandfight.domain

import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import com.example.riseandfight.domain.usecases.InsertStatUseCase
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Before
import org.junit.Test

class InsertStatUseCaseTest {

    private lateinit var repository: StatRepository
    private lateinit var useCase: InsertStatUseCase

    @Before
    fun setUp() {
        repository = mockk(relaxed = true)
        useCase = InsertStatUseCase(repository)
    }

    @Test
    fun `invoke should insert stat into repository`() = runBlocking {
        // Arrange
        val stat = StatModel(
            id = 1,
            date = "2025-02-01",
            taskTime = 120,
            alarmTime = 30
        )

        // Act
        useCase.invoke(stat)

        // Assert
        coVerify(exactly = 1) { repository.insert(stat) }
    }

    // ---------- EDGE CASE TESTS ---------- //

    @Test
    fun `invoke should insert stat with empty date`() = runBlocking {
        val stat = StatModel(
            id = 2,
            date = "",
            taskTime = 10,
            alarmTime = 5
        )

        useCase.invoke(stat)

        coVerify { repository.insert(stat) }
    }

    @Test
    fun `invoke should insert stat with zero times`() = runBlocking {
        val stat = StatModel(
            id = 3,
            date = "2025-02-01",
            taskTime = 0,
            alarmTime = 0
        )

        useCase.invoke(stat)

        coVerify { repository.insert(stat) }
    }

    @Test
    fun `invoke should insert stat with negative values`() = runBlocking {
        val stat = StatModel(
            id = 4,
            date = "2025-02-01",
            taskTime = -10,
            alarmTime = -5
        )

        useCase.invoke(stat)

        coVerify { repository.insert(stat) }
    }

    @Test
    fun `invoke should insert stat even if id is zero`() = runBlocking {
        val stat = StatModel(
            id = 0,
            date = "2025-02-01",
            taskTime = 50,
            alarmTime = 15
        )

        useCase.invoke(stat)

        coVerify { repository.insert(stat) }
    }
}