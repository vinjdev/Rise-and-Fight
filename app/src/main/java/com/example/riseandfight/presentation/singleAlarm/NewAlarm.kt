package com.example.riseandfight.presentation.singleAlarm

import android.widget.TimePicker
import androidx.appcompat.view.ContextThemeWrapper
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.R
import androidx.navigation.NavController
import com.example.riseandfight.core.core_navigation.Routes
import com.example.riseandfight.domain.models.AlarmModel
import java.util.Calendar

/**
 * Names of the days of the week used for alarm repetition display.
 */
val dayNames = listOf(
    "Monday","Tuesday","Wednesday",
    "Thursday","Friday","Saturday","Sunday"
)

/**
 * Composable screen for creating or editing a single alarm.
 *
 * @param navController Navigation controller to navigate between screens.
 * @param alarm Existing [AlarmModel] to edit, or null to create a new alarm.
 * @param onSave Lambda called when the alarm is saved, returns the updated or new [AlarmModel].
 */
@Composable
fun NewAlarm(
    navController: NavController,
    alarm: AlarmModel?,
    onSave: (AlarmModel) -> Unit
) {
    val currentTime = Calendar.getInstance()

    // checks to see if alarm id is changed, then is re remembered
    key(alarm?.id ?: -1L) { // -1 = a new alarm
        var hour by remember { mutableIntStateOf(alarm?.hour ?: currentTime.get(Calendar.HOUR_OF_DAY)) }
        var minute by remember { mutableIntStateOf(alarm?.minute ?: currentTime.get(Calendar.MINUTE)) }
        var enabled by remember { mutableStateOf(alarm?.enabled ?: true) }
        var label by remember { mutableStateOf(alarm?.label ?: "") }


        val days = remember(alarm?.id) {
            mutableStateListOf(*(
                    alarm?.days
                        ?.map { it == '1' }
                        ?: List(7) { false }
                    ).toTypedArray())
        }

        Column( // Workout Header
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .widthIn(max = 700.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 15.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = { navController.navigate(Routes.ALARMS) }
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Exit"
                    )
                }
                Text(
                    text = "Set Alarm",
                    fontSize = 32.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                IconButton(
                    onClick = {
                        val newAlarm = alarm?.copy( // Old alarm
                            hour = hour,
                            minute = minute,
                            label = label,
                            enabled = enabled,
                            days = days.joinToString("") { if (it) "1" else "0" }
                        )?: AlarmModel( // new alarm
                            hour = hour,
                            minute = minute,
                            label = label,
                            enabled = enabled,
                            days = days.joinToString("") { if (it) "1" else "0" }
                        )

                        onSave(newAlarm) // See SingleAlarmScreen
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Save alarm"
                    )
                }
            }
            TimePickerInput(
                hour,
                minute,
                onTimeChanged = { h, m ->
                    hour = h
                    minute = m
                }
            )

            var expanded by remember { mutableStateOf(false) }

            Column(
                modifier = Modifier
                    .padding(10.dp)
            ) {
                Button(
                    onClick = { expanded = !expanded },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Text(
                        text = if (days.any { it }) {
                            "Repetition: " + days
                                .mapIndexedNotNull { index, selected ->
                                    if (selected) dayNames[index] else null
                                }
                                .joinToString(", ")
                        } else {
                            "Ring just once"
                        }
                    )
                }
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false },
                ) {
                    days.forEachIndexed { index, checked ->
                        DropdownMenuItem(
                            text = {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(dayNames[index])
                                    Checkbox(
                                        checked = checked,
                                        onCheckedChange = { isChecked ->
                                            days[index] = isChecked
                                        }
                                    )
                                }
                            },
                            onClick = {}
                        )
                    }
                }
            }
        }
    }
}

/**
 * Simple composable wrapper for [TimePicker] to select hour and minute.
 *
 * @param hour Initial hour value.
 * @param minute Initial minute value.
 * @param onTimeChanged Callback invoked when time changes, provides new hour and minute.
 */
@Composable
fun TimePickerInput(
    hour: Int,
    minute: Int,
    onTimeChanged: (Int, Int) -> Unit
) {
    AndroidView(
        factory = { context ->
            TimePicker(context).apply {
                setIs24HourView(true)
                setHour(hour)
                setMinute(minute)
                setOnTimeChangedListener { _, h, m ->
                    onTimeChanged(h, m)
                }
            }
        },
        // update the view based if the alarm is not null
        update = { view ->
            if (view.hour != hour) view.hour = hour
            if (view.minute != minute) view.minute = minute
        }
    )
}