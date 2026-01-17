package apps.projectegy.tikalert

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext

actual class VideoOverlayManager(private val context: Context) {

    actual fun hasOverlayPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            Settings.canDrawOverlays(context)
        } else {
            true
        }
    }

    actual fun requestOverlayPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:${context.packageName}")
            )
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        }
    }

    actual fun startService() {
        if (!hasOverlayPermission()) {
            return // Don't start if no permission
        }
        val intent = Intent(context, VideoOverlayService::class.java)
        startServiceCompat(intent)
    }

    actual fun stopService() {
        val intent = Intent(context, VideoOverlayService::class.java)
        context.stopService(intent)
    }

    actual fun scheduleVideoDisplay(intervalMs: Long, isFullscreen: Boolean) {
        if (!hasOverlayPermission()) {
            return // Don't start if no permission
        }
        val intent = Intent(context, VideoOverlayService::class.java).apply {
            putExtra("INTERVAL", intervalMs)
            putExtra("IS_FULLSCREEN", isFullscreen)
        }
        startServiceCompat(intent)
    }

    private fun startServiceCompat(intent: Intent) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(intent)
        } else {
            context.startService(intent)
        }
    }
}

@Composable
actual fun rememberVideoOverlayManager(): VideoOverlayManager {
    val context = LocalContext.current
    return remember { VideoOverlayManager(context) }
}