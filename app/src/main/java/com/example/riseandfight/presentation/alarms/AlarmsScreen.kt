package com.example.riseandfight.presentation.alarms

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.riseandfight.app.AlarmReceiver
import com.example.riseandfight.core.core_navigation.Routes
import com.example.riseandfight.core.core_ui.composable.ErrorStateView
import com.example.riseandfight.core.core_ui.composable.LoadingStateView

/**
 * Displays Workout page
 */
@Composable
fun AlarmsScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: AlarmViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsState()

    when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> AlarmsList(
            alarms = state.alarms,
            onAdd = { navController.navigate("${Routes.SINGLEALARM}/-1") }, // for new alarms
            onToggle = viewModel::toggleAlarm,
            onAlarmClick = { alarm ->
                navController.navigate("${Routes.SINGLEALARM}/${alarm.id}") }, // for old alarms
            onDelete = viewModel::deleteAlarm
        )
    }
}

// Add this function to your scheduling code
fun scheduleTestAlarm(context: Context, delaySeconds: Int) {
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

    // Check permission for API 31+
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        if (!alarmManager.canScheduleExactAlarms()) {
            val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM)
            context.startActivity(intent)
            return
        }
    }

    val triggerTime = System.currentTimeMillis() + (delaySeconds * 1000L)

    val intent = Intent(context, AlarmReceiver::class.java)
    val pendingIntent = PendingIntent.getBroadcast(
        context,
        0,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val alarmClockInfo = AlarmManager.AlarmClockInfo(triggerTime, pendingIntent)
    alarmManager.setAlarmClock(alarmClockInfo, pendingIntent)

    // Optional: Log for debugging
    Log.d("AlarmTest", "Alarm scheduled for 30 seconds from now")
}