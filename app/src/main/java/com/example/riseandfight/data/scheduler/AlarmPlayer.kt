package com.example.riseandfight.data.scheduler

import android.content.Context
import android.media.MediaPlayer
import android.util.Log
import com.example.riseandfight.R
import com.example.riseandfight.domain.scheduler.AlarmPlayer
import javax.inject.Inject

/*
*   Alarm player
* */
const val ONE_TIME_SOUND_VOLUME = 1.0f

class AlarmPlayerImpl @Inject constructor(
    private val context: Context
) : AlarmPlayer {
    private var mediaPlayer: MediaPlayer? = null

    override fun playAlarm() {
        stopAlarm()
        mediaPlayer = MediaPlayer.create(context, R.raw.pipes)
        mediaPlayer?.isLooping = true
        mediaPlayer?.start()
    }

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