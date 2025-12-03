package com.example.riseandfight.domain.usecases.sound

import com.example.riseandfight.domain.scheduler.AlarmPlayer
import javax.inject.Inject

/**
 * Use case for playing the alarm sound.
 *
 * Encapsulates the logic to trigger the [AlarmPlayer] without exposing
 * the player implementation directly to higher-level components.
 *
 * @property alarmPlayer The [AlarmPlayer] used to play the alarm sound.
 */
class PlayAlarmPlayerUseCase @Inject constructor(
    private val alarmPlayer: AlarmPlayer
) {
    
    /**
     * Plays the alarm sound using the injected [AlarmPlayer].
     */
    operator fun invoke() = alarmPlayer.playAlarm()
}