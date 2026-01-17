package apps.projectegy.tikalert

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.interop.UIKitView
import kotlinx.cinterop.ExperimentalForeignApi
import platform.AVFoundation.AVPlayer
import platform.AVFoundation.AVPlayerItemDidPlayToEndTimeNotification
import platform.AVFoundation.currentItem
import platform.AVFoundation.play
import platform.AVKit.AVPlayerViewController

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun VideoOverlayContent(
    onClose: () -> Unit,
    onVideoEnd: () -> Unit,
    videoResourceId: String
) {
    // Detect orientation (simplified for iOS)
    val isLandscape = false // You can add proper orientation detection

    VideoOverlayUI(
        onClose = onClose,
        onVideoEnd = onVideoEnd,
        videoResourceId = videoResourceId,
        isLandscape = isLandscape
    ) {
        UIKitView(
            factory = {
                val playerViewController = AVPlayerViewController()
                val bundle = platform.Foundation.NSBundle.mainBundle
                val videoURL = bundle.URLForResource(videoResourceId, "mp4")

                videoURL?.let { url ->
                    val player = AVPlayer(uRL = url)
                    playerViewController.player = player
                    playerViewController.showsPlaybackControls = false

                    // Auto-play
                    player.play()

                    // Listen for video end
                    platform.Foundation.NSNotificationCenter.defaultCenter.addObserverForName(
                        name = AVPlayerItemDidPlayToEndTimeNotification,
                        `object` = player.currentItem,
                        queue = null
                    ) { _ ->
                        onVideoEnd()
                    }
                }

                playerViewController.view
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}
