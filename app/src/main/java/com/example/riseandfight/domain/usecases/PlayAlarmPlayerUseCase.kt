package com.example.riseandfight.domain.usecases

import com.example.riseandfight.domain.scheduler.AlarmPlayer
import javax.inject.Inject

class PlayAlarmPlayerUseCase @Inject constructor(
    private val alarmPlayer: AlarmPlayer
) {
    operator fun invoke() = alarmPlayer.play()
}