package com.example.riseandfight.presentation.singleAlarm

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.riseandfight.core.core_navigation.Routes
import com.example.riseandfight.core.core_ui.composable.ErrorStateView
import com.example.riseandfight.core.core_ui.composable.LoadingStateView

/**viewmodel
 * Displays Single Alarm, to edit and insert to database
 */
@Composable
fun SingleAlarmScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    alarmId: Int,
    viewModel: SingleAlarmViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val cs = MaterialTheme.colorScheme

    // Checks if single alarm is new or is to be edited
    LaunchedEffect(alarmId) {
        if (alarmId != -1)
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
                navController.navigate(Routes.ALARMS)
            }
        )
    }
}