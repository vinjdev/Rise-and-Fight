package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.scheduler.AlarmScheduler
import javax.inject.Inject

/**
     * Schedules an alarm with the given [id], [time], and [msg].
     *
     * @param id The unique identifier for the alarm.
     * @param time The trigger time in milliseconds since epoch.
     * @param msg The message to display when the alarm fires.
*/
class SetAlarmUseCase @Inject constructor(
    private val scheduler: AlarmScheduler
) {
    operator fun invoke(id: Long, time: Long, msg: String) {
        scheduler.schedule(id,time,msg)
    }
}