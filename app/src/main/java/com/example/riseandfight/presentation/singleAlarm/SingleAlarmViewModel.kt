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
            Log.d("androidDebug", "alarm id ${alarm.id}")
            Log.d("androidDebug", "alarm id ${alarm.hour}")
            Log.d("androidDebug", "alarm id ${alarm.minute}")
            Log.d("androidDebug", "alarm id ${alarm.enabled}")
            try {
                val time: Long = alarm.toMillisInMillis()

                if (alarm.enabled) {
                    scheduler.schedule(time,"this is a test") // TODO: SWITCH WIT LABEL
                } else {
                    scheduler.cancel()
                }

                if (alarm.id == 0) { // a new alarm is created
                    insertAlarmUseCase.invoke(alarm)
                } else {
                    updateAlarmUseCase.invoke(alarm)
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
    fun loadAlarm(id: Int) {
        if (id == -1) return // when in new alarm mode
        viewModelScope.launch {
            try {
                val alarm = getOneAlarmUseCase(id)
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