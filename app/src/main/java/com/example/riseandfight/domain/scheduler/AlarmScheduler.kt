package com.example.riseandfight.domain.scheduler

// Interface functions used for setting an alarm
interface AlarmScheduler {
    fun schedule(time: Long, message: String)
    fun cancel()
}