package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import javax.inject.Inject

/**
 * Use case for deleting an alarm from the repository.
 *
 * Encapsulates the deletion logic and provides a clean interface
 * for higher-level components to remove alarms.
 *
 * @property repository The [AlarmRepository] used to perform the deletion.
 */
class DeleteAlarmUseCase@Inject constructor(
    private val repository: AlarmRepository
)
{
    /**
     * Deletes the specified [alarm] from the repository.
     *
     * @param alarm The [AlarmModel] to delete.
     */
    suspend operator fun invoke(alarm: AlarmModel)
    {
        repository.delete(alarm)
    }
}