package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use case for observing all alarms as a continuous flow.
 *
 * Encapsulates the logic to fetch all alarms from the repository
 * and emit updates whenever the underlying data changes.
 *
 * @property repository The [AlarmRepository] used to fetch alarms.
 */
class GetAllAlarmsUseCase @Inject constructor(
    private val repository: AlarmRepository
) {
    /**
     * Returns a [Flow] of all alarms.
     *
     * @return A flow emitting lists of [AlarmModel], updating automatically
     *         whenever the repository data changes.
     */
    operator fun invoke(): Flow<List<AlarmModel>>
    {
        return repository.getAllAlarms()
    }
}