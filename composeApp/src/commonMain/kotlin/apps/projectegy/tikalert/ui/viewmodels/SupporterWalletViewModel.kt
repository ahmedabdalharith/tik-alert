package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.ChargeWalletRequest
import apps.projectegy.tikalert.data.models.ChargeWalletResponse
import apps.projectegy.tikalert.data.models.WalletBalanceDto
import apps.projectegy.tikalert.data.models.WalletTransactionHistoryDto
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SupporterWalletViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _balanceState = MutableStateFlow<UiState<WalletBalanceDto>>(UiState.Idle)
    val balanceState: StateFlow<UiState<WalletBalanceDto>> = _balanceState.asStateFlow()

    private val _transactionsState =
        MutableStateFlow<UiState<WalletTransactionHistoryDto>>(UiState.Idle)
    val transactionsState: StateFlow<UiState<WalletTransactionHistoryDto>> = _transactionsState.asStateFlow()

    private val _chargeState = MutableStateFlow<UiState<ChargeWalletResponse>>(UiState.Idle)
    val chargeState: StateFlow<UiState<ChargeWalletResponse>> = _chargeState.asStateFlow()

    fun getBalance() {
        viewModelScope.launch {
            _balanceState.value = UiState.Loading
            repository.getSupporterWalletBalance()
                .onSuccess { _balanceState.value = UiState.Success(it) }
                .onFailure { _balanceState.value = UiState.Error(it.message ?: "Failed to load balance") }
        }
    }

    fun getTransactions(page: Int = 1, pageSize: Int = 20) {
        viewModelScope.launch {
            _transactionsState.value = UiState.Loading
            repository.getSupporterWalletTransactions(page, pageSize)
                .onSuccess { _transactionsState.value = UiState.Success(it) }
                .onFailure { _transactionsState.value = UiState.Error(it.message ?: "Failed to load transactions") }
        }
    }

    fun chargeWallet(request: ChargeWalletRequest) {
        viewModelScope.launch {
            _chargeState.value = UiState.Loading
            repository.chargeSupporterWallet(request)
                .onSuccess {
                    _chargeState.value = UiState.Success(it)
                    getBalance() // Refresh balance
                }
                .onFailure { _chargeState.value = UiState.Error(it.message ?: "Failed to charge wallet") }
        }
    }

    fun resetChargeState() {
        _chargeState.value = UiState.Idle
    }
}