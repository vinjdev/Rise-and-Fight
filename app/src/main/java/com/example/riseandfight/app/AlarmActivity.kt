package com.example.riseandfight.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.riseandfight.presentation.fight.FightScreen
import android.util.Log
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AlarmActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        Log.d("androidDebug", "Alarm Activity created")
        super.onCreate(savedInstanceState)

        // Wake screen on lock
        window.addFlags(
            android.view.WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                    android.view.WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
        )

        setShowWhenLocked(true)
        setTurnScreenOn(true)

        setContent {
            FightScreen(
                onAlarmDismiss = { finish() }
            )
        }

    }

}