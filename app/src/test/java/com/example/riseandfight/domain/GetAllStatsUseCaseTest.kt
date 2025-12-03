package com.example.riseandfight.domain

import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import com.example.riseandfight.domain.usecases.GetAllStatsUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetAllStatsUseCaseTest {

    private lateinit var repository: StatRepository
    private lateinit var useCase: GetAllStatsUseCase

    @Before
    fun setup() {
        repository = mockk()
        useCase = GetAllStatsUseCase(repository)
    }

    @Test
    fun `invoke returns stats from repository`() = runTest {
        // GIVEN
        val stats = listOf(
            StatModel(id = 1, date = "2025-01-01", taskTime = 120, alarmTime = 30),
            StatModel(id = 2, date = "2025-01-02", taskTime = 300, alarmTime = 60)
        )
        coEvery { repository.getAllStats() } returns stats

        // WHEN
        val result = useCase()

        // THEN
        assert(result == stats)
        coVerify(exactly = 1) { repository.getAllStats() }
    }

    @Test
    fun `invoke returns empty list when repository has no stats`() = runTest {
        // GIVEN
        coEvery { repository.getAllStats() } returns emptyList()

        // WHEN
        val result = useCase()

        // THEN
        assert(result.isEmpty())
    }

    @Test
    fun `invoke handles large dataset`() = runTest {
        // GIVEN
        val largeList = List(1000) { index ->
            StatModel(
                id = index,
                date = "2025-01-${(index % 30) + 1}".padStart(2, '0'),
                taskTime = index * 10,
                alarmTime = index * 2
            )
        }
        coEvery { repository.getAllStats() } returns largeList

        // WHEN
        val result = useCase()

        // THEN
        assert(result.size == 1000)
        assert(result.first().id == 0)
        assert(result.last().id == 999)
    }

    @Test
    fun `invoke handles duplicate records`() = runTest {
        // GIVEN
        val duplicates = listOf(
            StatModel(id = 5, date = "2025-02-15", taskTime = 200, alarmTime = 50),
            StatModel(id = 5, date = "2025-02-15", taskTime = 200, alarmTime = 50)
        )
        coEvery { repository.getAllStats() } returns duplicates

        // WHEN
        val result = useCase()

        // THEN
        assert(result.size == 2)
        assert(result[0] == result[1])
    }

    @Test
    fun `invoke handles stats with zero or negative times`() = runTest {
        // GIVEN
        val extremeValues = listOf(
            StatModel(id = 1, date = "2025-03-01", taskTime = 0, alarmTime = 0),
            StatModel(id = 2, date = "2025-03-02", taskTime = -10, alarmTime = -5)
        )
        coEvery { repository.getAllStats() } returns extremeValues

        // WHEN
        val result = useCase()

        // THEN
        assert(result[0].taskTime == 0)
        assert(result[1].taskTime == -10)
    }
}

