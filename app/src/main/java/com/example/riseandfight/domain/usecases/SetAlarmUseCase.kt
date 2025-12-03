package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.scheduler.AlarmScheduler
import javax.inject.Inject

/**
 * Use case for scheduling an alarm using the [AlarmScheduler].
 *
 * Encapsulates the logic to set an exact alarm with a message and ID.
 *
 * @property scheduler The [AlarmScheduler] used to schedule the alarm.
 */
class SetAlarmUseCase @Inject constructor(
    private val scheduler: AlarmScheduler
){
    /**
     * Schedules an alarm with the given [id], [time], and [msg].
     *
     * @param id The unique identifier for the alarm.
     * @param time The trigger time in milliseconds since epoch.
     * @param msg The message to display when the alarm fires.
     */
    suspend operator fun invoke(id: Long, time: Long, msg: String) {
        scheduler.schedule(id, time, msg)
    }
}