package com.example.riseandfight.presentation.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.usecases.GetAllAlarmsUseCase
import com.example.riseandfight.domain.usecases.UpdateAlarmUseCase
import com.example.riseandfight.domain.usecases.DeleteAlarmUseCase
import com.example.riseandfight.domain.usecases.GetAllStatsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Represents the UI state for the statistics screen.
 *
 * @property isLoading Indicates whether the statistics are being loaded.
 * @property stats List of [StatModel] representing the retrieved statistics.
 * @property error Optional error message if loading fails.
 */
data class StatUiState (
    val isLoading: Boolean = true,
    val stats: List <StatModel> = emptyList(),
    val error: String? = null
)

/**
 * ViewModel for the Statistics screen.
 *
 * Responsible for fetching statistics using [GetAllStatsUseCase] and exposing the UI state
 * via a [StateFlow].
 *
 * @property getAllStatsUseCase Use case to retrieve all statistics.
 */
@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val getAllStatsUseCase: GetAllStatsUseCase
) : ViewModel() {
    /** Internal mutable state of the statistics screen. */
    private val _uiState = MutableStateFlow(StatUiState())

    /** Publicly exposed immutable state for the UI to observe. */
    val uiState: StateFlow<StatUiState> = _uiState

    /** Initializes the ViewModel and loads statistics on first view. */
    init {
        loadAlarms()
    }

    /**
     * Loads statistics from the use case and updates the UI state.
     *
     * Handles loading, success, and error states.
     */
    private fun loadAlarms() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val stats = getAllStatsUseCase.invoke()
                _uiState.value = StatUiState(isLoading = false, stats = stats)
            } catch (e: Exception) {
                _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }
}