package com.example.riseandfight.domain
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import com.example.riseandfight.domain.usecases.GetAllAlarmsOnceUseCase
import io.mockk.MockKAnnotations
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.confirmVerified
import io.mockk.impl.annotations.MockK
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test

class GetAllAlarmsOnceUseCaseTest {

    @MockK
    lateinit var repository: AlarmRepository

    private lateinit var useCase: GetAllAlarmsOnceUseCase

    @Before
    fun setup() {
        MockKAnnotations.init(this)
        useCase = GetAllAlarmsOnceUseCase(repository)
    }

    @Test
    fun `invoke returns full alarm list`() = runTest {
        val expected = listOf(
            AlarmModel(
                id = 1,
                label = "Alarm 1",
                days = "1110000",
                hour = 7,
                minute = 30,
                enabled = true
            ),
            AlarmModel(
                id = 2,
                label = "Alarm 2",
                days = "0001110",
                hour = 8,
                minute = 45,
                enabled = false
            )
        )

        coEvery { repository.getAllAlarmsOnce() } returns expected

        val result = useCase()

        assert(result == expected)
        coVerify(exactly = 1) { repository.getAllAlarmsOnce() }
        confirmVerified(repository)
    }

    @Test
    fun `invoke returns empty list (edge case)`() = runTest {
        coEvery { repository.getAllAlarmsOnce() } returns emptyList()

        val result = useCase()

        assert(result.isEmpty())
        coVerify(exactly = 1) { repository.getAllAlarmsOnce() }
        confirmVerified(repository)
    }

    @Test
    fun `invoke returns large list of alarms (stress test)`() = runTest {
        val largeList = List(500) { index ->
            AlarmModel(
                id = index.toLong(),
                label = "Alarm $index",
                days = "1010101",
                hour = index % 24,
                minute = index % 60,
                enabled = index % 2 == 0
            )
        }

        coEvery { repository.getAllAlarmsOnce() } returns largeList

        val result = useCase()

        assert(result.size == 500)
        assert(result.first().id == 0L)
        assert(result.last().id == 499L)

        coVerify(exactly = 1) { repository.getAllAlarmsOnce() }
        confirmVerified(repository)
    }

    @Test(expected = RuntimeException::class)
    fun `invoke propagates repository exceptions`() = runTest {
        coEvery { repository.getAllAlarmsOnce() } throws RuntimeException("DB failure")

        useCase() // should throw
    }
}

