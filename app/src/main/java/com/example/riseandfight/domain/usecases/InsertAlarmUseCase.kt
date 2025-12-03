package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import javax.inject.Inject

/**
 * Use case for inserting a new alarm into the repository.
 *
 * Encapsulates the logic to add alarms and returns the generated ID,
 * which can be used for scheduling the alarm.
 *
 * @property repository The [AlarmRepository] used to perform the insertion.
 */
class InsertAlarmUseCase @Inject constructor(
    private val repository: AlarmRepository
)
{
    /**
     * Inserts the specified [alarm] into the repository.
     *
     * @param alarm The [AlarmModel] to insert.
     * @return The generated ID of the inserted alarm.
     */
    // needs to return id for alarm scheduling
    suspend operator fun invoke(alarm: AlarmModel): Long
    {
        return repository.insert(alarm)
    }
}