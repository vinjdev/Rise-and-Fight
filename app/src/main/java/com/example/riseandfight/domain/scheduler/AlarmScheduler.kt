package com.example.riseandfight.domain.scheduler

// Interface functions used for setting an alarm
interface AlarmScheduler {
    fun schedule(id: Long,time: Long, message: String) // time is unix time, bitmask for weekdays
    fun cancel(id: Long)
}