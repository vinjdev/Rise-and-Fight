package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.scheduler.AlarmScheduler
import javax.inject.Inject

class CancelAlarmUseCase @Inject constructor(
    private val alarmScheduler: AlarmScheduler
) {
    operator fun invoke(id: Long) {
        alarmScheduler.cancel(id)
    }
}