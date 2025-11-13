package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import javax.inject.Inject

class GetAllStatsUseCase @Inject constructor(
    private val repository: StatRepository
) {
    suspend operator fun invoke(): List<StatModel>
    {
        return repository.getAllStats()
    }
}