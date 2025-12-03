package com.example.riseandfight.domain.usecases.sound

import com.example.riseandfight.domain.scheduler.AlarmPlayer
import javax.inject.Inject

/**
 * Use case for stopping the alarm sound.
 *
 * Encapsulates the logic to stop the [AlarmPlayer] without exposing
 * the player implementation directly to higher-level components.
 *
 * @property alarmPlayer The [AlarmPlayer] used to stop the alarm sound.
 */
class StopAlarmPlayerUseCase @Inject constructor(
    private val alarmPlayer: AlarmPlayer
){
    
    /**
     * Stops the alarm sound using the injected [AlarmPlayer].
     */
    operator fun invoke() = alarmPlayer.stopAlarm()
}