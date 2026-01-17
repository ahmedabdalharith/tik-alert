package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.repository.PromotionRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for Guest Promotion Request
 */
class GuestPromotionViewModel(
    private val repository: PromotionRepository
) : ViewModel() {

    private val _otpState = MutableStateFlow<UiState<GuestOtpResponse>>(UiState.Idle)
    val otpState: StateFlow<UiState<GuestOtpResponse>> = _otpState.asStateFlow()

    private val _settingsState = MutableStateFlow<UiState<PromotionSettingsDto>>(UiState.Idle)
    val settingsState: StateFlow<UiState<PromotionSettingsDto>> = _settingsState.asStateFlow()

    private val _liveStreamersState = MutableStateFlow<UiState<List<LiveStreamerDto>>>(UiState.Idle)
    val liveStreamersState: StateFlow<UiState<List<LiveStreamerDto>>> = _liveStreamersState.asStateFlow()

    private val _createRequestState = MutableStateFlow<UiState<PromotionRequestDto>>(UiState.Idle)
    val createRequestState: StateFlow<UiState<PromotionRequestDto>> = _createRequestState.asStateFlow()

    init {
        loadSettings()
        loadLiveStreamers()
    }

    fun sendOtp(phoneNumber: String) {
        viewModelScope.launch {
            _otpState.value = UiState.Loading

            val request = SendGuestOtpRequest(phoneNumber = phoneNumber)

            repository.sendGuestOtp(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _otpState.value = UiState.Success(response.data)
                    } else {
                        _otpState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to send OTP"
                        )
                    }
                },
                onFailure = { error ->
                    _otpState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun verifyOtp(phoneNumber: String, code: String) {
        viewModelScope.launch {
            _otpState.value = UiState.Loading

            val request = VerifyGuestOtpRequest(phoneNumber = phoneNumber, code = code)

            repository.verifyGuestOtp(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _otpState.value = UiState.Success(response.data)
                    } else {
                        _otpState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Invalid OTP"
                        )
                    }
                },
                onFailure = { error ->
                    _otpState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun loadSettings() {
        viewModelScope.launch {
            _settingsState.value = UiState.Loading

            repository.getPromotionSettings().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _settingsState.value = UiState.Success(response.data)
                    } else {
                        _settingsState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load settings"
                        )
                    }
                },
                onFailure = { error ->
                    _settingsState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun loadLiveStreamers() {
        viewModelScope.launch {
            _liveStreamersState.value = UiState.Loading

            repository.getLiveStreamers().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _liveStreamersState.value = UiState.Success(response.data)
                    } else {
                        _liveStreamersState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load streamers"
                        )
                    }
                },
                onFailure = { error ->
                    _liveStreamersState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun createPromotionRequest(
        streamerId: String,
        phoneNumber: String,
        title: String,
        description: String,
        promotionText: String,
        durationSeconds: Int,
        couponCode: String? = null
    ) {
        viewModelScope.launch {
            _createRequestState.value = UiState.Loading

            val request = CreatePromotionRequestDto(
                streamerId = streamerId,
                phoneNumber = phoneNumber,
                title = title,
                description = description,
                promotionText = promotionText,
                durationSeconds = durationSeconds,
                couponCode = couponCode
            )

            repository.createPromotionRequest(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _createRequestState.value = UiState.Success(response.data)
                    } else {
                        _createRequestState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to create request"
                        )
                    }
                },
                onFailure = { error ->
                    _createRequestState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}

/**
 * ViewModel for Promotion Payment
 */
class PromotionPaymentViewModel(
    private val repository: PromotionRepository
) : ViewModel() {

    private val _paymentState = MutableStateFlow<UiState<PromotionPaymentResponse>>(UiState.Idle)
    val paymentState: StateFlow<UiState<PromotionPaymentResponse>> = _paymentState.asStateFlow()

    fun payWithWallet(promotionId: Long) {
        viewModelScope.launch {
            _paymentState.value = UiState.Loading

            repository.payWithWallet(promotionId).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _paymentState.value = UiState.Success(response.data)
                    } else {
                        _paymentState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Payment failed"
                        )
                    }
                },
                onFailure = { error ->
                    _paymentState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun payWithFawaterak(promotionId: Long) {
        viewModelScope.launch {
            _paymentState.value = UiState.Loading

            repository.payWithFawaterak(promotionId).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _paymentState.value = UiState.Success(response.data)
                    } else {
                        _paymentState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Payment failed"
                        )
                    }
                },
                onFailure = { error ->
                    _paymentState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun resetPaymentState() {
        _paymentState.value = UiState.Idle
    }
}

/**
 * ViewModel for Streamer Promotion Management
 */
class StreamerPromotionViewModel(
    private val repository: PromotionRepository
) : ViewModel() {

    private val _pendingPromotionsState = MutableStateFlow<UiState<List<PromotionRequestDto>>>(UiState.Idle)
    val pendingPromotionsState: StateFlow<UiState<List<PromotionRequestDto>>> = _pendingPromotionsState.asStateFlow()

    private val _allPromotionsState = MutableStateFlow<UiState<List<PromotionRequestDto>>>(UiState.Idle)
    val allPromotionsState: StateFlow<UiState<List<PromotionRequestDto>>> = _allPromotionsState.asStateFlow()

    private val _activePromotionState = MutableStateFlow<UiState<ActivePromotionDto?>>(UiState.Idle)
    val activePromotionState: StateFlow<UiState<ActivePromotionDto?>> = _activePromotionState.asStateFlow()

    private val _statisticsState = MutableStateFlow<UiState<PromotionStatisticsDto>>(UiState.Idle)
    val statisticsState: StateFlow<UiState<PromotionStatisticsDto>> = _statisticsState.asStateFlow()

    init {
        loadPendingPromotions()
        loadStatistics()
    }

    fun loadPendingPromotions() {
        viewModelScope.launch {
            _pendingPromotionsState.value = UiState.Loading

            repository.getPendingPromotions().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _pendingPromotionsState.value = UiState.Success(response.data)
                    } else {
                        _pendingPromotionsState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load promotions"
                        )
                    }
                },
                onFailure = { error ->
                    _pendingPromotionsState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun loadAllPromotions() {
        viewModelScope.launch {
            _allPromotionsState.value = UiState.Loading

            repository.getStreamerPromotionRequests().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _allPromotionsState.value = UiState.Success(response.data)
                    } else {
                        _allPromotionsState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load promotions"
                        )
                    }
                },
                onFailure = { error ->
                    _allPromotionsState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun approvePromotion(promotionId: Long, scheduledTime: String? = null, notes: String? = null) {
        viewModelScope.launch {
            val request = ApprovePromotionRequestDto(
                scheduledTime = scheduledTime,
                notes = notes
            )

            repository.approvePromotionRequest(promotionId, request).fold(
                onSuccess = {
                    loadPendingPromotions()
                    loadStatistics()
                },
                onFailure = { }
            )
        }
    }

    fun rejectPromotion(promotionId: Long, reason: String) {
        viewModelScope.launch {
            val request = RejectPromotionRequestDto(reason = reason)

            repository.rejectPromotionRequest(promotionId, request).fold(
                onSuccess = {
                    loadPendingPromotions()
                },
                onFailure = { }
            )
        }
    }

    fun loadActivePromotion() {
        viewModelScope.launch {
            _activePromotionState.value = UiState.Loading

            repository.getActivePromotion().fold(
                onSuccess = { response ->
                    if (response.isSuccess) {
                        _activePromotionState.value = UiState.Success(response.data)
                    } else {
                        _activePromotionState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load active promotion"
                        )
                    }
                },
                onFailure = { error ->
                    _activePromotionState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun markPromotionAsDisplayed(promotionId: Long) {
        viewModelScope.launch {
            repository.markPromotionAsDisplayed(promotionId).fold(
                onSuccess = {
                    loadActivePromotion()
                },
                onFailure = { }
            )
        }
    }

    fun loadStatistics() {
        viewModelScope.launch {
            _statisticsState.value = UiState.Loading

            repository.getPromotionStatistics().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _statisticsState.value = UiState.Success(response.data)
                    } else {
                        _statisticsState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load statistics"
                        )
                    }
                },
                onFailure = { error ->
                    _statisticsState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}
