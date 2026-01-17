package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.SupporterProfileDto
import apps.projectegy.tikalert.data.models.UpdateLeaderboardVisibilityRequest
import apps.projectegy.tikalert.data.models.UpdateSupporterProfileRequest
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SupporterProfileViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _profileState = MutableStateFlow<UiState<SupporterProfileDto>>(UiState.Idle)
    val profileState: StateFlow<UiState<SupporterProfileDto>> = _profileState.asStateFlow()

    private val _updateProfileState = MutableStateFlow<UiState<SupporterProfileDto>>(UiState.Idle)
    val updateProfileState: StateFlow<UiState<SupporterProfileDto>> = _updateProfileState.asStateFlow()

    fun getProfile() {
        viewModelScope.launch {
            _profileState.value = UiState.Loading
            repository.getSupporterProfile()
                .onSuccess { _profileState.value = UiState.Success(it) }
                .onFailure { _profileState.value = UiState.Error(it.message ?: "Failed to load profile") }
        }
    }

    fun updateProfile(request: UpdateSupporterProfileRequest) {
        viewModelScope.launch {
            _updateProfileState.value = UiState.Loading
            repository.updateSupporterProfile(request)
                .onSuccess {
                    _updateProfileState.value = UiState.Success(it)
                    _profileState.value = UiState.Success(it)
                }
                .onFailure { _updateProfileState.value = UiState.Error(it.message ?: "Failed to update profile") }
        }
    }

    fun updateLeaderboardVisibility(isPublic: Boolean) {
        viewModelScope.launch {
            repository.updateLeaderboardVisibility(UpdateLeaderboardVisibilityRequest(isPublic))
                .onSuccess { getProfile() }
                .onFailure { /* Handle error */ }
        }
    }

    fun resetUpdateState() {
        _updateProfileState.value = UiState.Idle
    }
}