package com.example.riseandfight.presentation.alarms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import com.example.riseandfight.domain.usecases.CancelAlarmUseCase
import com.example.riseandfight.domain.usecases.GetAllAlarmsUseCase
import com.example.riseandfight.domain.usecases.UpdateAlarmUseCase
import com.example.riseandfight.domain.usecases.DeleteAlarmUseCase
import com.example.riseandfight.domain.usecases.SetAlarmUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Represents the UI state for the alarms screen.
 *
 * @property isLoading True when data is being loaded.
 * @property alarms List of current alarms.
 * @property error Optional error message if an operation fails.
 */
data class AlarmUiState (
    val isLoading: Boolean = true,
    val alarms: List<AlarmModel> = emptyList(),
    val error: String? = null
)

/**
 * ViewModel for the Alarms screen.
 *
 * Handles loading alarms, toggling their enabled state, and deleting alarms.
 * Uses Hilt for dependency injection of use cases.
 *
 * @property getAllAlarmsUseCase Use case to fetch all alarms as a Flow.
 * @property updateAlarmUseCase Use case to update an alarm.
 * @property deleteAlarmUseCase Use case to delete an alarm.
 */
@HiltViewModel
class AlarmViewModel @Inject constructor(
    private val getAllAlarmsUseCase: GetAllAlarmsUseCase,
    private val updateAlarmUseCase: UpdateAlarmUseCase,
    private val deleteAlarmUseCase: DeleteAlarmUseCase,
    private val cancelAlarmUseCase: CancelAlarmUseCase,
    private val setAlarmUseCase: SetAlarmUseCase
) : ViewModel() {
    /** Backing state flow for the UI state. */
    private val _uiState = MutableStateFlow(AlarmUiState())

    /** Public read-only state flow for the UI state. */
    val uiState: StateFlow<AlarmUiState> = _uiState

    /**
     * Initializes the ViewModel by loading all alarms from the repository.
     */
    init {
        viewModelScope.launch {
            getAllAlarmsUseCase.invoke().collect { alarms ->
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    alarms = alarms
                )
            }
        }
    }

    /**
     * Toggles the enabled state of an alarm.
     *
     * Updates the database and the UI state.
     *
     * @param alarm The alarm to toggle.
     */
    fun toggleAlarm(alarm: AlarmModel) {
        viewModelScope.launch {
            try {
                updateAlarmUseCase(alarm)

                // update or cancels the alarm scheduler
                // Does NOT cancel the alarm. This is handeled in FightScreen.kt
                if (alarm.enabled) {
                    setAlarmUseCase(alarm.id, alarm.toMillisInMillis(), "Time to fight!")
                } else {
                    cancelAlarmUseCase(alarm.id)
                }
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    /**
     * Deletes an alarm from the repository and updates the UI state.
     *
     * @param alarm The alarm to delete.
     */
    fun deleteAlarm(alarm: AlarmModel) {
        viewModelScope.launch {
            try {
                deleteAlarmUseCase(alarm)
                val updatedList = _uiState.value.alarms.filter { it.id != alarm.id }
                _uiState.value = _uiState.value.copy(
                    alarms = updatedList,
                    isLoading = false
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
}