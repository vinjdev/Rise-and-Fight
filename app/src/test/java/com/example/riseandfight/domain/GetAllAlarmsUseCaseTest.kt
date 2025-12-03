package com.example.riseandfight.domain

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.GetAllAlarmsUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetAllAlarmsUseCaseTest {

    private lateinit var repository: AlarmRepository
    private lateinit var useCase: GetAllAlarmsUseCase

    @Before
    fun setup() {
        repository = mockk()
        useCase = GetAllAlarmsUseCase(repository)
    }

    @Test
    fun `invoke returns flow from repository`() = runTest {
        // GIVEN
        val alarms = listOf(
            AlarmModel(id = 1, label = "Morning", hour = 7, minute = 0),
            AlarmModel(id = 2, label = "Workout", hour = 18, minute = 30)
        )

        coEvery { repository.getAllAlarms() } returns flowOf(alarms)

        // WHEN
        val result = useCase().first()

        // THEN
        assert(result == alarms)
        coVerify(exactly = 1) { repository.getAllAlarms() }
    }

    @Test
    fun `invoke handles empty alarm list`() = runTest {
        // GIVEN
        coEvery { repository.getAllAlarms() } returns flowOf(emptyList())

        // WHEN
        val result = useCase().first()

        // THEN
        assert(result.isEmpty())
    }

    @Test
    fun `invoke emits updates when repository flow changes`() = runTest {
        // GIVEN
        val stateFlow = MutableStateFlow<List<AlarmModel>>(emptyList())
        coEvery { repository.getAllAlarms() } returns stateFlow

        // WHEN
        val emissions = mutableListOf<List<AlarmModel>>()

        val collectorJob = launch {
            useCase().take(3).toList(emissions)
        }

        // Let the collector receive the initial emptyList()
         advanceUntilIdle()

        // 1st update
        stateFlow.value = listOf(
            AlarmModel(id = 1, label = "Alarm1")
        )
        advanceUntilIdle()

        // 2nd update
        stateFlow.value = listOf(
            AlarmModel(id = 1, label = "Alarm1"),
            AlarmModel(id = 2, label = "Alarm2")
        )
        advanceUntilIdle()

        collectorJob.join() // ensure collection is done

        // THEN
        assert(emissions.size == 3)
        assert(emissions[0].isEmpty())
        assert(emissions[1] == listOf(AlarmModel(id = 1, label = "Alarm1")))
        assert(
            emissions[2] ==
                    listOf(
                        AlarmModel(id = 1, label = "Alarm1"),
                        AlarmModel(id = 2, label = "Alarm2")
                    )
        )
    }


    // Helper: Collects exactly N emissions from a Flow<>
    private suspend fun <T> collectEmissions(
        flow: Flow<T>,
        count: Int,
        triggerUpdates: () -> Unit
    ): List<T> {
        val collector = flow.take(count).toList(mutableListOf())
        triggerUpdates()
        return collector
    }
}
