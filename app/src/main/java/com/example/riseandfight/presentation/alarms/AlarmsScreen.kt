package com.example.riseandfight.presentation.alarms

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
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
    val state by viewModel.uiState.collectAsState()

    when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> AlarmsList(
            alarms = state.alarms,
            onAdd = { navController.navigate("${Routes.SINGLEALARM}/-1") }, // for new alarms
            onToggle = viewModel::toggleAlarm,
            onAlarmClick = { alarm ->
                navController.navigate("${Routes.SINGLEALARM}/${alarm.id}") } // for old alarms
            onDelete = viewModel::deleteAlarm,
        )
    }
}