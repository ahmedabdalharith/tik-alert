package apps.projectegy.tikalert.data.settings

import android.content.Context
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings

private lateinit var appContext: Context

fun initializeAppContext(context: Context) {
    appContext = context.applicationContext
}

actual fun createSettings(): Settings {
    if (!::appContext.isInitialized) {
        throw IllegalStateException(
            "App context not initialized. Call initializeAppContext() in Application.onCreate()"
        )
    }

    val sharedPreferences = appContext.getSharedPreferences(
        "premier_share_prefs",
        Context.MODE_PRIVATE
    )

    return SharedPreferencesSettings(sharedPreferences)
}