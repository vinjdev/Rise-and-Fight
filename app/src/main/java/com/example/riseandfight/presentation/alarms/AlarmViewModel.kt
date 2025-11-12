package com.example.riseandfight.presentation.alarms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.usecases.GetAllAlarmsUseCase
import com.example.riseandfight.domain.usecases.UpdateAlarmUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// Holds the state for the alarm screen
data class AlarmUiState (
    val isLoading: Boolean = true,
    val alarms: List <AlarmModel> = emptyList(),
    val error: String? = null
)

// Annotating view model hilt, so dependency injection will insert
@HiltViewModel
class AlarmViewModel @Inject constructor(
    private val getAllAlarmsUseCase: GetAllAlarmsUseCase,
    private val updateAlarmUseCase: UpdateAlarmUseCase
) : ViewModel() {
    // State handling
    private val _uiState = MutableStateFlow(AlarmUiState())
    val uiState: StateFlow<AlarmUiState> = _uiState

    // constructor on first time page view
    init {
        loadAlarms()
    }

    // Retriving alarms from use cases
    private fun loadAlarms() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val alarms = getAllAlarmsUseCase.invoke()
                _uiState.value = AlarmUiState(isLoading = false, alarms = alarms)
            } catch (e: Exception) {
                _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }
    // TODO: add an updatealarmusecase()
    fun toggleAlarm(alarm: AlarmModel) {
        viewModelScope.launch {
            _uiState.value.copy(isLoading = true)
            try {
                updateAlarmUseCase.invoke(alarm)
                _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }
}