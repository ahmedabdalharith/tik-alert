package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.StreamerProfileDto
import apps.projectegy.tikalert.data.models.UpdateStreamerProfileRequest
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StreamerProfileViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _profileState = MutableStateFlow<UiState<StreamerProfileDto>>(UiState.Idle)
    val profileState: StateFlow<UiState<StreamerProfileDto>> = _profileState.asStateFlow()

    private val _updateProfileState = MutableStateFlow<UiState<StreamerProfileDto>>(UiState.Idle)
    val updateProfileState: StateFlow<UiState<StreamerProfileDto>> = _updateProfileState.asStateFlow()

    fun getProfile() {
        viewModelScope.launch {
            _profileState.value = UiState.Loading
            repository.getStreamerProfile()
                .onSuccess { _profileState.value = UiState.Success(it) }
                .onFailure { _profileState.value = UiState.Error(it.message ?: "Failed to load profile") }
        }
    }

    fun getProfileByUsername(username: String) {
        viewModelScope.launch {
            _profileState.value = UiState.Loading
            repository.getStreamerProfileByUsername(username)
                .onSuccess { _profileState.value = UiState.Success(it) }
                .onFailure { _profileState.value = UiState.Error(it.message ?: "Failed to load profile") }
        }
    }

    fun updateProfile(request: UpdateStreamerProfileRequest) {
        viewModelScope.launch {
            _updateProfileState.value = UiState.Loading
            repository.updateStreamerProfile(request)
                .onSuccess {
                    _updateProfileState.value = UiState.Success(it)
                    _profileState.value = UiState.Success(it)
                }
                .onFailure { _updateProfileState.value = UiState.Error(it.message ?: "Failed to update profile") }
        }
    }

    fun resetUpdateState() {
        _updateProfileState.value = UiState.Idle
    }
}