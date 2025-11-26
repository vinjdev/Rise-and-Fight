package com.example.riseandfight.presentation.fight

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.riseandfight.domain.models.AlarmModel
import com.example.riseandfight.domain.models.StatModel
import com.example.riseandfight.domain.usecases.InsertStatUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StatUiState (
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class StatViewModel @Inject constructor(
    private val insertStatUseCase: InsertStatUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(StatUiState())
    val uiState: StateFlow<StatUiState> = _uiState

    fun insertStat(stat: StatModel) {
        viewModelScope.launch {
            try {
                insertStatUseCase.invoke(stat)
                _uiState.value = _uiState.value.copy(isLoading = false)
            } catch (e: Exception) {
                _uiState.value.copy(isLoading = false, error = e.message)
            }
        }
    }

}