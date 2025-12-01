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

/**viewmodel
 * Displays Single Alarm, to edit and insert to database
 * Routing depends on alarmScreen
 * @see AlarmsScreen.kt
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