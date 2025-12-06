package com.example.riseandfight.app

import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import android.util.Log
import androidx.core.app.ServiceCompat.stopForeground
import androidx.navigation.compose.rememberNavController
import com.example.riseandfight.core.core_ui.theme.RiseAndFightTheme
import com.example.riseandfight.domain.usecases.sound.PlayOneTimeDismiss
import com.example.riseandfight.presentation.fight.HandleFightScreen
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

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
    @Inject
    lateinit var playDismiss: PlayOneTimeDismiss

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

        val alarmId = intent.getLongExtra("alarm_id", -1L)
        Log.d("androidDebug", "alarm activity found id: $alarmId")

        if (alarmId == -1L) {
            Log.e("androidDebug", "AlarmReceiver triggered but alarm_id was missing!")
            return
        }

        // Wake screen on lock
        setShowWhenLocked(true)
        setTurnScreenOn(true)



        setContent {
            RiseAndFightTheme {
                val navController = rememberNavController()
                HandleFightScreen(
                    navController = navController,
                    alarmId = alarmId,
                    onAlarmDismiss = {
                        playDismiss()
                        // Stop service
                        stopService(Intent(this, AlarmService::class.java))

                        // Cancel notification so it no longer appears or opens anything
                        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
                        nm.cancel(1)
                        finish()
                    },
                    onSnooze = {
                        stopService(Intent(this, AlarmService::class.java))

                        // Cancel notification so it no longer appears or opens anything
                        val nm = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
                        nm.cancel(1)
                        finish()
                    }
                )
            }
        }
    }
}