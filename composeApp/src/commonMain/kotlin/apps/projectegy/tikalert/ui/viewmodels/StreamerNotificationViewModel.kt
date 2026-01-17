package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.NotificationDto
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StreamerNotificationViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _notificationsState = MutableStateFlow<UiState<List<NotificationDto>>>(UiState.Idle)
    val notificationsState: StateFlow<UiState<List<NotificationDto>>> = _notificationsState.asStateFlow()

    private val _markReadState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val markReadState: StateFlow<UiState<Unit>> = _markReadState.asStateFlow()

    fun getNotifications() {
        viewModelScope.launch {
            _notificationsState.value = UiState.Loading
            repository.getNotifications()
                .onSuccess { _notificationsState.value = UiState.Success(it) }
                .onFailure { _notificationsState.value = UiState.Error(it.message ?: "Failed to load notifications") }
        }
    }

    fun markAsRead(id: Long) {
        viewModelScope.launch {
            _markReadState.value = UiState.Loading
            repository.markNotificationAsRead(id)
                .onSuccess {
                    _markReadState.value = UiState.Success(Unit)
                    getNotifications() // Refresh list
                }
                .onFailure { _markReadState.value = UiState.Error(it.message ?: "Failed to mark as read") }
        }
    }

    fun resetMarkReadState() {
        _markReadState.value = UiState.Idle
    }
}