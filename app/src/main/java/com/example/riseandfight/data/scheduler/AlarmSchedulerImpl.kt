package com.example.riseandfight.data.scheduler

import android.content.Context
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import android.app.AlarmManager
import javax.inject.Inject

// Implements the alarm manger used for scheduling alarms
class AlarmSchedulerImpl @Inject constructor(
    private val context: Context
) : AlarmScheduler {

    // Referenced from the android os, trigger the alarm with intent
    private val alarmMngr = context.getSystemService(AlarmManager::class.java)

    override fun schedule(time: Long, message: String) {

    }

    override fun cancel() {
        TODO("Not yet implemented")
    }
}