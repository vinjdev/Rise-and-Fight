package com.example.riseandfight.presentation.singleAlarm

import android.widget.TimePicker
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.riseandfight.core.core_navigation.Routes
import com.example.riseandfight.core.core_ui.composable.ErrorStateView
import com.example.riseandfight.core.core_ui.composable.LoadingStateView
import com.example.riseandfight.domain.models.AlarmModel

/**viewmodel
 * Displays Single Alarm, to edit and insert to database
 */
@Composable
fun SingleAlarmScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: SingleAlarmViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val cs = MaterialTheme.colorScheme

    when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> NewAlarm(
            navController = navController,
            onSave = { alarm ->
                viewModel.insertAlarm(alarm)
                navController.navigate(Routes.ALARMS)
            }
        )
    }
}


