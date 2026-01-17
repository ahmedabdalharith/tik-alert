package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.settings.SettingsManager
import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.repository.TikAlertRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for Streamer Authentication
 * Handles registration, login, OTP verification, and password management
 */
class StreamerAuthViewModel(
    private val repository: TikAlertRepository,
    private val settingsManager: SettingsManager
) : ViewModel() {

    // ==================== State Flows ====================

    private val _registerState = MutableStateFlow<UiState<StreamerAuthResponse>>(UiState.Idle)
    val registerState: StateFlow<UiState<StreamerAuthResponse>> = _registerState.asStateFlow()

    private val _loginState = MutableStateFlow<UiState<StreamerAuthResponse>>(UiState.Idle)
    val loginState: StateFlow<UiState<StreamerAuthResponse>> = _loginState.asStateFlow()

    private val _otpVerificationState = MutableStateFlow<UiState<StreamerAuthResponse>>(UiState.Idle)
    val otpVerificationState: StateFlow<UiState<StreamerAuthResponse>> = _otpVerificationState.asStateFlow()

    private val _resendOtpState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val resendOtpState: StateFlow<UiState<Unit>> = _resendOtpState.asStateFlow()

    private val _forgotPasswordState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val forgotPasswordState: StateFlow<UiState<Unit>> = _forgotPasswordState.asStateFlow()

    private val _resetPasswordState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val resetPasswordState: StateFlow<UiState<Unit>> = _resetPasswordState.asStateFlow()

    private val _kycStatusState = MutableStateFlow<UiState<VerificationStatusDto>>(UiState.Idle)
    val kycStatusState: StateFlow<UiState<VerificationStatusDto>> = _kycStatusState.asStateFlow()

    private val _accessStatusState = MutableStateFlow<UiState<AccessStatusDto>>(UiState.Idle)
    val accessStatusState: StateFlow<UiState<AccessStatusDto>> = _accessStatusState.asStateFlow()

    // Current User ID for OTP operations
    private var currentStreamerId: String? = null

    // ==================== Public Methods ====================

    /**
     * Register a new streamer
     */
    fun registerStreamer(request: StreamerRegisterRequest) {
        viewModelScope.launch {
            _registerState.value = UiState.Loading

            repository.registerStreamer(request)
                .onSuccess { response ->
                    currentStreamerId = response.user.id

                    // Check if email or phone needs verification
                    if (!response.user.isEmailVerified || !response.user.isPhoneVerified) {
                        // Verification required, don't save auth yet
                        _registerState.value = UiState.Success(response)
                    } else {
                        // No verification required, save auth and complete registration
                        saveAuthData(response)
                        _registerState.value = UiState.Success(response)
                    }
                }
                .onFailure { error ->
                    _registerState.value = UiState.Error(
                        message = error.message ?: "Registration failed",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Login streamer
     */
    fun loginStreamer(request: StreamerLoginRequest) {
        viewModelScope.launch {
            _loginState.value = UiState.Loading

            repository.loginStreamer(request)
                .onSuccess { response ->
                    currentStreamerId = response.user.id

                    // Check verification status
                    if (!response.user.isEmailVerified || !response.user.isPhoneVerified) {
                        // Verification required, save auth but notify user
                        saveAuthData(response)
                        _loginState.value = UiState.Success(response)
                    } else {
                        // Fully verified, save auth and complete login
                        saveAuthData(response)
                        _loginState.value = UiState.Success(response)
                    }
                }
                .onFailure { error ->
                    _loginState.value = UiState.Error(
                        message = error.message ?: "Login failed",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Verify OTP code after registration or login
     */
    fun verifyOtp(code: String) {
        val streamerId = currentStreamerId
        if (streamerId == null) {
            _otpVerificationState.value = UiState.Error("Streamer ID not found")
            return
        }

        viewModelScope.launch {
            _otpVerificationState.value = UiState.Loading

            val request = VerifyOtpRequest(code = code)

            repository.verifyStreamerOtp(streamerId, request)
                .onSuccess { response ->
                    // OTP verified successfully, save auth data
                    saveAuthData(response)
                    _otpVerificationState.value = UiState.Success(response)
                }
                .onFailure { error ->
                    _otpVerificationState.value = UiState.Error(
                        message = error.message ?: "OTP verification failed",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Resend OTP code
     */
    fun resendOtp() {
        val streamerId = currentStreamerId
        if (streamerId == null) {
            _resendOtpState.value = UiState.Error("Streamer ID not found")
            return
        }

        viewModelScope.launch {
            _resendOtpState.value = UiState.Loading

            repository.resendStreamerOtp(streamerId)
                .onSuccess {
                    _resendOtpState.value = UiState.Success(Unit)
                }
                .onFailure { error ->
                    _resendOtpState.value = UiState.Error(
                        message = error.message ?: "Failed to resend OTP",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Request password reset
     */
    fun forgotPassword(request: ForgotPasswordRequest) {
        viewModelScope.launch {
            _forgotPasswordState.value = UiState.Loading

            repository.forgotPassword(request)
                .onSuccess {
                    _forgotPasswordState.value = UiState.Success(Unit)
                }
                .onFailure { error ->
                    _forgotPasswordState.value = UiState.Error(
                        message = error.message ?: "Failed to request password reset",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Reset password with code
     */
    fun resetPassword(request: ResetPasswordRequest) {
        viewModelScope.launch {
            _resetPasswordState.value = UiState.Loading

            repository.resetPassword(request)
                .onSuccess {
                    _resetPasswordState.value = UiState.Success(Unit)
                }
                .onFailure { error ->
                    _resetPasswordState.value = UiState.Error(
                        message = error.message ?: "Failed to reset password",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Get KYC status
     */
    fun getKycStatus(streamerId: String) {
        viewModelScope.launch {
            _kycStatusState.value = UiState.Loading

            repository.getStreamerKycStatus(streamerId)
                .onSuccess { status ->
                    _kycStatusState.value = UiState.Success(status)
                }
                .onFailure { error ->
                    _kycStatusState.value = UiState.Error(
                        message = error.message ?: "Failed to get KYC status",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Get access status
     */
    fun getAccessStatus(streamerId: String) {
        viewModelScope.launch {
            _accessStatusState.value = UiState.Loading

            repository.getStreamerAccessStatus(streamerId)
                .onSuccess { status ->
                    _accessStatusState.value = UiState.Success(status)
                }
                .onFailure { error ->
                    _accessStatusState.value = UiState.Error(
                        message = error.message ?: "Failed to get access status",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Logout streamer
     */
    fun logout() {
        viewModelScope.launch {
            // Clear settings
            settingsManager.clearAuthData()

            // Clear current streamer ID
            currentStreamerId = null

            // Reset all states
            _loginState.value = UiState.Idle
            _registerState.value = UiState.Idle
            _otpVerificationState.value = UiState.Idle
        }
    }

    /**
     * Check if user is authenticated
     */
    fun isAuthenticated(): Boolean {
        return settingsManager.isLoggedIn() &&
                settingsManager.getAuthToken() != null &&
                settingsManager.isStreamer()
    }

    // ==================== State Reset Methods ====================

    fun resetRegisterState() {
        _registerState.value = UiState.Idle
    }

    fun resetLoginState() {
        _loginState.value = UiState.Idle
    }

    fun resetOtpState() {
        _otpVerificationState.value = UiState.Idle
    }

    fun resetResendOtpState() {
        _resendOtpState.value = UiState.Idle
    }

    fun resetForgotPasswordState() {
        _forgotPasswordState.value = UiState.Idle
    }

    fun resetResetPasswordState() {
        _resetPasswordState.value = UiState.Idle
    }

    // ==================== Private Helper Methods ====================

    /**
     * Save authentication data to settings
     */
    private fun saveAuthData(response: StreamerAuthResponse) {
        settingsManager.saveAuthData(
            userId = response.user.id,
            userType = "streamer",
            token = response.token,
            refreshToken = response.refreshToken,
            username = response.user.username,
            fullName = response.user.displayName,
            email = response.user.email,
            phone = response.user.phoneNumber,
            isVerified = response.user.isEmailVerified && response.user.isPhoneVerified,
            requiresOtp = !response.user.isEmailVerified || !response.user.isPhoneVerified,
            requiresKyc = response.user.kycStatus == KycStatus.NOT_STARTED.value ||
                    response.user.kycStatus == KycStatus.REQUIRES_UPDATE.value
        )
    }
}