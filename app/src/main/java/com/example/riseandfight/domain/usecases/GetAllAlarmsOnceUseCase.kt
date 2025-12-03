package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import javax.inject.Inject

/**
 * Use case for retrieving all alarms as a one-time snapshot.
 *
 * Encapsulates the logic to fetch all alarms from the repository
 * without observing continuous updates.
 *
 * @property repository The [AlarmRepository] used to fetch alarms.
 */
class GetAllAlarmsOnceUseCase @Inject constructor(
    private val repository: AlarmRepository
) {
    /**
     * Fetches all alarms from the repository.
     *
     * @return A list of [AlarmModel] representing all alarms.
     */
    suspend operator fun invoke(): List<AlarmModel> {
        return repository.getAllAlarmsOnce()
    }
}