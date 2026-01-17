package apps.projectegy.tikalert

import platform.Foundation.NSTimer
import kotlinx.cinterop.ExperimentalForeignApi
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

actual class VideoOverlayManager {
    private var timer: NSTimer? = null

    actual fun startService() {
        // iOS doesn't have background services like Android
        // Use background tasks or notifications instead
    }

    actual fun stopService() {
        timer?.invalidate()
        timer = null
    }

    @OptIn(ExperimentalForeignApi::class)
    actual fun scheduleVideoDisplay(intervalMs: Long) {
        val intervalSeconds = intervalMs / 1000.0
        timer = NSTimer.scheduledTimerWithTimeInterval(
            interval = intervalSeconds,
            repeats = true
        ) { timer ->
            // Show video overlay
            showVideoOverlay()
        }
    }

    private fun showVideoOverlay() {
        // Logic to show video overlay on iOS
        // This will be implemented later
    }
}

@Composable
actual fun rememberVideoOverlayManager(): VideoOverlayManager {
    return remember { VideoOverlayManager() }
}