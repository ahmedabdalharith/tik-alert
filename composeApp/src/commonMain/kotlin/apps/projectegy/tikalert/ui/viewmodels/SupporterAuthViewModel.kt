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
 * ViewModel for Supporter Authentication
 * Handles registration, login, OTP verification, and password management
 */
class SupporterAuthViewModel(
    private val repository: TikAlertRepository,
    private val settingsManager: SettingsManager
) : ViewModel() {

    // ==================== State Flows ====================

    private val _registerState = MutableStateFlow<UiState<SupporterAuthResponse>>(UiState.Idle)
    val registerState: StateFlow<UiState<SupporterAuthResponse>> = _registerState.asStateFlow()

    private val _loginState = MutableStateFlow<UiState<SupporterAuthResponse>>(UiState.Idle)
    val loginState: StateFlow<UiState<SupporterAuthResponse>> = _loginState.asStateFlow()

    private val _otpVerificationState = MutableStateFlow<UiState<SupporterAuthResponse>>(UiState.Idle)
    val otpVerificationState: StateFlow<UiState<SupporterAuthResponse>> = _otpVerificationState.asStateFlow()

    private val _resendOtpState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val resendOtpState: StateFlow<UiState<Unit>> = _resendOtpState.asStateFlow()

    private val _changePasswordState = MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val changePasswordState: StateFlow<UiState<Unit>> = _changePasswordState.asStateFlow()

    // Current Supporter ID for OTP operations
    private var currentSupporterId: String? = null

    // ==================== Public Methods ====================

    /**
     * Register a new supporter
     */
    fun registerSupporter(request: SupporterRegisterRequest) {
        viewModelScope.launch {
            _registerState.value = UiState.Loading

            repository.registerSupporter(request)
                .onSuccess { response ->
                    currentSupporterId = response.supporterId

                    if (response.requiresOtp) {
                        // OTP required, don't save auth yet
                        _registerState.value = UiState.Success(response)
                    } else {
                        // No OTP required, save auth and complete registration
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
     * Login supporter
     */
    fun loginSupporter(request: SupporterLoginRequest) {
        viewModelScope.launch {
            _loginState.value = UiState.Loading

            repository.loginSupporter(request)
                .onSuccess { response ->
                    currentSupporterId = response.supporterId

                    if (response.requiresOtp) {
                        // OTP required, don't save auth yet
                        _loginState.value = UiState.Success(response)
                    } else {
                        // No OTP required, save auth and complete login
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
        val supporterId = currentSupporterId
        if (supporterId == null) {
            _otpVerificationState.value = UiState.Error("Supporter ID not found")
            return
        }

        viewModelScope.launch {
            _otpVerificationState.value = UiState.Loading

            repository.verifySupporterOtp(supporterId, code)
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
        val supporterId = currentSupporterId
        if (supporterId == null) {
            _resendOtpState.value = UiState.Error("Supporter ID not found")
            return
        }

        viewModelScope.launch {
            _resendOtpState.value = UiState.Loading

            repository.resendSupporterOtp(supporterId)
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
     * Change password
     */
    fun changePassword(request: ChangeSupporterPasswordRequest) {
        val supporterId = settingsManager.getUserId()
        if (supporterId == null) {
            _changePasswordState.value = UiState.Error("User not logged in")
            return
        }

        viewModelScope.launch {
            _changePasswordState.value = UiState.Loading

            repository.changeSupporterPassword(supporterId, request)
                .onSuccess {
                    _changePasswordState.value = UiState.Success(Unit)
                }
                .onFailure { error ->
                    _changePasswordState.value = UiState.Error(
                        message = error.message ?: "Failed to change password",
                        throwable = error
                    )
                }
        }
    }

    /**
     * Logout supporter
     */
    fun logout() {
        viewModelScope.launch {
            // Clear settings
            settingsManager.clearAuthData()

            // Clear current supporter ID
            currentSupporterId = null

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
                settingsManager.isSupporter()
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

    fun resetChangePasswordState() {
        _changePasswordState.value = UiState.Idle
    }

    // ==================== Private Helper Methods ====================

    /**
     * Save authentication data to settings
     */
    private fun saveAuthData(response: SupporterAuthResponse) {
        settingsManager.saveAuthData(
            userId = response.supporterId,
            userType = "supporter",
            token = response.token,
            refreshToken = response.refreshToken,
            username = null, // Supporters don't have usernames
            fullName = response.fullName,
            email = response.email,
            phone = response.phoneNumber,
            isVerified = response.isVerified,
            requiresOtp = response.requiresOtp,
            requiresKyc = false // Supporters don't need KYC
        )
    }
}