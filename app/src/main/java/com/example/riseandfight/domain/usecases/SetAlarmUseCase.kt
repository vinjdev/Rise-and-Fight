package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.scheduler.AlarmScheduler
import javax.inject.Inject

class SetAlarmUseCase @Inject constructor(
    private val scheduler: AlarmScheduler
){
    suspend operator fun invoke(id: Long, time: Long, msg: String) {
        scheduler.schedule(id, time, msg)
    }
}