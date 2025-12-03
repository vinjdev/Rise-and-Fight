package com.example.riseandfight.domain.scheduler

interface AlarmPlayer {
    fun playAlarm()
    fun stopAlarm()
    fun playOneTimeSuccess()
    fun playOneTimeDismiss()
}