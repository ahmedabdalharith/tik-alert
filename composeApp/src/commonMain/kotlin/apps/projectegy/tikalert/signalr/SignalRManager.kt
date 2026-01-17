package apps.projectegy.tikalert.signalr

import apps.projectegy.tikalert.logging.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

/**
 * SignalR Manager for handling real-time connections
 * Platform-specific implementation required (Android/iOS)
 */
expect class SignalRManager {
    fun connect()
    fun disconnect()
    fun isConnected(): Boolean
    fun joinStreamerGroup(streamerId: String)
    fun leaveStreamerGroup(streamerId: String)
    fun acknowledgeAlert(alertId: Long)
    fun alertFinished(alertId: Long)
    fun acknowledgePromotion(promotionRequestId: Long)
    fun promotionFinished(promotionRequestId: Long)
}

/**
 * Alert Hub Manager - Main alerts hub connection
 */
class AlertHubManager(
    private val baseUrl: String,
    private val streamerId: String
) {
    companion object {
        private const val TAG = "🔔 ALERT_HUB"
        private const val HUB_ENDPOINT = "/hubs/alerts"
    }

    private val _connectionState = MutableStateFlow(ConnectionState.DISCONNECTED)
    val connectionState: StateFlow<ConnectionState> = _connectionState.asStateFlow()

    private val _donationAlerts = MutableStateFlow<DonationAlert?>(null)
    val donationAlerts: StateFlow<DonationAlert?> = _donationAlerts.asStateFlow()

    private val _goalAlerts = MutableStateFlow<GoalAlert?>(null)
    val goalAlerts: StateFlow<GoalAlert?> = _goalAlerts.asStateFlow()

    private val _promotionAlerts = MutableStateFlow<PromotionAlert?>(null)
    val promotionAlerts: StateFlow<PromotionAlert?> = _promotionAlerts.asStateFlow()

    private var signalRManager: SignalRManager? = null

    val hubUrl: String
        get() = "$baseUrl$HUB_ENDPOINT"

    fun connect() {
        try {
            _connectionState.value = ConnectionState.CONNECTING
            Log.d(TAG, "Connecting to AlertHub: $hubUrl")

            // Platform-specific SignalR connection will be initialized here
            // This is handled by expect/actual pattern

            _connectionState.value = ConnectionState.CONNECTED
            joinStreamerGroup()

        } catch (e: Exception) {
            Log.e(TAG, "Failed to connect to AlertHub", e)
            _connectionState.value = ConnectionState.ERROR
        }
    }

    fun disconnect() {
        try {
            leaveStreamerGroup()
            signalRManager?.disconnect()
            _connectionState.value = ConnectionState.DISCONNECTED
            Log.d(TAG, "Disconnected from AlertHub")
        } catch (e: Exception) {
            Log.e(TAG, "Error disconnecting from AlertHub", e)
        }
    }

    private fun joinStreamerGroup() {
        try {
            signalRManager?.joinStreamerGroup(streamerId)
            Log.d(TAG, "Joined streamer group: $streamerId")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to join streamer group", e)
        }
    }

    private fun leaveStreamerGroup() {
        try {
            signalRManager?.leaveStreamerGroup(streamerId)
            Log.d(TAG, "Left streamer group: $streamerId")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to leave streamer group", e)
        }
    }

    fun acknowledgeAlert(alertId: Long) {
        signalRManager?.acknowledgeAlert(alertId)
    }

    fun alertFinished(alertId: Long) {
        signalRManager?.alertFinished(alertId)
    }

    fun acknowledgePromotion(promotionRequestId: Long) {
        signalRManager?.acknowledgePromotion(promotionRequestId)
    }

    fun promotionFinished(promotionRequestId: Long) {
        signalRManager?.promotionFinished(promotionRequestId)
    }

    // Called by platform-specific implementation
    fun onDonationAlertReceived(alert: DonationAlert) {
        Log.d(TAG, "Donation Alert: ${alert.supporterName} - ${alert.amount} ${alert.currencySymbol}")
        _donationAlerts.value = alert
    }

    fun onGoalAlertReceived(alert: GoalAlert) {
        Log.d(TAG, "Goal Alert: ${alert.goalType} - ${alert.userName}")
        _goalAlerts.value = alert
    }

    fun onPromotionAlertReceived(alert: PromotionAlert) {
        Log.d(TAG, "Promotion Alert: ${alert.productName}")
        _promotionAlerts.value = alert
    }

    fun clearAlerts() {
        _donationAlerts.value = null
        _goalAlerts.value = null
        _promotionAlerts.value = null
    }
}

/**
 * Monetary Goal Hub Manager - Goal widget connection
 */
class MonetaryGoalHubManager(
    private val baseUrl: String,
    private val streamerId: String
) {
    companion object {
        private const val TAG = "🎯 GOAL_HUB"
        private const val HUB_ENDPOINT = "/hubs/goal"
    }

    private val _connectionState = MutableStateFlow(ConnectionState.DISCONNECTED)
    val connectionState: StateFlow<ConnectionState> = _connectionState.asStateFlow()

    private val _goalProgress = MutableStateFlow<GoalProgress?>(null)
    val goalProgress: StateFlow<GoalProgress?> = _goalProgress.asStateFlow()

    private val _goalCompleted = MutableStateFlow<GoalProgress?>(null)
    val goalCompleted: StateFlow<GoalProgress?> = _goalCompleted.asStateFlow()

    private val _goalReset = MutableStateFlow<GoalReset?>(null)
    val goalReset: StateFlow<GoalReset?> = _goalReset.asStateFlow()

    private var signalRManager: SignalRManager? = null

    val hubUrl: String
        get() = "$baseUrl$HUB_ENDPOINT"

    fun connect() {
        try {
            _connectionState.value = ConnectionState.CONNECTING
            Log.d(TAG, "Connecting to MonetaryGoalHub: $hubUrl")

            // Platform-specific SignalR connection
            _connectionState.value = ConnectionState.CONNECTED
            joinStreamerRoom()

        } catch (e: Exception) {
            Log.e(TAG, "Failed to connect to MonetaryGoalHub", e)
            _connectionState.value = ConnectionState.ERROR
        }
    }

    fun disconnect() {
        try {
            leaveStreamerRoom()
            signalRManager?.disconnect()
            _connectionState.value = ConnectionState.DISCONNECTED
            Log.d(TAG, "Disconnected from MonetaryGoalHub")
        } catch (e: Exception) {
            Log.e(TAG, "Error disconnecting from MonetaryGoalHub", e)
        }
    }

    private fun joinStreamerRoom() {
        try {
            signalRManager?.joinStreamerGroup(streamerId)
            Log.d(TAG, "Joined streamer room: $streamerId")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to join streamer room", e)
        }
    }

    private fun leaveStreamerRoom() {
        try {
            signalRManager?.leaveStreamerGroup(streamerId)
            Log.d(TAG, "Left streamer room: $streamerId")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to leave streamer room", e)
        }
    }

    // Called by platform-specific implementation
    fun onGoalProgressUpdated(progress: GoalProgress) {
        Log.d(TAG, "Goal Progress: ${progress.progressPercentage}%")
        _goalProgress.value = progress
    }

    fun onGoalCompleted(progress: GoalProgress) {
        Log.d(TAG, "Goal Completed: ${progress.currentAmount}/${progress.targetAmount}")
        _goalCompleted.value = progress
    }

    fun onGoalReset(reset: GoalReset) {
        Log.d(TAG, "Goal Reset: ${reset.goalId}")
        _goalReset.value = reset
        _goalProgress.value = null
        _goalCompleted.value = null
    }
}

// ==================== Connection State ====================

enum class ConnectionState {
    DISCONNECTED,
    CONNECTING,
    CONNECTED,
    RECONNECTING,
    ERROR
}

// ==================== Alert Models ====================

@Serializable
data class DonationAlert(
    val type: String,
    val id: Long,
    val alertId: String? = null,
    val streamerId: String,
    val supporterName: String,
    val supporterImage: String? = null,
    val amount: Double,
    val currency: String,
    val currencySymbol: String,
    val message: String? = null,
    val videoUrl: String? = null,
    val videoId: Int? = null,
    val paymentMethod: String? = null,
    val timestamp: String,

    // Display settings
    val soundEnabled: Boolean = true,
    val soundVolume: Int = 100,
    val fadeInEnabled: Boolean = false,
    val fadeOutEnabled: Boolean = false,
    val displayDurationSeconds: Int = 10,
    val startDelaySeconds: Int = 0,
    val showSupporterImage: Boolean = true,
    val showSupporterName: Boolean = true,
    val showSupportAmount: Boolean = true,
    val position: String = "Center",
    val messageAnimation: String = "Fade",
    val nameAnimation: String = "SlideUp",
    val amountAnimation: String = "CountUp",

    // Sizes
    val imageSizePercent: Int = 100,
    val nameSizePercent: Int = 100,
    val amountSizePercent: Int = 100,
    val messageSizePercent: Int = 100
)

@Serializable
data class GoalAlert(
    val type: String,
    val alertId: String? = null,
    val streamerId: String,
    val goalType: String,
    val userName: String,
    val displayName: String? = null,
    val userAvatar: String? = null,
    val targetValue: Double,
    val currentValue: Double,
    val isAchieved: Boolean,
    val goalMessage: String? = null,
    val videoUrl: String? = null,
    val videoId: Int? = null,
    val milestoneNumber: Int,
    val alertsSentSoFar: Int,
    val alertsRemaining: Int,
    val totalMilestonesAchieved: Int,
    val soundEnabled: Boolean = true,
    val soundVolume: Int = 100,
    val displayDurationSeconds: Int = 10,
    val showUserName: Boolean = true,
    val showUserAvatar: Boolean = true,
    val position: String = "Center",
    val timestamp: String
)

@Serializable
data class PromotionAlert(
    val type: String,
    val id: Long,
    val alertId: String? = null,
    val streamerId: String,
    val productName: String,
    val productDescription: String? = null,
    val productImageUrl: String? = null,
    val promoterName: String,
    val displayDurationSeconds: Int = 15,
    val appearanceNumber: Int,
    val totalAppearances: Int,
    val timestamp: String
)

@Serializable
data class GoalProgress(
    val streamerId: String,
    val goalId: Long,
    val currentAmount: Double,
    val targetAmount: Double,
    val currency: String,
    val progressPercentage: Double,
    val isCompleted: Boolean,
    val addedAmount: Double,
    val supporterName: String? = null,
    val supporterAvatar: String? = null
)

@Serializable
data class GoalReset(
    val streamerId: String,
    val goalId: Long
)

@Serializable
data class JoinedGroupResponse(
    val streamerId: String,
    val success: Boolean
)