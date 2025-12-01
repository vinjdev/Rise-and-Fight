package com.example.riseandfight.app

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build

import android.app.KeyguardManager
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.riseandfight.core.core_ui.theme.RiseAndFightTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * The main entry point for the Rise & Fight application.
 *
 * This activity initializes UI composition, configures application-level
 * permissions (notifications and exact alarms), and registers the
 * notification channel used for alarm delivery. It is also the host
 * for the app's navigation graph.
 *
 * @constructor Creates the base activity for the application.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    /**
     * Called when the activity is starting.
     *
     * Sets up system UI edge-to-edge behavior, requests necessary
     * runtime permissions, creates the alarm notification channel,
     * and initializes the app's composable UI wrapped in the theme.
     *
     * @param savedInstanceState Previously saved instance state, or `null` if none exists.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("CREATION", "This was created from the MainActivity")

        enableEdgeToEdge()
        requestNotificationPermission()
        requestExactAlarmPermission()
        createAlarmNotificationChannel()
        setContent {
            RiseAndFightTheme {
                val navController = rememberNavController()
                MainScreen(
                    navController = navController,
                    startScreenDestination = intent.getStringExtra("destination")
                )
            }
        }
    }
    /**
     * Requests the permission to post notifications on Android 13 (API 33) and above.
     *
     * If the permission has not been granted, a system dialog is shown to the user.
     *
     * @see android.Manifest.permission.POST_NOTIFICATIONS
     */
    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                != android.content.pm.PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissions(
                    arrayOf(android.Manifest.permission.POST_NOTIFICATIONS),
                    10)
            }
        }
    }
    /**
     * Requests permission to schedule exact alarms on Android 12 (API 31) and above.
     *
     * If permission has not been granted, the user is redirected to the system
     * settings page where they can manually enable exact alarm scheduling.
     *
     * @see AlarmManager.canScheduleExactAlarms
     * @see Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM
     */
    private fun requestExactAlarmPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val alarmManager = getSystemService(AlarmManager::class.java)
            if (!alarmManager.canScheduleExactAlarms()) {
                // This opens system settings where user enables exact alarms
                val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
                startActivity(intent)
            }
        }
    }
    /**
     * Creates the notification channel used for alarm notifications on
     * Android 8.0 (API 26) and above.
     *
     * This channel is configured with **high importance** to ensure that alarm
     * notifications always appear prominently.
     *
     * @see NotificationChannel
     * @see NotificationManager
     */
    private fun createAlarmNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                "alarm_channel_id",
                "Alarm Notifications",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for scheduled alarms"
            }

            val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }


}
