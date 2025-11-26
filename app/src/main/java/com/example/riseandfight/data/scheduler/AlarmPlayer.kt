package com.example.riseandfight.data.scheduler

import android.content.Context
import android.media.MediaPlayer
import android.util.Log
import com.example.riseandfight.R
import javax.inject.Inject

/*
*   Alarm player
* */
class AlarmPlayer @Inject constructor(
    private val context: Context
) {
    private var mediaPlayer: MediaPlayer? = null

    fun play() {
        stop()
        mediaPlayer = MediaPlayer.create(context, R.raw.pipes)
        mediaPlayer?.isLooping = true
        mediaPlayer?.start()
    }

    fun stop() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }
}