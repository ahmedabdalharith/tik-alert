package apps.projectegy.tikalert.data.settings

import com.russhwolf.settings.PreferencesSettings
import com.russhwolf.settings.Settings
import java.util.prefs.Preferences

actual fun createSettings(): Settings {
    val preferences = Preferences.userRoot().node("apps.projectegy.PremierShare")
    return PreferencesSettings(preferences)
}