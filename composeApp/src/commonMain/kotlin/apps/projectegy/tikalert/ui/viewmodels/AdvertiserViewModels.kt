package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.data.settings.SettingsManager
import apps.projectegy.tikalert.repository.AdvertiserRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for Advertiser Authentication
 */
class AdvertiserAuthViewModel(
    private val repository: AdvertiserRepository,
    private val settingsManager: SettingsManager
) : ViewModel() {

    private val _registerState = MutableStateFlow<UiState<AdvertiserAuthResponse>>(UiState.Idle)
    val registerState: StateFlow<UiState<AdvertiserAuthResponse>> = _registerState.asStateFlow()

    private val _loginState = MutableStateFlow<UiState<AdvertiserAuthResponse>>(UiState.Idle)
    val loginState: StateFlow<UiState<AdvertiserAuthResponse>> = _loginState.asStateFlow()

    fun register(
        displayName: String,
        email: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
        description: String? = null
    ) {
        viewModelScope.launch {
            _registerState.value = UiState.Loading

            val request = AdvertiserRegisterRequest(
                displayName = displayName,
                email = email,
                phoneNumber = phoneNumber,
                password = password,
                confirmPassword = confirmPassword,
                description = description
            )

            repository.register(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        // Save token
                        settingsManager.saveAdvertiserToken(response.data.token)
                        settingsManager.saveAdvertiserId(response.data.advertiser.id)
                        _registerState.value = UiState.Success(response.data)
                    } else {
                        _registerState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Registration failed"
                        )
                    }
                },
                onFailure = { error ->
                    _registerState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun login(emailOrPhone: String, password: String) {
        viewModelScope.launch {
            _loginState.value = UiState.Loading

            val request = AdvertiserLoginRequest(
                emailOrPhone = emailOrPhone,
                password = password
            )

            repository.login(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        // Save token
                        settingsManager.saveAdvertiserToken(response.data.token)
                        settingsManager.saveAdvertiserId(response.data.advertiser.id)
                        _loginState.value = UiState.Success(response.data)
                    } else {
                        _loginState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Login failed"
                        )
                    }
                },
                onFailure = { error ->
                    _loginState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun resetRegisterState() {
        _registerState.value = UiState.Idle
    }

    fun resetLoginState() {
        _loginState.value = UiState.Idle
    }
}

/**
 * ViewModel for Advertiser Dashboard
 */
class AdvertiserDashboardViewModel(
    private val repository: AdvertiserRepository
) : ViewModel() {

    private val _dashboardState = MutableStateFlow<UiState<AdvertiserDashboardDto>>(UiState.Idle)
    val dashboardState: StateFlow<UiState<AdvertiserDashboardDto>> = _dashboardState.asStateFlow()

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        viewModelScope.launch {
            _dashboardState.value = UiState.Loading

            repository.getDashboard().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _dashboardState.value = UiState.Success(response.data)
                    } else {
                        _dashboardState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load dashboard"
                        )
                    }
                },
                onFailure = { error ->
                    _dashboardState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}

/**
 * ViewModel for Advertiser Profile
 */
class AdvertiserProfileViewModel(
    private val repository: AdvertiserRepository
) : ViewModel() {

    private val _profileState = MutableStateFlow<UiState<AdvertiserDto>>(UiState.Idle)
    val profileState: StateFlow<UiState<AdvertiserDto>> = _profileState.asStateFlow()

    private val _updateState = MutableStateFlow<UiState<AdvertiserDto>>(UiState.Idle)
    val updateState: StateFlow<UiState<AdvertiserDto>> = _updateState.asStateFlow()

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            _profileState.value = UiState.Loading

            repository.getProfile().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _profileState.value = UiState.Success(response.data)
                    } else {
                        _profileState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load profile"
                        )
                    }
                },
                onFailure = { error ->
                    _profileState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun updateProfile(
        displayName: String,
        description: String?,
        withdrawalPhoneNumber: String?,
        preferredWithdrawalMethod: WithdrawalMethod?
    ) {
        viewModelScope.launch {
            _updateState.value = UiState.Loading

            val request = UpdateAdvertiserProfileRequest(
                displayName = displayName,
                description = description,
                withdrawalPhoneNumber = withdrawalPhoneNumber,
                preferredWithdrawalMethod = preferredWithdrawalMethod
            )

            repository.updateProfile(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _updateState.value = UiState.Success(response.data)
                        _profileState.value = UiState.Success(response.data)
                    } else {
                        _updateState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Update failed"
                        )
                    }
                },
                onFailure = { error ->
                    _updateState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}

/**
 * ViewModel for Advertiser Videos
 */
class AdvertiserVideoViewModel(
    private val repository: AdvertiserRepository
) : ViewModel() {

    private val _videosState = MutableStateFlow<UiState<AdvertiserVideosResponse>>(UiState.Idle)
    val videosState: StateFlow<UiState<AdvertiserVideosResponse>> = _videosState.asStateFlow()

    fun loadVideos(
        categoryId: Long? = null,
        isApproved: Boolean? = null,
        search: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) {
        viewModelScope.launch {
            _videosState.value = UiState.Loading

            repository.getVideos(categoryId, isApproved, search, page, pageSize).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _videosState.value = UiState.Success(response.data)
                    } else {
                        _videosState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load videos"
                        )
                    }
                },
                onFailure = { error ->
                    _videosState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}

/**
 * ViewModel for Advertiser Wallet
 */
class AdvertiserWalletViewModel(
    private val repository: AdvertiserRepository
) : ViewModel() {

    private val _transactionsState = MutableStateFlow<UiState<AdvertiserWalletTransactionsResponse>>(UiState.Idle)
    val transactionsState: StateFlow<UiState<AdvertiserWalletTransactionsResponse>> = _transactionsState.asStateFlow()

    fun loadTransactions(
        type: AdvertiserWalletTransactionType? = null,
        fromDate: String? = null,
        toDate: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) {
        viewModelScope.launch {
            _transactionsState.value = UiState.Loading

            repository.getWalletTransactions(type, fromDate, toDate, page, pageSize).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _transactionsState.value = UiState.Success(response.data)
                    } else {
                        _transactionsState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load transactions"
                        )
                    }
                },
                onFailure = { error ->
                    _transactionsState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }
}
