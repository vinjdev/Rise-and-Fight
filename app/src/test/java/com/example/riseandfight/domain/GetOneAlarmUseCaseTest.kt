package com.example.riseandfight.domain

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.GetOneAlarmUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GetOneAlarmUseCaseTest {

    private lateinit var repository: AlarmRepository
    private lateinit var useCase: GetOneAlarmUseCase

    @Before
    fun setup() {
        repository = mockk()
        useCase = GetOneAlarmUseCase(repository)
    }

    @Test
    fun `invoke returns alarm from repository`() = runTest {
        // GIVEN
        val alarm = AlarmModel(
            id = 10L,
            label = "Morning Alarm",
            days = "1111100",
            hour = 7,
            minute = 45,
            enabled = true
        )

        coEvery { repository.getOneAlarm(10L) } returns alarm

        // WHEN
        val result = useCase(10L)

        // THEN
        assert(result == alarm)
        coVerify(exactly = 1) { repository.getOneAlarm(10L) }
    }

    @Test
    fun `invoke handles alarm with default values`() = runTest {
        // GIVEN a record with default model values
        val defaultAlarm = AlarmModel()
        coEvery { repository.getOneAlarm(0L) } returns defaultAlarm

        // WHEN
        val result = useCase(0L)

        // THEN
        assert(result.id == 0L)
        assert(result.label == "")
        assert(result.hour == 0)
        assert(result.enabled == false)
    }

    @Test
    fun `invoke handles disabled alarm`() = runTest {
        // GIVEN
        val disabledAlarm = AlarmModel(
            id = 5,
            label = "Silent Alarm",
            enabled = false
        )
        coEvery { repository.getOneAlarm(5L) } returns disabledAlarm

        // WHEN
        val result = useCase(5L)

        // THEN
        assert(!result.enabled)
    }

    @Test
    fun `invoke handles edge times`() = runTest {
        // GIVEN extreme time values
        val weirdTimeAlarm = AlarmModel(
            id = 99L,
            hour = 23,
            minute = 59
        )
        coEvery { repository.getOneAlarm(99L) } returns weirdTimeAlarm

        // WHEN
        val result = useCase(99L)

        // THEN
        assert(result.hour == 23)
        assert(result.minute == 59)
    }

    @Test
    fun `invoke handles repository returning a non existing alarm placeholder`() = runTest {
        // GIVEN the repository returns a placeholder for non-existing IDs
        val placeholder = AlarmModel(id = -1)
        coEvery { repository.getOneAlarm(999L) } returns placeholder

        // WHEN
        val result = useCase(999L)

        // THEN
        assert(result.id == -1L)
    }
}
