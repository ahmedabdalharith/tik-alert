package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.StreamerAchievementsDto
import apps.projectegy.tikalert.data.models.StreamerLast30DaysStatsDto
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class StreamerDashboardViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _statsState = MutableStateFlow<UiState<StreamerLast30DaysStatsDto>>(UiState.Idle)
    val statsState: StateFlow<UiState<StreamerLast30DaysStatsDto>> = _statsState.asStateFlow()

    private val _achievementsState =
        MutableStateFlow<UiState<StreamerAchievementsDto>>(UiState.Idle)
    val achievementsState: StateFlow<UiState<StreamerAchievementsDto>> = _achievementsState.asStateFlow()

    fun getLast30DaysStats() {
        viewModelScope.launch {
            _statsState.value = UiState.Loading
            repository.getStreamerLast30DaysStats()
                .onSuccess { _statsState.value = UiState.Success(it) }
                .onFailure { _statsState.value = UiState.Error(it.message ?: "Failed to load stats") }
        }
    }

    fun getAchievements() {
        viewModelScope.launch {
            _achievementsState.value = UiState.Loading
            repository.getStreamerAchievements()
                .onSuccess { _achievementsState.value = UiState.Success(it) }
                .onFailure { _achievementsState.value = UiState.Error(it.message ?: "Failed to load achievements") }
        }
    }

    fun refreshDashboard() {
        getLast30DaysStats()
        getAchievements()
    }
}