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
class AlarmPlayerImpl @Inject constructor(
    private val context: Context
) : AlarmPlayer {
    private var mediaPlayer: MediaPlayer? = null

    override fun play() {
        stop()
        mediaPlayer = MediaPlayer.create(context, R.raw.pipes)
        mediaPlayer?.isLooping = true
        mediaPlayer?.start()
    }

    override fun stop() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}