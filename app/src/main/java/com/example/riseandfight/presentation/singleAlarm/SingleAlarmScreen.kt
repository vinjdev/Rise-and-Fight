package com.example.riseandfight.presentation.singleAlarm

import android.widget.TimePicker
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.riseandfight.core.core_ui.composable.ErrorStateView
import com.example.riseandfight.core.core_ui.composable.LoadingStateView
import com.example.riseandfight.core.core_navigation.Routes


/**
 * Composable screen for creating or editing a single alarm.
 *
 * This screen interacts with [SingleAlarmViewModel] to either load an existing alarm
 * for editing or to create a new alarm if [alarmId] is -1.
 *
 * @param modifier Optional [Modifier] for styling.
 * @param navController [NavController] used for navigation back to the alarms list.
 * @param alarmId The ID of the alarm to edit. Use -1 for creating a new alarm.
 * @param viewModel Hilt-injected [SingleAlarmViewModel] managing the UI state.
 */
@Composable
fun SingleAlarmScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    alarmId: Long,
    viewModel: SingleAlarmViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    // Checks if single alarm is new or is to be edited
    LaunchedEffect(alarmId) {
        if (alarmId != -1L)
            viewModel.loadAlarm(alarmId)
    }

    when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> NewAlarm(
            navController = navController,
            alarm = state.alarm, // null or new
            onSave = { alarm ->
                viewModel.saveAlarm(alarm)
                navController.popBackStack()
            }
        )
    }
}