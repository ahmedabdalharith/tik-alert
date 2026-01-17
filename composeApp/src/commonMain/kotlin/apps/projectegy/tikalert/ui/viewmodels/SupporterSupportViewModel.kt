package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.SupportFromWalletRequest
import apps.projectegy.tikalert.data.models.SupportHistoryListDto
import apps.projectegy.tikalert.data.models.SupportResponse
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SupporterSupportViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _supportState = MutableStateFlow<UiState<SupportResponse>>(UiState.Idle)
    val supportState: StateFlow<UiState<SupportResponse>> = _supportState.asStateFlow()

    private val _historyState = MutableStateFlow<UiState<SupportHistoryListDto>>(UiState.Idle)
    val historyState: StateFlow<UiState<SupportHistoryListDto>> = _historyState.asStateFlow()

    fun supportStreamer(request: SupportFromWalletRequest) {
        viewModelScope.launch {
            _supportState.value = UiState.Loading
            repository.supportStreamer(request)
                .onSuccess { _supportState.value = UiState.Success(it) }
                .onFailure { _supportState.value = UiState.Error(it.message ?: "Failed to support streamer") }
        }
    }

    fun getSupportHistory(page: Int = 1, pageSize: Int = 20) {
        viewModelScope.launch {
            _historyState.value = UiState.Loading
            repository.getSupportHistory(page, pageSize)
                .onSuccess { _historyState.value = UiState.Success(it) }
                .onFailure { _historyState.value = UiState.Error(it.message ?: "Failed to load history") }
        }
    }

    fun resetSupportState() {
        _supportState.value = UiState.Idle
    }
}