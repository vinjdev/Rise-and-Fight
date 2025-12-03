package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import javax.inject.Inject

/**
 * Use case for updating an existing alarm in the repository.
 *
 * Encapsulates the logic for modifying an [AlarmModel] without exposing
 * repository implementation details to higher-level components.
 *
 * @property repository The [AlarmRepository] used to perform the update.
 */
class UpdateAlarmUseCase @Inject constructor(
    private val repository: AlarmRepository
)
{
    /**
     * Updates the specified [alarm] in the repository.
     *
     * @param alarm The [AlarmModel] to update.
     */
    suspend operator fun invoke(alarm: AlarmModel)
    {
        repository.update(alarm)
    }
}