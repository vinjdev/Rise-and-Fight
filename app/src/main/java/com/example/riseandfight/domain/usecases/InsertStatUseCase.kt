package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.repositories.StatRepository
import javax.inject.Inject

class InsertStatUseCase @Inject constructor(
    private val repository: StatRepository
)
{
    suspend operator fun invoke(stat: StatModel)
    {
        repository.insert(stat)
    }
}