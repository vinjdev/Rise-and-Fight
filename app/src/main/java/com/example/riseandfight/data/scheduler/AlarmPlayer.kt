package com.example.riseandfight.data.scheduler

import android.content.Context
import android.media.MediaPlayer
import android.util.Log
import com.example.riseandfight.R
import com.example.riseandfight.domain.scheduler.AlarmPlayer
import javax.inject.Inject

// One time alarm sound volume, DEPENDED on system volume
// Does not override
const val ONE_TIME_SOUND_VOLUME = 1.0f

/**
 * Implementation of [AlarmPlayer] that plays alarm sounds using [MediaPlayer].
 *
 * Plays the alarm sound from the app's resources (R.raw.pipes) and loops it
 * until [stop] is called.
 *
 * @property context The [Context] used to access resources.
 */
class AlarmPlayerImpl @Inject constructor(
    private val context: Context
) : AlarmPlayer {
    private var mediaPlayer: MediaPlayer? = null


    /**
     * Starts playing the alarm sound in a loop.
     *
     * Stops any currently playing sound before starting a new one.
     */
    override fun playAlarm() {
        stopAlarm()
        mediaPlayer = MediaPlayer.create(context, R.raw.pipes)
        mediaPlayer?.isLooping = true
        mediaPlayer?.start()
    }

    /**
     * Stops playing the alarm sound and releases the [MediaPlayer] resources.
     */
    override fun stopAlarm() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    override fun playOneTimeSuccess() {
        stopAlarm()
        val mediaPlayer = MediaPlayer.create(context, R.raw.check)
        mediaPlayer.setOnCompletionListener { mp ->
            mp.release()
        }
        mediaPlayer.setVolume(ONE_TIME_SOUND_VOLUME, ONE_TIME_SOUND_VOLUME)
        mediaPlayer?.start()
    }
    override fun playOneTimeDismiss() {
        stopAlarm()
        val mediaPlayer = MediaPlayer.create(context, R.raw.dismiss)
        mediaPlayer.setOnCompletionListener { mp ->
            mp.release()
        }
        mediaPlayer.setVolume(ONE_TIME_SOUND_VOLUME, ONE_TIME_SOUND_VOLUME)
        mediaPlayer?.start()
    }
}