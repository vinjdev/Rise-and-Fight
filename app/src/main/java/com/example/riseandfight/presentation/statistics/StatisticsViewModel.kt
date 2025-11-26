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

// Holds the state for the alarm screen
data class StatUiState (
    val isLoading: Boolean = true,
    val stats: List <StatModel> = emptyList(),
    val error: String? = null
)

// Annotating view model hilt, so dependency injection will insert
@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val getAllStatsUseCase: GetAllStatsUseCase
) : ViewModel() {
    // State handling
    private val _uiState = MutableStateFlow(StatUiState())
    val uiState: StateFlow<StatUiState> = _uiState

    // constructor on first time page view
    init {
        loadAlarms()
    }

    // Retriving stats from use cases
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