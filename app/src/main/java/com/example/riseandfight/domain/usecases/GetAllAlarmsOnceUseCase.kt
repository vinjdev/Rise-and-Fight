package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.repositories.AlarmRepository
import javax.inject.Inject

class GetAllAlarmsOnceUseCase @Inject constructor(
    private val repository: AlarmRepository
) {
    suspend operator fun invoke(): List<AlarmModel> {
        return repository.getAllAlarmsOnce()
    }
}