package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import javax.inject.Inject

/**
 * Use case for retrieving all statistics records from the repository.
 *
 * Encapsulates the logic to fetch statistics and provides a clean interface
 * for higher-level components.
 *
 * @property repository The [StatRepository] used to fetch statistics.
 */
class GetAllStatsUseCase @Inject constructor(
    private val repository: StatRepository
) {
    /**
     * Fetches all statistics records from the repository.
     *
     * @return A list of [StatModel] representing all statistics.
     */
    suspend operator fun invoke(): List<StatModel>
    {
        return repository.getAllStats()
    }
}