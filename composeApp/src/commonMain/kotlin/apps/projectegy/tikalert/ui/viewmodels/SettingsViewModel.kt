package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.settings.SettingsManager
import apps.projectegy.tikalert.repository.TikAlertRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for app settings and preferences
 * Handles theme, language, notifications, and other app-wide settings
 */
class SettingsViewModel(
    private val settingsManager: SettingsManager
) : ViewModel() {

    // ==================== Theme Settings ====================

    private val _themeMode = MutableStateFlow(settingsManager.getThemeMode())
    val themeMode: StateFlow<String> = _themeMode.asStateFlow()

    /**
     * Set theme mode (light, dark, system)
     */
    fun setThemeMode(mode: String) {
        viewModelScope.launch {
            settingsManager.setThemeMode(mode)
            _themeMode.value = mode
        }
    }

    // ==================== Language Settings ====================

    private val _language = MutableStateFlow(settingsManager.getLanguage())
    val language: StateFlow<String> = _language.asStateFlow()

    /**
     * Set app language
     */
    fun setLanguage(language: String) {
        viewModelScope.launch {
            settingsManager.setLanguage(language)
            _language.value = language
        }
    }

    // ==================== Notification Settings ====================

    private val _notificationsEnabled = MutableStateFlow(settingsManager.isNotificationsEnabled())
    val notificationsEnabled: StateFlow<Boolean> = _notificationsEnabled.asStateFlow()

    /**
     * Toggle notifications on/off
     */
    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsManager.setNotificationsEnabled(enabled)
            _notificationsEnabled.value = enabled
        }
    }

    // ==================== Sound Settings ====================

    private val _soundEnabled = MutableStateFlow(settingsManager.isSoundEnabled())
    val soundEnabled: StateFlow<Boolean> = _soundEnabled.asStateFlow()

    /**
     * Toggle sound on/off
     */
    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsManager.setSoundEnabled(enabled)
            _soundEnabled.value = enabled
        }
    }

    // ==================== User Info ====================

    private val _userType = MutableStateFlow(settingsManager.getUserType())
    val userType: StateFlow<String?> = _userType.asStateFlow()

    private val _username = MutableStateFlow(settingsManager.getUsername())
    val username: StateFlow<String?> = _username.asStateFlow()

    private val _fullName = MutableStateFlow(settingsManager.getFullName())
    val fullName: StateFlow<String?> = _fullName.asStateFlow()

    private val _email = MutableStateFlow(settingsManager.getEmail())
    val email: StateFlow<String?> = _email.asStateFlow()

    /**
     * Refresh user info from settings
     */
    fun refreshUserInfo() {
        _userType.value = settingsManager.getUserType()
        _username.value = settingsManager.getUsername()
        _fullName.value = settingsManager.getFullName()
        _email.value = settingsManager.getEmail()
    }

    // ==================== Authentication Status ====================

    /**
     * Check if user is authenticated
     */
    fun isAuthenticated(): Boolean {
        return settingsManager.isLoggedIn() && settingsManager.getAuthToken() != null
    }

    /**
     * Check if user is a streamer
     */
    fun isStreamer(): Boolean {
        return settingsManager.isStreamer()
    }

    /**
     * Check if user is a supporter
     */
    fun isSupporter(): Boolean {
        return settingsManager.isSupporter()
    }

    // ==================== Logout ====================

    /**
     * Logout and clear all user data
     */
    fun logout() {
        viewModelScope.launch {
            settingsManager.clearAuthData()
            refreshUserInfo()
        }
    }

    // ==================== App Info ====================

    /**
     * Get app version (to be implemented)
     */
    fun getAppVersion(): String {
        return "1.0.0" // TODO: Get from build config
    }

    /**
     * Clear all app data (including settings)
     */
    fun clearAllData() {
        viewModelScope.launch {
            settingsManager.clearAll()
            refreshAllSettings()
        }
    }

    /**
     * Refresh all settings from storage
     */
    private fun refreshAllSettings() {
        _themeMode.value = settingsManager.getThemeMode()
        _language.value = settingsManager.getLanguage()
        _notificationsEnabled.value = settingsManager.isNotificationsEnabled()
        _soundEnabled.value = settingsManager.isSoundEnabled()
        refreshUserInfo()
    }
}