package com.example.riseandfight.presentation.statistics

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.riseandfight.core.core_ui.composable.ErrorStateView
import com.example.riseandfight.core.core_ui.composable.LoadingStateView

/**
 * Composable function that displays the statistics page.
 *
 * Observes the [StatisticsViewModel] state and renders:
 * - A loading state while fetching data
 * - An error view if an error occurs
 * - The statistics list if data is successfully loaded
 *
 * @param modifier [Modifier] for styling the composable.
 * @param navController [NavController] used for navigation between screens.
 * @param viewModel [StatisticsViewModel] instance provided by Hilt.
 */
@Composable
fun StatisticsScreen(
    modifier: Modifier = Modifier,
    navController: NavController,
    viewModel: StatisticsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    when {
        state.isLoading -> LoadingStateView()
        state.error != null -> ErrorStateView(state.error)
        else -> StatsList(
            stats = state.stats
        )
    }
}