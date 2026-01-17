package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.FavoriteStreamerDto
import apps.projectegy.tikalert.data.models.SupporterStatsDto
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SupporterStatsViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _statsState = MutableStateFlow<UiState<SupporterStatsDto>>(UiState.Idle)
    val statsState: StateFlow<UiState<SupporterStatsDto>> = _statsState.asStateFlow()

    private val _favoritesState = MutableStateFlow<UiState<List<FavoriteStreamerDto>>>(UiState.Idle)
    val favoritesState: StateFlow<UiState<List<FavoriteStreamerDto>>> = _favoritesState.asStateFlow()

    fun getStats() {
        viewModelScope.launch {
            _statsState.value = UiState.Loading
            repository.getSupporterStats()
                .onSuccess { _statsState.value = UiState.Success(it) }
                .onFailure { _statsState.value = UiState.Error(it.message ?: "Failed to load stats") }
        }
    }

    fun getFavoriteStreamers(limit: Int = 10) {
        viewModelScope.launch {
            _favoritesState.value = UiState.Loading
            repository.getFavoriteStreamers(limit)
                .onSuccess { _favoritesState.value = UiState.Success(it) }
                .onFailure { _favoritesState.value = UiState.Error(it.message ?: "Failed to load favorites") }
        }
    }
}