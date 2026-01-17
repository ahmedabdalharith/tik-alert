package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// ==================== Streamer Video ViewModel ====================

class StreamerVideoViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _videosState = MutableStateFlow<UiState<List<StreamerVideoDto>>>(UiState.Idle)
    val videosState: StateFlow<UiState<List<StreamerVideoDto>>> = _videosState.asStateFlow()

    private val _uploadState = MutableStateFlow<UiState<StreamerVideoDto>>(UiState.Idle)
    val uploadState: StateFlow<UiState<StreamerVideoDto>> = _uploadState.asStateFlow()

    private val _deleteState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val deleteState: StateFlow<UiState<Unit>> = _deleteState.asStateFlow()

    private val _storageState = MutableStateFlow<UiState<StorageInfoDto>>(UiState.Idle)
    val storageState: StateFlow<UiState<StorageInfoDto>> = _storageState.asStateFlow()

    fun getVideos(categoryId: Long? = null, sourceType: StreamerVideoSource? = null) {
        viewModelScope.launch {
            _videosState.value = UiState.Loading
            repository.getStreamerVideos(categoryId, sourceType)
                .onSuccess { _videosState.value = UiState.Success(it) }
                .onFailure { _videosState.value = UiState.Error(it.message ?: "Failed to load videos") }
        }
    }

    fun uploadVideo(request: CreateVideoRequest, videoFile: ByteArray) {
        viewModelScope.launch {
            _uploadState.value = UiState.Loading
            repository.uploadVideo(request, videoFile)
                .onSuccess {
                    _uploadState.value = UiState.Success(it)
                    getVideos() // Refresh list
                }
                .onFailure { _uploadState.value = UiState.Error(it.message ?: "Failed to upload video") }
        }
    }

    fun deleteVideo(id: Int) {
        viewModelScope.launch {
            _deleteState.value = UiState.Loading
            repository.deleteVideo(id)
                .onSuccess {
                    _deleteState.value = UiState.Success(Unit)
                    getVideos() // Refresh list
                }
                .onFailure { _deleteState.value = UiState.Error(it.message ?: "Failed to delete video") }
        }
    }

    fun toggleVideoActive(id: Int) {
        viewModelScope.launch {
            repository.toggleVideoActive(id)
                .onSuccess { getVideos() } // Refresh list
                .onFailure { /* Handle error */ }
        }
    }

    fun getStorageInfo() {
        viewModelScope.launch {
            _storageState.value = UiState.Loading
            repository.getStorageInfo()
                .onSuccess { _storageState.value = UiState.Success(it) }
                .onFailure { _storageState.value = UiState.Error(it.message ?: "Failed to load storage info") }
        }
    }

    fun resetUploadState() {
        _uploadState.value = UiState.Idle
    }

    fun resetDeleteState() {
        _deleteState.value = UiState.Idle
    }
}

// ==================== Streamer Alert ViewModel ====================

class StreamerAlertViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _alertsState = MutableStateFlow<UiState<List<StreamerAlertDto>>>(UiState.Idle)
    val alertsState: StateFlow<UiState<List<StreamerAlertDto>>> = _alertsState.asStateFlow()

    private val _createState = MutableStateFlow<UiState<StreamerAlertDto>>(UiState.Idle)
    val createState: StateFlow<UiState<StreamerAlertDto>> = _createState.asStateFlow()

    private val _updateState = MutableStateFlow<UiState<StreamerAlertDto>>(UiState.Idle)
    val updateState: StateFlow<UiState<StreamerAlertDto>> = _updateState.asStateFlow()

    private val _deleteState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val deleteState: StateFlow<UiState<Unit>> = _deleteState.asStateFlow()

    private val _optionsState = MutableStateFlow<UiState<AlertOptionsDto>>(UiState.Idle)
    val optionsState: StateFlow<UiState<AlertOptionsDto>> = _optionsState.asStateFlow()

    fun getAlerts(alertType: AlertType? = null, isEnabled: Boolean? = null) {
        viewModelScope.launch {
            _alertsState.value = UiState.Loading
            repository.getAlerts(alertType, isEnabled)
                .onSuccess { _alertsState.value = UiState.Success(it) }
                .onFailure { _alertsState.value = UiState.Error(it.message ?: "Failed to load alerts") }
        }
    }

    fun createAlert(request: CreateAlertRequest) {
        viewModelScope.launch {
            _createState.value = UiState.Loading
            repository.createAlert(request)
                .onSuccess {
                    _createState.value = UiState.Success(it)
                    getAlerts() // Refresh list
                }
                .onFailure { _createState.value = UiState.Error(it.message ?: "Failed to create alert") }
        }
    }

    fun updateAlert(id: Long, request: UpdateAlertRequest) {
        viewModelScope.launch {
            _updateState.value = UiState.Loading
            repository.updateAlert(id, request)
                .onSuccess {
                    _updateState.value = UiState.Success(it)
                    getAlerts() // Refresh list
                }
                .onFailure { _updateState.value = UiState.Error(it.message ?: "Failed to update alert") }
        }
    }

    fun deleteAlert(id: Long) {
        viewModelScope.launch {
            _deleteState.value = UiState.Loading
            repository.deleteAlert(id)
                .onSuccess {
                    _deleteState.value = UiState.Success(Unit)
                    getAlerts() // Refresh list
                }
                .onFailure { _deleteState.value = UiState.Error(it.message ?: "Failed to delete alert") }
        }
    }

    fun toggleAlert(id: Long) {
        viewModelScope.launch {
            repository.toggleAlert(id)
                .onSuccess { getAlerts() } // Refresh list
                .onFailure { /* Handle error */ }
        }
    }

    fun getAlertOptions() {
        viewModelScope.launch {
            _optionsState.value = UiState.Loading
            repository.getAlertOptions()
                .onSuccess { _optionsState.value = UiState.Success(it) }
                .onFailure { _optionsState.value = UiState.Error(it.message ?: "Failed to load options") }
        }
    }

    fun resetCreateState() {
        _createState.value = UiState.Idle
    }

    fun resetUpdateState() {
        _updateState.value = UiState.Idle
    }

    fun resetDeleteState() {
        _deleteState.value = UiState.Idle
    }
}

// ==================== Alert Event ViewModel ====================

class AlertEventViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _queueState = MutableStateFlow<UiState<AlertQueueDto>>(UiState.Idle)
    val queueState: StateFlow<UiState<AlertQueueDto>> = _queueState.asStateFlow()

    private val _nextAlertState = MutableStateFlow<UiState<AlertEventDto?>>(UiState.Idle)
    val nextAlertState: StateFlow<UiState<AlertEventDto?>> = _nextAlertState.asStateFlow()

    fun getAlertQueue() {
        viewModelScope.launch {
            _queueState.value = UiState.Loading
            repository.getAlertQueue()
                .onSuccess { _queueState.value = UiState.Success(it) }
                .onFailure { _queueState.value = UiState.Error(it.message ?: "Failed to load queue") }
        }
    }

    fun getNextAlert() {
        viewModelScope.launch {
            _nextAlertState.value = UiState.Loading
            repository.getNextAlert()
                .onSuccess { _nextAlertState.value = UiState.Success(it) }
                .onFailure { _nextAlertState.value = UiState.Error(it.message ?: "Failed to get next alert") }
        }
    }

    fun markAlertAsPlayed(id: Long) {
        viewModelScope.launch {
            repository.markAlertAsPlayed(id)
                .onSuccess {
                    getAlertQueue() // Refresh queue
                    getNextAlert() // Get next alert
                }
                .onFailure { /* Handle error */ }
        }
    }
}

// ==================== Goal ViewModel ====================

class GoalViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _goalsState = MutableStateFlow<UiState<List<GoalDto>>>(UiState.Idle)
    val goalsState: StateFlow<UiState<List<GoalDto>>> = _goalsState.asStateFlow()

    private val _createState = MutableStateFlow<UiState<GoalDto>>(UiState.Idle)
    val createState: StateFlow<UiState<GoalDto>> = _createState.asStateFlow()

    private val _updateState = MutableStateFlow<UiState<GoalDto>>(UiState.Idle)
    val updateState: StateFlow<UiState<GoalDto>> = _updateState.asStateFlow()

    private val _deleteState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val deleteState: StateFlow<UiState<Unit>> = _deleteState.asStateFlow()

    private val _statsState = MutableStateFlow<UiState<GoalStatsDto>>(UiState.Idle)
    val statsState: StateFlow<UiState<GoalStatsDto>> = _statsState.asStateFlow()

    fun getGoals() {
        viewModelScope.launch {
            _goalsState.value = UiState.Loading
            repository.getGoals()
                .onSuccess { _goalsState.value = UiState.Success(it) }
                .onFailure { _goalsState.value = UiState.Error(it.message ?: "Failed to load goals") }
        }
    }

    fun createGoal(request: CreateGoalRequest) {
        viewModelScope.launch {
            _createState.value = UiState.Loading
            repository.createGoal(request)
                .onSuccess {
                    _createState.value = UiState.Success(it)
                    getGoals() // Refresh list
                }
                .onFailure { _createState.value = UiState.Error(it.message ?: "Failed to create goal") }
        }
    }

    fun updateGoal(id: Long, request: UpdateGoalRequest) {
        viewModelScope.launch {
            _updateState.value = UiState.Loading
            repository.updateGoal(id, request)
                .onSuccess {
                    _updateState.value = UiState.Success(it)
                    getGoals() // Refresh list
                }
                .onFailure { _updateState.value = UiState.Error(it.message ?: "Failed to update goal") }
        }
    }

    fun deleteGoal(id: Long) {
        viewModelScope.launch {
            _deleteState.value = UiState.Loading
            repository.deleteGoal(id)
                .onSuccess {
                    _deleteState.value = UiState.Success(Unit)
                    getGoals() // Refresh list
                }
                .onFailure { _deleteState.value = UiState.Error(it.message ?: "Failed to delete goal") }
        }
    }

    fun getGoalStats() {
        viewModelScope.launch {
            _statsState.value = UiState.Loading
            repository.getGoalStats()
                .onSuccess { _statsState.value = UiState.Success(it) }
                .onFailure { _statsState.value = UiState.Error(it.message ?: "Failed to load stats") }
        }
    }

    fun resetCreateState() {
        _createState.value = UiState.Idle
    }

    fun resetUpdateState() {
        _updateState.value = UiState.Idle
    }

    fun resetDeleteState() {
        _deleteState.value = UiState.Idle
    }
}

// ==================== Goal Config ViewModel ====================

class GoalConfigViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _configState = MutableStateFlow<UiState<MonetaryGoalConfigDto>>(UiState.Idle)
    val configState: StateFlow<UiState<MonetaryGoalConfigDto>> = _configState.asStateFlow()

    private val _saveState = MutableStateFlow<UiState<MonetaryGoalConfigDto>>(UiState.Idle)
    val saveState: StateFlow<UiState<MonetaryGoalConfigDto>> = _saveState.asStateFlow()

    private val _resetState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val resetState: StateFlow<UiState<Unit>> = _resetState.asStateFlow()

    fun getConfig() {
        viewModelScope.launch {
            _configState.value = UiState.Loading
            repository.getGoalConfig()
                .onSuccess { _configState.value = UiState.Success(it) }
                .onFailure { _configState.value = UiState.Error(it.message ?: "Failed to load config") }
        }
    }

    fun saveConfig(request: SaveMonetaryGoalConfigRequest) {
        viewModelScope.launch {
            _saveState.value = UiState.Loading
            repository.saveGoalConfig(request)
                .onSuccess {
                    _saveState.value = UiState.Success(it)
                    _configState.value = UiState.Success(it)
                }
                .onFailure { _saveState.value = UiState.Error(it.message ?: "Failed to save config") }
        }
    }

    fun resetGoal() {
        viewModelScope.launch {
            _resetState.value = UiState.Loading
            repository.resetGoal()
                .onSuccess {
                    _resetState.value = UiState.Success(Unit)
                    getConfig() // Refresh config
                }
                .onFailure { _resetState.value = UiState.Error(it.message ?: "Failed to reset goal") }
        }
    }

    fun resetSaveState() {
        _saveState.value = UiState.Idle
    }

    fun resetResetState() {
        _resetState.value = UiState.Idle
    }
}

// ==================== Leaderboard ViewModel ====================

class LeaderboardViewModel(
    private val repository: TikAlertRepository
) : ViewModel() {

    private val _topSupportersState = MutableStateFlow<UiState<List<TopSupporterSimpleDto>>>(UiState.Idle)
    val topSupportersState: StateFlow<UiState<List<TopSupporterSimpleDto>>> = _topSupportersState.asStateFlow()

    private val _topStreamersState = MutableStateFlow<UiState<List<TopStreamerSimpleDto>>>(UiState.Idle)
    val topStreamersState: StateFlow<UiState<List<TopStreamerSimpleDto>>> = _topStreamersState.asStateFlow()

    private val _latestSupportsState = MutableStateFlow<UiState<List<LatestSupportDto>>>(UiState.Idle)
    val latestSupportsState: StateFlow<UiState<List<LatestSupportDto>>> = _latestSupportsState.asStateFlow()

    fun getTopSupporters(limit: Int = 10) {
        viewModelScope.launch {
            _topSupportersState.value = UiState.Loading
            repository.getTopSupporters(limit)
                .onSuccess { _topSupportersState.value = UiState.Success(it) }
                .onFailure { _topSupportersState.value = UiState.Error(it.message ?: "Failed to load top supporters") }
        }
    }

    fun getTopSupportersMonthly(year: Int, month: Int, limit: Int = 10) {
        viewModelScope.launch {
            _topSupportersState.value = UiState.Loading
            repository.getTopSupportersMonthly(year, month, limit)
                .onSuccess { _topSupportersState.value = UiState.Success(it) }
                .onFailure { _topSupportersState.value = UiState.Error(it.message ?: "Failed to load top supporters") }
        }
    }

    fun getTopStreamers(limit: Int = 10) {
        viewModelScope.launch {
            _topStreamersState.value = UiState.Loading
            repository.getTopStreamers(limit)
                .onSuccess { _topStreamersState.value = UiState.Success(it) }
                .onFailure { _topStreamersState.value = UiState.Error(it.message ?: "Failed to load top streamers") }
        }
    }

    fun getTopStreamersMonthly(year: Int, month: Int, limit: Int = 10) {
        viewModelScope.launch {
            _topStreamersState.value = UiState.Loading
            repository.getTopStreamersMonthly(year, month, limit)
                .onSuccess { _topStreamersState.value = UiState.Success(it) }
                .onFailure { _topStreamersState.value = UiState.Error(it.message ?: "Failed to load top streamers") }
        }
    }

    fun getLatestSupports(limit: Int = 10) {
        viewModelScope.launch {
            _latestSupportsState.value = UiState.Loading
            repository.getLatestSupports(limit)
                .onSuccess { _latestSupportsState.value = UiState.Success(it) }
                .onFailure { _latestSupportsState.value = UiState.Error(it.message ?: "Failed to load latest supports") }
        }
    }
}
