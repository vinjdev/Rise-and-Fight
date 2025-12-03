package com.example.riseandfight.presentation.alarms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.riseandfight.domain.models.AlarmModel
import kotlin.collections.any
import kotlin.collections.filter
import kotlin.collections.joinToString
import kotlin.text.first

/**
 * Composable representing a single alarm item in the alarms list.
 *
 * Displays the alarm time, days of the week, and provides controls
 * to toggle the alarm on/off, access additional options, and delete the alarm.
 *
 * @param alarm The [AlarmModel] to display.
 * @param onClick Lambda invoked when the alarm item is clicked.
 * @param onToggle Lambda invoked when the alarm's enabled state is changed.
 * @param onDelete Lambda invoked when the user confirms deleting the alarm.
 */
@Composable
fun AlarmItem(
    alarm: AlarmModel,
    onClick: () -> Unit,
    onToggle: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    val cs = MaterialTheme.colorScheme
    var isChecked by remember { mutableStateOf(alarm.enabled) }
    val time = "%02d:%02d".format(alarm.hour,alarm.minute)
    val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    val selectedDays = alarm.days
        .mapIndexedNotNull { index, value ->
            if (value == '1') dayNames[index] else null
        }
    var del by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .padding(vertical = 10.dp)
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .background(
                    color = cs.surface,
                    shape = RoundedCornerShape(20.dp),
                )
                .padding(10.dp)
        ) {
            Column {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = time,
                        fontSize = 40.sp,
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Switch(
                            checked = isChecked,
                            onCheckedChange = {
                                isChecked = it
                                onToggle(it)
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = cs.primary,
                                checkedTrackColor = cs.primary.copy(0.2f),
                                uncheckedThumbColor = cs.onSurfaceVariant,
                                uncheckedTrackColor = cs.surfaceVariant
                            )
                        )

                        IconButton(onClick = { del = !del }) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = "Extra"
                            )
                        }
                    }
                }
                Text(
                    text = if (selectedDays.isNotEmpty()) {
                        selectedDays.joinToString(", ")
                    } else {
                        "Ring just once"
                    }
                )
                DropdownMenu(
                    expanded = del,
                    onDismissRequest = {
                        del = false
                    },
                ) {
                    // Search TextField inside the dropdown
                    DropdownMenuItem(
                        text = { Text(text = "Delete Alarm") },
                        onClick = {
                            showDeleteDialog = true
                            del = false
                        }
                    )
                }

                if (showDeleteDialog) {
                    AlertDialog(
                        onDismissRequest = { showDeleteDialog = false },
                        title = { Text("Delete clock?") },
                        text = { Text("Are you sure you want to delete clock?") },
                        confirmButton = {
                            TextButton(
                                onClick = {
                                    showDeleteDialog = false
                                    onDelete()
                                },
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onBackground
                                )
                            ) {
                                Text("Delete")
                            }
                        },
                        dismissButton = {
                            TextButton(
                                onClick = {
                                    showDeleteDialog = false
                                },
                                colors = ButtonDefaults.textButtonColors(
                                    contentColor = MaterialTheme.colorScheme.onBackground
                                )
                            ) {
                                Text("Cancel")
                            }
                        }
                    )
                }
            }
        }
    }
}