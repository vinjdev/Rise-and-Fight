package com.example.riseandfight.presentation.statistics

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
 * Displays statistics page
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