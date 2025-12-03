package com.example.riseandfight.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.riseandfight.presentation.fight.FightScreen
import android.util.Log
import dagger.hilt.android.AndroidEntryPoint

/**
 * Activity displayed when an alarm is triggered.
 *
 * This activity:
 * - Forces the screen to turn on even if the device is locked.
 * - Allows the UI to show above the lock screen.
 * - Hosts the `FightScreen` composable, which provides the alarm-dismiss UI.
 *
 * Annotated with `@AndroidEntryPoint` to support Hilt dependency injection.
 */
@AndroidEntryPoint
class AlarmActivity : ComponentActivity() {

    /**
     * Called when the activity is starting.
     *
     * Sets window flags to wake the screen and display the activity over the
     * lock screen, then composes the `FightScreen`. When the alarm is dismissed,
     * the activity finishes.
     *
     * @param savedInstanceState Previously saved instance state, or `null` if
     * this is a new instance.
     */
    override fun onCreate(savedInstanceState: Bundle?) {

        Log.d("androidDebug", "Alarm Activity created")
        super.onCreate(savedInstanceState)

        // Wake screen on lock for older Android versions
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