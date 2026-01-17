package apps.projectegy.tikalert.data.settings

import apps.projectegy.tikalert.utils.Constants
import com.russhwolf.settings.Settings
import com.russhwolf.settings.set
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * SettingsManager - Manages application settings with reactive StateFlow support
 *
 * Features:
 * - Reactive state management with StateFlow
 * - Type-safe settings access
 * - Automatic persistence
 * - Multi-platform support
 */
class SettingsManager(private val settings: Settings) {

    // ==================== Authentication State ====================

    private val _token = MutableStateFlow(getAuthToken())
    val token: StateFlow<String?> = _token.asStateFlow()

    private val _refreshToken = MutableStateFlow(getRefreshToken())
    val refreshToken: StateFlow<String?> = _refreshToken.asStateFlow()

    private val _userId = MutableStateFlow(getUserId())
    val userId: StateFlow<String?> = _userId.asStateFlow()

    private val _userType = MutableStateFlow(getUserType())
    val userType: StateFlow<String?> = _userType.asStateFlow()

    private val _username = MutableStateFlow(getUsername())
    val username: StateFlow<String?> = _username.asStateFlow()

    private val _fullName = MutableStateFlow(getFullName())
    val fullName: StateFlow<String?> = _fullName.asStateFlow()

    private val _email = MutableStateFlow(getEmail())
    val email: StateFlow<String?> = _email.asStateFlow()

    private val _isLoggedIn = MutableStateFlow(isLoggedIn())
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn.asStateFlow()

    // ==================== App Preferences State ====================

    private val _themeMode = MutableStateFlow(getThemeMode())
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    private val _language = MutableStateFlow(getLanguage())
    val language: StateFlow<String> = _language.asStateFlow()

    private val _notificationsEnabled = MutableStateFlow(isNotificationsEnabled())
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()

    private val _soundEnabled = MutableStateFlow(isSoundEnabled())
    val soundEnabled: StateFlow<Boolean> = _soundEnabled.asStateFlow()

    // ==================== Authentication Methods ====================

    /**
     * Save authentication data
     */
    fun saveAuthData(
        userId: String,
        userType: String,
        token: String,
        refreshToken: String?,
        username: String? = null,
        fullName: String,
        email: String? = null,
        phone: String? = null,
        isVerified: Boolean = false,
        requiresOtp: Boolean = false,
        requiresKyc: Boolean = false
    ) {
        settings[Constants.StorageKeys.USER_ID] = userId
        settings[Constants.StorageKeys.USER_TYPE] = userType
        settings[Constants.StorageKeys.AUTH_TOKEN] = token
        settings[Constants.StorageKeys.REFRESH_TOKEN] = refreshToken
        settings[Constants.StorageKeys.FULL_NAME] = fullName
        settings[Constants.StorageKeys.IS_VERIFIED] = isVerified
        settings[Constants.StorageKeys.IS_LOGGED_IN] = true


        username?.let { settings[Constants.StorageKeys.USERNAME] = it }
        email?.let { settings[Constants.StorageKeys.EMAIL] = it }
        phone?.let { settings[Constants.StorageKeys.PHONE] = it }

        // Update state flows
        _userId.value = userId
        _userType.value = userType
        _token.value = token
        _refreshToken.value = refreshToken
        _username.value = username
        _fullName.value = fullName
        _email.value = email
        _isLoggedIn.value = true
    }

    /**
     * Update authentication token
     */
    fun updateAuthToken(token: String, refreshToken: String? = null) {
        settings[Constants.StorageKeys.AUTH_TOKEN] = token
        _token.value = token

        refreshToken?.let {
            settings[Constants.StorageKeys.REFRESH_TOKEN] = it
            _refreshToken.value = it
        }
    }
    fun saveAdvertiserId(advertiserId: String) {
        settings[Constants.StorageKeys.ADVERTISER_ID] = advertiserId
        _userId.value = advertiserId
    }
    fun saveAdvertiserToken(token: String) {
        settings[Constants.StorageKeys.ADVERTISER_TOKEN] = token
        _token.value = token
    }

    /**
     * Get authentication token
     */
    fun getAuthToken(): String? =
        settings.getStringOrNull(Constants.StorageKeys.AUTH_TOKEN)

    /**
     * Get refresh token
     */
    private fun getRefreshToken(): String? =
        settings.getStringOrNull(Constants.StorageKeys.REFRESH_TOKEN)

    /**
     * Get user ID
     */
    fun getUserId(): String? =
        settings.getStringOrNull(Constants.StorageKeys.USER_ID)

    /**
     * Get user type (streamer or supporter)
     */
    fun getUserType(): String? =
        settings.getStringOrNull(Constants.StorageKeys.USER_TYPE)

    /**
     * Check if user is logged in
     */
    fun isLoggedIn(): Boolean =
        settings.getBoolean(Constants.StorageKeys.IS_LOGGED_IN, false)



    /**
     * Check if user is a streamer
     */
    fun isStreamer(): Boolean = getUserType() == "streamer"

    /**
     * Check if user is a supporter
     */
    fun isSupporter(): Boolean = getUserType() == "supporter"

    /**
     * Clear all authentication data (logout)
     */
    fun clearAuthData() {
        settings.remove(Constants.StorageKeys.USER_ID)
        settings.remove(Constants.StorageKeys.USER_TYPE)
        settings.remove(Constants.StorageKeys.AUTH_TOKEN)
        settings.remove(Constants.StorageKeys.REFRESH_TOKEN)
        settings.remove(Constants.StorageKeys.USERNAME)
        settings.remove(Constants.StorageKeys.FULL_NAME)
        settings.remove(Constants.StorageKeys.EMAIL)
        settings.remove(Constants.StorageKeys.PHONE)
        settings.remove(Constants.StorageKeys.AVATAR_URL)
        settings.remove(Constants.StorageKeys.IS_VERIFIED)
        settings[Constants.StorageKeys.IS_LOGGED_IN] = false

        // Update state flows
        _userId.value = null
        _userType.value = null
        _token.value = null
        _refreshToken.value = null
        _username.value = null
        _fullName.value = null
        _email.value = null
        _isLoggedIn.value = false
    }

    // ==================== User Profile Methods ====================

    /**
     * Update user profile information
     */
    fun updateUserProfile(
        username: String? = null,
        fullName: String? = null,
        email: String? = null,
        phone: String? = null,
        avatarUrl: String? = null
    ) {
        username?.let {
            settings[Constants.StorageKeys.USERNAME] = it
            _username.value = it
        }
        fullName?.let {
            settings[Constants.StorageKeys.FULL_NAME] = it
            _fullName.value = it
        }
        email?.let {
            settings[Constants.StorageKeys.EMAIL] = it
            _email.value = it
        }
        phone?.let {
            settings[Constants.StorageKeys.PHONE] = it
        }
        avatarUrl?.let {
            settings[Constants.StorageKeys.AVATAR_URL] = it
        }
    }

    /**
     * Get username
     */
    fun getUsername(): String? =
        settings.getStringOrNull(Constants.StorageKeys.USERNAME)

    /**
     * Get full name
     */
    fun getFullName(): String? =
        settings.getStringOrNull(Constants.StorageKeys.FULL_NAME)

    /**
     * Get email
     */
    fun getEmail(): String? =
        settings.getStringOrNull(Constants.StorageKeys.EMAIL)

    /**
     * Get phone number
     */
    fun getPhone(): String? =
        settings.getStringOrNull(Constants.StorageKeys.PHONE)

    /**
     * Get avatar URL
     */
    fun getAvatarUrl(): String? =
        settings.getStringOrNull(Constants.StorageKeys.AVATAR_URL)

    // ==================== App Preferences Methods ====================

    /**
     * Set theme mode
     */
    fun setThemeMode(mode: String) {
        settings[Constants.StorageKeys.THEME_MODE] = mode
        _themeMode.value = mode
    }

    /**
     * Get theme mode
     */
    fun getThemeMode(): String =
        settings.getString(Constants.StorageKeys.THEME_MODE, Constants.Defaults.THEME_MODE)

    /**
     * Set language
     */
    fun setLanguage(language: String) {
        settings[Constants.StorageKeys.LANGUAGE] = language
        _language.value = language
    }

    /**
     * Get language
     */
    fun getLanguage(): String =
        settings.getString(Constants.StorageKeys.LANGUAGE, Constants.Defaults.LANGUAGE)

    /**
     * Set notifications enabled
     */
    fun setNotificationsEnabled(enabled: Boolean) {
        settings[Constants.StorageKeys.NOTIFICATIONS_ENABLED] = enabled
        _notificationsEnabled.value = enabled
    }

    /**
     * Check if notifications are enabled
     */
    fun isNotificationsEnabled(): Boolean =
        settings.getBoolean(Constants.StorageKeys.NOTIFICATIONS_ENABLED, true)

    /**
     * Set sound enabled
     */
    fun setSoundEnabled(enabled: Boolean) {
        settings[Constants.StorageKeys.SOUND_ENABLED] = enabled
        _soundEnabled.value = enabled
    }

    /**
     * Check if sound is enabled
     */
    fun isSoundEnabled(): Boolean =
        settings.getBoolean(Constants.StorageKeys.SOUND_ENABLED, true)

    // ==================== Onboarding Methods ====================

    /**
     * Mark onboarding as completed
     */
    fun setOnboardingCompleted(completed: Boolean = true) {
        settings[Constants.StorageKeys.ONBOARDING_COMPLETED] = completed
    }

    /**
     * Check if onboarding is completed
     */
    fun isOnboardingCompleted(): Boolean =
        settings.getBoolean(Constants.StorageKeys.ONBOARDING_COMPLETED, false)

    /**
     * Check if this is first launch
     */
    fun isFirstLaunch(): Boolean {
        val isFirst = settings.getBoolean(Constants.StorageKeys.FIRST_LAUNCH, true)
        if (isFirst) {
            settings[Constants.StorageKeys.FIRST_LAUNCH] = false
        }
        return isFirst
    }

    // ==================== Cache Methods ====================

    /**
     * Update wallet balance cache
     */
    fun updateWalletBalance(balance: Double) {
        settings.putDouble(Constants.StorageKeys.WALLET_BALANCE, balance)
    }

    /**
     * Get cached wallet balance
     */
    fun getWalletBalance(): Double =
        settings.getDouble(Constants.StorageKeys.WALLET_BALANCE, 0.0)


    /**
     * Get last sync time
     */
    fun getLastSyncTime(): Long =
        settings.getLong(Constants.StorageKeys.LAST_SYNC_TIME, 0L)

    // ==================== Helper Methods ====================

    /**
     * Clear all settings
     */
    fun clearAll() {
        settings.clear()

        // Reset state flows to defaults
        _userId.value = null
        _userType.value = null
        _token.value = null
        _refreshToken.value = null
        _username.value = null
        _fullName.value = null
        _email.value = null
        _isLoggedIn.value = false
        _themeMode.value = Constants.Defaults.THEME_MODE
        _language.value = Constants.Defaults.LANGUAGE
        _notificationsEnabled.value = true
        _soundEnabled.value = true
    }

    /**
     * Get all stored keys (for debugging)
     */
    fun getAllKeys(): Set<String> = settings.keys

    /**
     * Check if a key exists
     */
    fun hasKey(key: String): Boolean = settings.hasKey(key)
}

/**
 * Extension functions for Settings
 */
private fun Settings.getStringOrNull(key: String): String? {
    return if (hasKey(key)) getString(key, "") else null
}

private fun Settings.getDouble(key: String, defaultValue: Double): Double {
    return getDoubleOrNull(key) ?: defaultValue
}

private fun Settings.putDouble(key: String, value: Double) {
    putString(key, value.toString())
}

private fun Settings.getDoubleOrNull(key: String): Double? {
    return getStringOrNull(key)?.toDoubleOrNull()
}

private fun Settings.getLong(key: String, defaultValue: Long): Long {
    return getLongOrNull(key) ?: defaultValue
}

private fun Settings.putLong(key: String, value: Long) {
    putString(key, value.toString())
}

private fun Settings.getLongOrNull(key: String): Long? {
    return getStringOrNull(key)?.toLongOrNull()
}