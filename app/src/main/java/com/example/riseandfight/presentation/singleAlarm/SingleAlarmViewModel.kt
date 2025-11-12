package com.example.riseandfight.presentation.singleAlarm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.usecases.InsertAlarmUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SingleAlarmUiState (
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class SingleAlarmViewModel @Inject constructor(
    private val insertAlarmUseCase: InsertAlarmUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(SingleAlarmUiState())
    val uiState: StateFlow<SingleAlarmUiState> = _uiState

    fun insertAlarm(alarm: AlarmModel) {
        viewModelScope.launch {
            try {
                insertAlarmUseCase.invoke(alarm)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }

}