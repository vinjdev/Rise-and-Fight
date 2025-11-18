package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.scheduler.AlarmScheduler

class SetAlarmUseCase (
    private val scheduler: AlarmScheduler
){
    operator fun invoke(time: Long, msg: String) {
        scheduler.schedule(time, msg)
    }
}