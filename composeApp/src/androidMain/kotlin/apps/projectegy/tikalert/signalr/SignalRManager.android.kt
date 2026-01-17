package apps.projectegy.tikalert.signalr

import com.microsoft.signalr.HubConnection
import com.microsoft.signalr.HubConnectionBuilder
import com.microsoft.signalr.HubConnectionState
import apps.projectegy.tikalert.logging.Log

actual class SignalRManager {

    companion object {
        private const val TAG = "SIGNALR"
    }

    private var hubConnection: HubConnection? = null
    private var hubUrl: String = ""

    fun initialize(
        url: String,
        onAlertReceived: (String, Any) -> Unit
    ) {
        hubUrl = url

        try {
            hubConnection = HubConnectionBuilder
                .create(hubUrl)
                .build()

            registerEventHandlers(onAlertReceived)

            Log.d(TAG, "Initialized for $hubUrl")
        } catch (e: Exception) {
            Log.e(TAG, "Initialization failed", e)
        }
    }

    private fun registerEventHandlers(
        onAlertReceived: (String, Any) -> Unit
    ) {
        hubConnection?.apply {

            on(
                "ReceiveDonationAlert",
                { alert ->
                    onAlertReceived("ReceiveDonationAlert", alert)
                },
                DonationAlert::class.java
            )

            on(
                "ReceiveGoalAlert",
                { alert ->
                    onAlertReceived("ReceiveGoalAlert", alert)
                },
                GoalAlert::class.java
            )

            on(
                "ReceivePromotionAlert",
                { alert ->
                    onAlertReceived("ReceivePromotionAlert", alert)
                },
                PromotionAlert::class.java
            )

            on(
                "GoalProgressUpdated",
                { progress ->
                    onAlertReceived("GoalProgressUpdated", progress)
                },
                GoalProgress::class.java
            )

            on(
                "GoalCompleted",
                { progress ->
                    onAlertReceived("GoalCompleted", progress)
                },
                GoalProgress::class.java
            )

            on(
                "GoalReset",
                { reset ->
                    onAlertReceived("GoalReset", reset)
                },
                GoalReset::class.java
            )

            on(
                "JoinedGroup",
                { response ->
                    onAlertReceived("JoinedGroup", response)
                },
                JoinedGroupResponse::class.java
            )

            on(
                "AlertAcknowledged",
                { alertId ->
                    onAlertReceived("AlertAcknowledged", alertId)
                },
                Long::class.java
            )

            on(
                "PromotionAcknowledged",
                { promotionId ->
                    onAlertReceived("PromotionAcknowledged", promotionId)
                },
                Long::class.java
            )
        }
    }

    actual fun connect() {
        if (hubConnection?.connectionState == HubConnectionState.CONNECTED) {
            return
        }

        try {
            hubConnection?.start()?.subscribe(
                { Log.d(TAG, "Connected") },
                { error -> Log.e(TAG, "Connection failed", error) }
            )
        } catch (e: Exception) {
            Log.e(TAG, "Connect error", e)
        }
    }

    actual fun disconnect() {
        if (hubConnection?.connectionState != HubConnectionState.CONNECTED) {
            return
        }

        try {
            hubConnection?.stop()?.blockingAwait()
            Log.d(TAG, "Disconnected")
        } catch (e: Exception) {
            Log.e(TAG, "Disconnect error", e)
        }
    }

    actual fun isConnected(): Boolean {
        return hubConnection?.connectionState == HubConnectionState.CONNECTED
    }

    actual fun joinStreamerGroup(streamerId: String) {
        if (!isConnected()) return

        try {
            hubConnection?.invoke("JoinStreamerGroup", streamerId)
        } catch (e: Exception) {
            Log.e(TAG, "Join group error", e)
        }
    }

    actual fun leaveStreamerGroup(streamerId: String) {
        if (!isConnected()) return

        try {
            hubConnection?.invoke("LeaveStreamerGroup", streamerId)
        } catch (e: Exception) {
            Log.e(TAG, "Leave group error", e)
        }
    }

    actual fun acknowledgeAlert(alertId: Long) {
        if (!isConnected()) return

        try {
            hubConnection?.invoke("AcknowledgeAlert", alertId)
        } catch (e: Exception) {
            Log.e(TAG, "Acknowledge alert error", e)
        }
    }

    actual fun alertFinished(alertId: Long) {
        if (!isConnected()) return

        try {
            hubConnection?.invoke("AlertFinished", alertId)
        } catch (e: Exception) {
            Log.e(TAG, "Alert finished error", e)
        }
    }

    actual fun acknowledgePromotion(promotionRequestId: Long) {
        if (!isConnected()) return

        try {
            hubConnection?.invoke("AcknowledgePromotion", promotionRequestId)
        } catch (e: Exception) {
            Log.e(TAG, "Acknowledge promotion error", e)
        }
    }

    actual fun promotionFinished(promotionRequestId: Long) {
        if (!isConnected()) return

        try {
            hubConnection?.invoke("PromotionFinished", promotionRequestId)
        } catch (e: Exception) {
            Log.e(TAG, "Promotion finished error", e)
        }
    }
}
