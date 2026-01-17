package apps.projectegy.tikalert

import androidx.compose.runtime.Composable

expect class VideoOverlayManager {
    fun hasOverlayPermission(): Boolean
    fun requestOverlayPermission()
    fun startService()
    fun stopService()
    fun scheduleVideoDisplay(intervalMs: Long, isFullscreen: Boolean)
}

@Composable
expect fun rememberVideoOverlayManager(): VideoOverlayManager