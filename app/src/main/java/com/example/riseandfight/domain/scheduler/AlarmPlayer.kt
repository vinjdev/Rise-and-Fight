package com.example.riseandfight.domain.scheduler

/**
 * Interface for playing and stopping alarm sounds.
 *
 * Implementations handle the actual playback of alarm tones or notifications.
 */
interface AlarmPlayer {    
    /**
     * Starts playing the alarm sound.
     *
     * Should handle looping or continuous playback if needed.
     */
    fun playAlarm()

    /**
     * Stops the currently playing alarm sound, if any.
     */
    fun stopAlarm()

	/**
     * Plays a one time success sound
     */
	fun playOneTimeSuccess()

	/**
     * Plays a one time dismiss sound
     */
    fun playOneTimeDismiss()
}