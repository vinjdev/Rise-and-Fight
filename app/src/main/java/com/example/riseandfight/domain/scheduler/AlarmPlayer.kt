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
    fun play()

    /**
     * Stops the currently playing alarm sound, if any.
     */
    fun stop()
}