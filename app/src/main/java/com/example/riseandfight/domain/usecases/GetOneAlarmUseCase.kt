package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import javax.inject.Inject

/**
 * Use case for retrieving a single alarm by its ID.
 *
 * Encapsulates the logic to fetch an individual alarm from the repository.
 *
 * @property repository The [AlarmRepository] used to fetch the alarm.
 */
class GetOneAlarmUseCase @Inject constructor(
    private val repository: AlarmRepository
) {
    /**
     * Fetches the alarm with the specified [id].
     *
     * @param id The unique identifier of the alarm to retrieve.
     * @return The corresponding [AlarmModel].
     */
    suspend operator fun invoke(id: Long): AlarmModel
    {
        return repository.getOneAlarm(id)
    }
}