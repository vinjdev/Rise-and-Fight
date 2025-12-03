package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import javax.inject.Inject

/**
 * Use case for inserting a new statistics record into the repository.
 *
 * Encapsulates the logic for adding a [StatModel] entry to the data source.
 *
 * @property repository The [StatRepository] used to perform the insertion.
 */
class InsertStatUseCase @Inject constructor(
    private val repository: StatRepository
)
{
    /**
     * Inserts the specified [stat] into the repository.
     *
     * @param stat The [StatModel] to insert.
     */
    suspend operator fun invoke(stat: StatModel)
    {
        repository.insert(stat)
    }
}