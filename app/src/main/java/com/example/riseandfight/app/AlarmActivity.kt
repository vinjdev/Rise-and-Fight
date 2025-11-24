package com.example.riseandfight.app

import android.app.KeyguardManager
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.riseandfight.core.core_ui.theme.RiseAndFightTheme
import  com.example.riseandfight.presentation.Fight.FightScreen

class AlarmActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Wake up the device and show over lock screen
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                        WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON
            )
        }

        // Dismiss keyguard (unlock screen)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val keyguardManager = getSystemService(KEYGUARD_SERVICE) as KeyguardManager
            keyguardManager.requestDismissKeyguard(this, null)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD)
        }

        // Keep screen on while alarm is showing
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        setContent {
            RiseAndFightTheme() {
                AlarmNavGraph(
                    onDismiss = { finish() }
                )
            }
        }
    }
}

@Composable
fun AlarmNavGraph(onDismiss: () -> Unit) {
    val navController = rememberNavController()

    // You can use a DisposableEffect to handle finishing the activity
    // when navigation goes back or specific conditions are met

    NavHost(
        navController = navController,
        startDestination = "fight"
    ) {
        composable("fight") {
            FightScreen(
                navController = navController,
                onAlarmDismiss = onDismiss // Pass the dismiss callback
            )
        }
        // Add other routes if needed
    }
}