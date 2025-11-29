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

// Holds the state for the alarm screen
data class AlarmUiState (
    val isLoading: Boolean = true,
    val alarms: List<AlarmModel> = emptyList(),
    val error: String? = null
)

// Annotating view model hilt, so dependency injection will insert
@HiltViewModel
class AlarmViewModel @Inject constructor(
    private val getAllAlarmsUseCase: GetAllAlarmsUseCase,
    private val updateAlarmUseCase: UpdateAlarmUseCase,
    private val deleteAlarmUseCase: DeleteAlarmUseCase,
    private val cancelAlarmUseCase: CancelAlarmUseCase,
    private val setAlarmUseCase: SetAlarmUseCase
) : ViewModel() {
    // State handling
    private val _uiState = MutableStateFlow(AlarmUiState())
    val uiState: StateFlow<AlarmUiState> = _uiState

    // constructor on first time page view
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

    // updates the enable bool in a alarm
    fun toggleAlarm(alarm: AlarmModel) {
        viewModelScope.launch {
            try {
                updateAlarmUseCase.invoke(alarm)

                // update or cancels the alarm scheduler
                // Does NOT cancel the alarm. This is handeled in FightScreen.kt
                if (alarm.enabled) {
                    setAlarmUseCase.invoke(alarm.id, alarm.toMillisInMillis(), "Time to fight!")
                } else {
                    cancelAlarmUseCase.invoke(alarm.id)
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
    fun deleteAlarm(alarm: AlarmModel) {
        viewModelScope.launch {
            try {
                deleteAlarmUseCase.invoke(alarm)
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