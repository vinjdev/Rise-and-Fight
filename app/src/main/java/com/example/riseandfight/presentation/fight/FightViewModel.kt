package com.example.riseandfight.presentation.fight

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.usecases.InsertStatUseCase
import com.example.riseandfight.domain.usecases.sound.PlayOneTimeSuccess
import com.example.riseandfight.domain.usecases.sound.StopAlarmPlayerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FightUiState (
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class FightViewModel @Inject constructor(
    private val insertStatUseCase: InsertStatUseCase,
    private val stopAlarmPlayerUseCase: StopAlarmPlayerUseCase,
    private val playOneTimeSuccess: PlayOneTimeSuccess
) : ViewModel() {
    private val _uiState = MutableStateFlow(FightUiState())
    val uiState: StateFlow<FightUiState> = _uiState

    fun insertStat(stat: StatModel) {
        viewModelScope.launch {
            try {
                insertStatUseCase(stat)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value.copy(isLoading = false, error = e.message)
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