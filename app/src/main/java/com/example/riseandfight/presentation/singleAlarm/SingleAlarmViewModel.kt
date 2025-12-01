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

/**
 * UI state for [SingleAlarmViewModel], representing the current status of
 * a single alarm being edited or created.
 *
 * @property isLoading Indicates if a database operation or scheduler update is in progress.
 * @property alarm The current [AlarmModel] being edited or loaded. Null if creating a new alarm.
 * @property error Any error message encountered during operations.
 */
data class SingleAlarmUiState (
    val isLoading: Boolean = false,
    val alarm: AlarmModel? = null,
    val error: String? = null
)

/**
 * ViewModel for handling a single alarm creation or editing.
 *
 * Responsible for:
 * - Loading an existing alarm
 * - Saving a new or updated alarm
 * - Scheduling or cancelling the alarm using [AlarmScheduler]
 *
 * Dependencies are injected using Hilt.
 */
@HiltViewModel
class SingleAlarmViewModel @Inject constructor(
    private val insertAlarmUseCase: InsertAlarmUseCase,
    private val updateAlarmUseCase: UpdateAlarmUseCase,
    private val getOneAlarmUseCase: GetOneAlarmUseCase,
    private val scheduler: AlarmScheduler
) : ViewModel() {
    /** Backing state for UI, exposed as read-only [StateFlow]. */
    private val _uiState = MutableStateFlow(SingleAlarmUiState())
    val uiState: StateFlow<SingleAlarmUiState> = _uiState

    /**
     * Saves the given [alarm] to the database.
     *
     * If the alarm is new (`id == 0`), it is inserted; otherwise, it is updated.
     * After saving, schedules or cancels the alarm using [AlarmScheduler] depending
     * on whether [AlarmModel.enabled] is true.
     *
     * @param alarm The [AlarmModel] to save or update.
     */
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

    /**
     * Loads an existing alarm from the database by ID.
     *
     * If [id] is -1, this function does nothing as it indicates a new alarm.
     *
     * @param id The ID of the alarm to load.
     */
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