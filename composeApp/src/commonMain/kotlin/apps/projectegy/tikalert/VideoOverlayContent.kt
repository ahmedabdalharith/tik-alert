package apps.projectegy.tikalert

import androidx.compose.runtime.Composable

@Composable
expect fun VideoOverlayContent(
    onClose: () -> Unit,
    onVideoEnd: () -> Unit,
    videoResourceId: String,
    isFullscreen: Boolean
)