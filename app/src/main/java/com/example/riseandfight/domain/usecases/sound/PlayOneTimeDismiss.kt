package com.example.riseandfight.domain.usecases.sound

import com.example.riseandfight.domain.scheduler.AlarmPlayer
import javax.inject.Inject

class PlayOneTimeDismiss @Inject constructor(
    private val alarmPlayer: AlarmPlayer
) {
    operator fun invoke() = alarmPlayer.playOneTimeDismiss()
}