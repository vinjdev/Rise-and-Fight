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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.riseandfight.app.AlarmReceiver
import com.example.riseandfight.core.core_navigation.Routes


/**
 * Displays Workout page
 */
@Composable
fun AlarmsScreen(modifier: Modifier = Modifier,
             navController: NavController,
             //viewModel: WorkoutTemplatesViewModel = hiltViewModel()
) {
    val cs = MaterialTheme.colorScheme
    val context = LocalContext.current
    //val state by viewModel.uiState.collectAsState()

    /*when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> {

        }
    }*/
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .widthIn(max = 500.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            modifier = Modifier
                .padding(top = 40.dp)
                .padding(bottom = 20.dp),
            text = "Set the alarm",
            fontSize = 40.sp
        )
        OutlinedButton(
            onClick = { navController.navigate(Routes.SINGLEALARM) },
            shape = CircleShape,
            contentPadding = PaddingValues(all = 0.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = cs.tertiary,
                contentColor = cs.onTertiary
            ),
            modifier = Modifier
                .padding(
                    bottom = 20.dp,
                    start = 20.dp
                )
                .size(50.dp)
        ) {
            Icon(
                Icons.Default.Add,
                contentDescription = "Add new alarm",
                tint = cs.onTertiary
            )
        }
        OutlinedButton(
            onClick = {
                scheduleTestAlarm(context, 5) // Use context directly
                Toast.makeText(context, "Alarm set for 5 seconds", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Test Alarm (5s)")
        }

        Column(
            modifier = Modifier
                .widthIn(max = 500.dp)
                .padding(horizontal = 50.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center
        ) {
            repeat(5) {
                Box(
                    modifier = Modifier
                        .padding(vertical = 10.dp)
                        .clickable(onClick = { navController.navigate(Routes.SINGLEALARM) })
                ) {
                    Row (
                        modifier = Modifier
                            .background(
                                MaterialTheme.colorScheme.surfaceDim,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(8.dp)
                    ){
                        Column {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "7:00",
                                    fontSize = 40.sp,
                                    color = MaterialTheme.colorScheme.onBackground,
                                )
                                var isChecked by remember { mutableStateOf(false) }

                                Switch(
                                    checked = isChecked,
                                    onCheckedChange = { isChecked = it}
                                )
                            }
                            Text(
                                text = "Mon, tues, wed, thur, fri, Sat, Sun",
                                fontSize = 15.sp,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                }
            }
        }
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