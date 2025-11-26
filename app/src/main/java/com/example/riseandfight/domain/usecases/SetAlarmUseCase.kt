package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.scheduler.AlarmScheduler

class SetAlarmUseCase (
    private val scheduler: AlarmScheduler
){
    operator fun invoke(id: Long, time: Long, msg: String) {
        scheduler.schedule(id, time, msg)
    }
}