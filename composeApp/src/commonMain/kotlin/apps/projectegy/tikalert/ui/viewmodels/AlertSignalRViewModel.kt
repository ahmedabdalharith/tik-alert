package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.remote.BaseUrl
import apps.projectegy.tikalert.data.settings.SettingsManager
import apps.projectegy.tikalert.logging.Log
import apps.projectegy.tikalert.signalr.*
import apps.projectegy.tikalert.utils.Constants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for managing SignalR alert connections
 * Handles both AlertHub and MonetaryGoalHub
 */
class AlertSignalRViewModel(
    private val settingsManager: SettingsManager
) : ViewModel() {

    companion object {
        private const val TAG = "🔔 ALERT_VM"
    }

    // Alert Hub Manager
    private var alertHubManager: AlertHubManager? = null

    // Goal Hub Manager
    private var goalHubManager: MonetaryGoalHubManager? = null

    // Connection states
    private val _alertHubState = MutableStateFlow(ConnectionState.DISCONNECTED)
    val alertHubState: StateFlow<ConnectionState> = _alertHubState.asStateFlow()

    private val _goalHubState = MutableStateFlow(ConnectionState.DISCONNECTED)
    val goalHubState: StateFlow<ConnectionState> = _goalHubState.asStateFlow()

    // Alert flows
    private val _currentDonationAlert = MutableStateFlow<DonationAlert?>(null)
    val currentDonationAlert: StateFlow<DonationAlert?> = _currentDonationAlert.asStateFlow()

    private val _currentGoalAlert = MutableStateFlow<GoalAlert?>(null)
    val currentGoalAlert: StateFlow<GoalAlert?> = _currentGoalAlert.asStateFlow()

    private val _currentPromotionAlert = MutableStateFlow<PromotionAlert?>(null)
    val currentPromotionAlert: StateFlow<PromotionAlert?> = _currentPromotionAlert.asStateFlow()

    private val _goalProgress = MutableStateFlow<GoalProgress?>(null)
    val goalProgress: StateFlow<GoalProgress?> = _goalProgress.asStateFlow()

    private val _goalCompleted = MutableStateFlow<GoalProgress?>(null)
    val goalCompleted: StateFlow<GoalProgress?> = _goalCompleted.asStateFlow()

    // Alert queue
    private val _alertQueue = MutableStateFlow<List<Any>>(emptyList())
    val alertQueue: StateFlow<List<Any>> = _alertQueue.asStateFlow()

    private val _isPlayingAlert = MutableStateFlow(false)
    val isPlayingAlert: StateFlow<Boolean> = _isPlayingAlert.asStateFlow()

    /**
     * Initialize and connect to SignalR hubs
     */
    fun connectToHubs() {
        val streamerId = settingsManager.userId.value
        if (streamerId.isNullOrEmpty()) {
            Log.w(TAG, "Cannot connect - no streamer ID")
            return
        }

        viewModelScope.launch {
            connectToAlertHub(streamerId)
            connectToGoalHub(streamerId)
        }
    }

    /**
     * Connect to AlertHub
     */
    private fun connectToAlertHub(streamerId: String) {
        try {
            Log.d(TAG, "Connecting to AlertHub for streamer: $streamerId")
            _alertHubState.value = ConnectionState.CONNECTING

            alertHubManager = AlertHubManager(
                baseUrl = BaseUrl.BASE_URL,
                streamerId = streamerId
            )

            alertHubManager?.connect()

            // Collect alerts
            viewModelScope.launch {
                alertHubManager?.donationAlerts?.collect { alert ->
                    alert?.let { handleDonationAlert(it) }
                }
            }

            viewModelScope.launch {
                alertHubManager?.goalAlerts?.collect { alert ->
                    alert?.let { handleGoalAlert(it) }
                }
            }

            viewModelScope.launch {
                alertHubManager?.promotionAlerts?.collect { alert ->
                    alert?.let { handlePromotionAlert(it) }
                }
            }

            viewModelScope.launch {
                alertHubManager?.connectionState?.collect { state ->
                    _alertHubState.value = state
                }
            }

        } catch (e: Exception) {
            Log.e(TAG, "Failed to connect to AlertHub", e)
            _alertHubState.value = ConnectionState.ERROR
        }
    }

    /**
     * Connect to MonetaryGoalHub
     */
    private fun connectToGoalHub(streamerId: String) {
        try {
            Log.d(TAG, "Connecting to GoalHub for streamer: $streamerId")
            _goalHubState.value = ConnectionState.CONNECTING

            goalHubManager = MonetaryGoalHubManager(
                baseUrl = BaseUrl.BASE_URL,
                streamerId = streamerId
            )

            goalHubManager?.connect()

            // Collect goal updates
            viewModelScope.launch {
                goalHubManager?.goalProgress?.collect { progress ->
                    progress?.let {
                        _goalProgress.value = it
                        Log.d(TAG, "Goal progress: ${it.progressPercentage}%")
                    }
                }
            }

            viewModelScope.launch {
                goalHubManager?.goalCompleted?.collect { completed ->
                    completed?.let {
                        _goalCompleted.value = it
                        Log.d(TAG, "Goal completed!")
                    }
                }
            }

            viewModelScope.launch {
                goalHubManager?.goalReset?.collect { reset ->
                    reset?.let {
                        _goalProgress.value = null
                        _goalCompleted.value = null
                        Log.d(TAG, "Goal reset")
                    }
                }
            }

            viewModelScope.launch {
                goalHubManager?.connectionState?.collect { state ->
                    _goalHubState.value = state
                }
            }

        } catch (e: Exception) {
            Log.e(TAG, "Failed to connect to GoalHub", e)
            _goalHubState.value = ConnectionState.ERROR
        }
    }

    /**
     * Handle donation alert - add to queue
     */
    private fun handleDonationAlert(alert: DonationAlert) {
        Log.d(TAG, "Donation: ${alert.supporterName} - ${alert.amount} ${alert.currencySymbol}")
        addAlertToQueue(alert)
        acknowledgeAlert(alert.id)
    }

    /**
     * Handle goal alert - add to queue
     */
    private fun handleGoalAlert(alert: GoalAlert) {
        Log.d(TAG, "Goal Alert: ${alert.goalType} - ${alert.userName}")
        addAlertToQueue(alert)
    }

    /**
     * Handle promotion alert - add to queue
     */
    private fun handlePromotionAlert(alert: PromotionAlert) {
        Log.d(TAG, "Promotion: ${alert.productName}")
        addAlertToQueue(alert)
        acknowledgePromotion(alert.id)
    }

    /**
     * Add alert to queue
     */
    private fun addAlertToQueue(alert: Any) {
        val currentQueue = _alertQueue.value.toMutableList()
        currentQueue.add(alert)
        _alertQueue.value = currentQueue

        // Auto-play if not currently playing
        if (!_isPlayingAlert.value) {
            playNextAlert()
        }
    }

    /**
     * Play next alert in queue
     */
    fun playNextAlert() {
        val queue = _alertQueue.value
        if (queue.isEmpty()) {
            _isPlayingAlert.value = false
            return
        }

        val alert = queue.first()
        _isPlayingAlert.value = true

        when (alert) {
            is DonationAlert -> {
                _currentDonationAlert.value = alert
                Log.d(TAG, "Playing donation alert: ${alert.id}")
            }
            is GoalAlert -> {
                _currentGoalAlert.value = alert
                Log.d(TAG, "Playing goal alert")
            }
            is PromotionAlert -> {
                _currentPromotionAlert.value = alert
                Log.d(TAG, "Playing promotion alert: ${alert.id}")
            }
        }
    }

    /**
     * Alert finished playing - move to next
     */
    fun alertFinished() {
        val currentAlert = when {
            _currentDonationAlert.value != null -> _currentDonationAlert.value
            _currentGoalAlert.value != null -> _currentGoalAlert.value
            _currentPromotionAlert.value != null -> _currentPromotionAlert.value
            else -> null
        }

        currentAlert?.let { alert ->
            // Notify server
            when (alert) {
                is DonationAlert -> alertHubManager?.alertFinished(alert.id)
                is PromotionAlert -> alertHubManager?.promotionFinished(alert.id)
            }

            // Remove from queue
            val currentQueue = _alertQueue.value.toMutableList()
            if (currentQueue.isNotEmpty()) {
                currentQueue.removeAt(0)
                _alertQueue.value = currentQueue
            }

            // Clear current alert
            clearCurrentAlert()

            // Play next
            if (currentQueue.isNotEmpty()) {
                playNextAlert()
            } else {
                _isPlayingAlert.value = false
            }
        }
    }

    /**
     * Skip current alert
     */
    fun skipCurrentAlert() {
        clearCurrentAlert()

        val currentQueue = _alertQueue.value.toMutableList()
        if (currentQueue.isNotEmpty()) {
            currentQueue.removeAt(0)
            _alertQueue.value = currentQueue
        }

        if (currentQueue.isNotEmpty()) {
            playNextAlert()
        } else {
            _isPlayingAlert.value = false
        }
    }

    /**
     * Clear current playing alert
     */
    private fun clearCurrentAlert() {
        _currentDonationAlert.value = null
        _currentGoalAlert.value = null
        _currentPromotionAlert.value = null
    }

    /**
     * Clear all alerts
     */
    fun clearAllAlerts() {
        _alertQueue.value = emptyList()
        clearCurrentAlert()
        _isPlayingAlert.value = false
    }

    /**
     * Acknowledge alert
     */
    private fun acknowledgeAlert(alertId: Long) {
        alertHubManager?.acknowledgeAlert(alertId)
    }

    /**
     * Acknowledge promotion
     */
    private fun acknowledgePromotion(promotionId: Long) {
        alertHubManager?.acknowledgePromotion(promotionId)
    }

    /**
     * Disconnect from all hubs
     */
    fun disconnectFromHubs() {
        viewModelScope.launch {
            Log.d(TAG, "Disconnecting from all hubs")
            alertHubManager?.disconnect()
            goalHubManager?.disconnect()
            _alertHubState.value = ConnectionState.DISCONNECTED
            _goalHubState.value = ConnectionState.DISCONNECTED
        }
    }

    /**
     * Reconnect to all hubs
     */
    fun reconnectToHubs() {
        disconnectFromHubs()
        connectToHubs()
    }

    override fun onCleared() {
        super.onCleared()
        disconnectFromHubs()
    }
}