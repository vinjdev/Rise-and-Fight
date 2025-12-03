package com.example.riseandfight.presentation.fight

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.usecases.GetOneAlarmUseCase
import com.example.riseandfight.domain.usecases.InsertStatUseCase
import com.example.riseandfight.domain.usecases.SetAlarmUseCase
import com.example.riseandfight.domain.usecases.sound.PlayOneTimeSuccess
import com.example.riseandfight.domain.usecases.sound.StopAlarmPlayerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

// 5 Minutes constant snooze time
const val SNOOZE_TIME = 300000

/**
 * UI state for the statistics screen.
 *
 * @property isLoading True if a stat insertion operation is in progress.
 * @property error Error message if an exception occurs during insertion, null otherwise.
 */
data class FightUiState (
    val isLoading: Boolean = false,
    val error: String? = null
)

/**
 * ViewModel for handling statistics related to fights.
 *
 * Responsible for inserting statistics using the domain use case and exposing UI state.
 *
 * @property insertStatUseCase Use case to insert a [StatModel] into the repository.
 */
@HiltViewModel
class FightViewModel @Inject constructor(
    private val insertStatUseCase: InsertStatUseCase,
    private val stopAlarmPlayerUseCase: StopAlarmPlayerUseCase,
    private val playOneTimeSuccess: PlayOneTimeSuccess,
    private val setAlarmUseCase: SetAlarmUseCase,
) : ViewModel() {
    
    /** Backing state for UI */
    private val _uiState = MutableStateFlow(FightUiState())
    /** Public state exposed to UI */
    val uiState: StateFlow<FightUiState> = _uiState

    /**
     * Inserts a new [StatModel] into the repository.
     *
     * Updates [_uiState] to reflect loading state and any errors.
     *
     * @param stat The statistic to insert.
     */
    fun insertStat(stat: StatModel) {
        viewModelScope.launch {
            try {
                insertStatUseCase(stat)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }

    fun handleSnooze(id: Long) {
        viewModelScope.launch {
            try {
                val now = Calendar.getInstance()
                val timeNow = now.timeInMillis + SNOOZE_TIME
                setAlarmUseCase.invoke(id.toLong(), timeNow,"Rise And Fight!")
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
            }
        }
    }
    fun playSuccess() {
        viewModelScope.launch {
            playOneTimeSuccess()
        }
    }
    fun stopAlarm() {
        viewModelScope.launch {
            stopAlarmPlayerUseCase()
        }
    }

}