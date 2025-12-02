package com.example.riseandfight.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.riseandfight.presentation.fight.FightScreen
import android.util.Log
import androidx.navigation.compose.rememberNavController
import com.example.riseandfight.core.core_ui.theme.RiseAndFightTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AlarmActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        Log.d("androidDebug", "Alarm Activity created")
        super.onCreate(savedInstanceState)

        // Wake screen on lock
        setShowWhenLocked(true)
        setTurnScreenOn(true)

        setContent {
            RiseAndFightTheme {
                val navController = rememberNavController()
                FightScreen(
                    navController = navController,
                    onAlarmDismiss = { finish() }
                )
            }
        }
    }
}