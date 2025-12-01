package com.example.riseandfight.presentation.alarms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.riseandfight.domain.models.AlarmModel

/**
 * Composable displaying a list of alarms with an optional add button at the top.
 *
 * Each alarm is rendered using [AlarmItem] and can be toggled, clicked for editing,
 * or deleted. The list is scrollable and constrained in width for larger screens.
 *
 * @param alarms List of [AlarmModel] items to display.
 * @param onAdd Lambda invoked when the add button is clicked to add a new alarm.
 * @param onToggle Lambda invoked when an alarm's enabled state changes; receives the updated [AlarmModel].
 * @param onAlarmClick Lambda invoked when an alarm item is clicked; receives the clicked [AlarmModel].
 * @param onDelete Lambda invoked when an alarm is deleted; receives the deleted [AlarmModel].
 */
@Composable
fun AlarmsList (
    alarms: List<AlarmModel>,
    onAdd: () -> Unit,
    onToggle: (AlarmModel) -> Unit,
    onAlarmClick: (AlarmModel) -> Unit,
    onDelete: (AlarmModel) -> Unit
) {
    val cs = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .widthIn(max = 500.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Set the alarm",
            modifier = Modifier
                .padding(top = 40.dp)
                .padding(bottom = 20.dp),
            fontSize = 40.sp
        )
        OutlinedButton(
            onClick = onAdd,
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
        Column(
            modifier = Modifier
                .widthIn(max = 500.dp)
                .padding(horizontal = 40.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center
        ) {
            alarms.forEach { alarm ->
                AlarmItem(
                    alarm = alarm,
                    onClick = { onAlarmClick(alarm) },
                    // New state is an boolean from the alarm item composable
                    onToggle = { newState ->
                        onToggle(AlarmModel(
                            id = alarm.id,
                            label = alarm.label,
                            days = alarm.days,
                            hour = alarm.hour,
                            minute = alarm.minute,
                            enabled = newState
                        ))
                    },
                    onDelete = {
                        onDelete(AlarmModel(
                            id = alarm.id,
                            label = alarm.label,
                            days = alarm.days,
                            hour = alarm.hour,
                            minute = alarm.minute,
                            enabled = alarm.enabled
                        ))
                    }
                )
            }
        }
    }
}