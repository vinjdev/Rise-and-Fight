package com.example.riseandfight.domain.scheduler

/**
 * Interface for scheduling and canceling alarms.
 *
 * Implementations handle setting exact alarms that may wake the device
 * and triggering notifications or other actions at the specified time.
 */
interface AlarmScheduler {
    /**
     * Schedules an alarm with the given ID, trigger time, and message.
     *
     * @param id Unique identifier for the alarm.
     * @param time The trigger time in milliseconds since epoch (Unix time).
     * @param message The message or label to associate with the alarm.
     */
    fun schedule(id: Long,time: Long, message: String)

    /**
     * Cancels a previously scheduled alarm.
     *
     * @param id The unique identifier of the alarm to cancel.
     */
    fun cancel(id: Long)
}