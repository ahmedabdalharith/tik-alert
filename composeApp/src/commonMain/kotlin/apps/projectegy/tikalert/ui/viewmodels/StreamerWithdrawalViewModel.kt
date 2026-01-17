package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.WithdrawalDto
import apps.projectegy.tikalert.data.models.WithdrawalRequestDto
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StreamerWithdrawalViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _withdrawalsState = MutableStateFlow<UiState<List<WithdrawalDto>>>(UiState.Idle)
    val withdrawalsState: StateFlow<UiState<List<WithdrawalDto>>> = _withdrawalsState.asStateFlow()

    private val _requestState = MutableStateFlow<UiState<WithdrawalDto>>(UiState.Idle)
    val requestState: StateFlow<UiState<WithdrawalDto>> = _requestState.asStateFlow()

    private val _deleteState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val deleteState: StateFlow<UiState<Unit>> = _deleteState.asStateFlow()

    fun getWithdrawals() {
        viewModelScope.launch {
            _withdrawalsState.value = UiState.Loading
            repository.getWithdrawals()
                .onSuccess { _withdrawalsState.value = UiState.Success(it) }
                .onFailure { _withdrawalsState.value = UiState.Error(it.message ?: "Failed to load withdrawals") }
        }
    }

    fun requestWithdrawal(request: WithdrawalRequestDto) {
        viewModelScope.launch {
            _requestState.value = UiState.Loading
            repository.requestWithdrawal(request)
                .onSuccess {
                    _requestState.value = UiState.Success(it)
                    getWithdrawals() // Refresh list
                }
                .onFailure { _requestState.value = UiState.Error(it.message ?: "Failed to request withdrawal") }
        }
    }

    fun deleteWithdrawal(id: Int) {
        viewModelScope.launch {
            _deleteState.value = UiState.Loading
            repository.deleteWithdrawal(id)
                .onSuccess {
                    _deleteState.value = UiState.Success(Unit)
                    getWithdrawals() // Refresh list
                }
                .onFailure { _deleteState.value = UiState.Error(it.message ?: "Failed to delete withdrawal") }
        }
    }

    fun resetRequestState() {
        _requestState.value = UiState.Idle
    }

    fun resetDeleteState() {
        _deleteState.value = UiState.Idle
    }
}