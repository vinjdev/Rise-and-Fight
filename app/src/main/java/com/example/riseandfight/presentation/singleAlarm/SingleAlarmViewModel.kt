package com.example.riseandfight.presentation.singleAlarm

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.scheduler.AlarmScheduler
import com.example.riseandfight.domain.usecases.GetOneAlarmUseCase
import com.example.riseandfight.domain.usecases.InsertAlarmUseCase
import com.example.riseandfight.domain.usecases.UpdateAlarmUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SingleAlarmUiState (
    val isLoading: Boolean = false,
    val alarm: AlarmModel? = null,
    val error: String? = null
)

@HiltViewModel
class SingleAlarmViewModel @Inject constructor(
    private val insertAlarmUseCase: InsertAlarmUseCase,
    private val updateAlarmUseCase: UpdateAlarmUseCase,
    private val getOneAlarmUseCase: GetOneAlarmUseCase,
    private val scheduler: AlarmScheduler
) : ViewModel() {
    private val _uiState = MutableStateFlow(SingleAlarmUiState())
    val uiState: StateFlow<SingleAlarmUiState> = _uiState

    fun saveAlarm(alarm: AlarmModel) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val time: Long = alarm.toMillisInMillis()
                var alarmId = alarm.id

                // New alarm or update alarm
                if (alarmId == 0L) {
                    Log.d("androidDebug", "alarm insert")
                    alarmId = insertAlarmUseCase.invoke(alarm)
                } else {
                    updateAlarmUseCase.invoke(alarm)
                }
                // Alarm scheduling
                if (alarm.enabled) {
                    scheduler.schedule(alarmId, time, "Time to Fight!")
                } else {
                    scheduler.cancel(alarmId)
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
    fun loadAlarm(id: Long) {
        if (id == -1L) return // when in new alarm mode
        viewModelScope.launch {
            try {
                val alarm = getOneAlarmUseCase.invoke(id)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    alarm = alarm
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