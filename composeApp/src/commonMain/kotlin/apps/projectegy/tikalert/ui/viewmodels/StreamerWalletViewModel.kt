package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.WalletTransactionDto
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StreamerWalletViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _transactionsState =
        MutableStateFlow<UiState<List<WalletTransactionDto>>>(UiState.Idle)
    val transactionsState: StateFlow<UiState<List<WalletTransactionDto>>> = _transactionsState.asStateFlow()

    fun getTransactions() {
        viewModelScope.launch {
            _transactionsState.value = UiState.Loading
            repository.getWalletTransactions()
                .onSuccess { _transactionsState.value = UiState.Success(it) }
                .onFailure { _transactionsState.value = UiState.Error(it.message ?: "Failed to load transactions") }
        }
    }
}