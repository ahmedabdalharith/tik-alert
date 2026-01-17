package apps.projectegy.tikalert

import android.content.res.Configuration
import android.util.Log
import android.view.TextureView
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer

@Composable
actual fun VideoOverlayContent(
    onClose: () -> Unit,
    onVideoEnd: () -> Unit,
    videoResourceId: String,
    isFullscreen: Boolean
) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    var player by remember { mutableStateOf<ExoPlayer?>(null) }

    DisposableEffect(Unit) {
        onDispose {
            player?.release()
            player = null
            Log.d("VideoOverlay", "ExoPlayer released")
        }
    }

    VideoOverlayUI(
        onClose = onClose,
        onVideoEnd = onVideoEnd,
        videoResourceId = videoResourceId,
        isLandscape = isLandscape,
        isFullscreen = isFullscreen
    ) {
        AndroidView(
            factory = { context ->
                // Create TextureView with transparency support
                val textureView = TextureView(context).apply {
                    // CRITICAL: Set to false to support transparency
                    isOpaque = false
                }

                // Create ExoPlayer
                val exoPlayer = ExoPlayer.Builder(context).build()
                player = exoPlayer

                // Attach TextureView to player
                exoPlayer.setVideoTextureView(textureView)

                // Load video from assets
                val mediaItem = MediaItem.fromUri(
                    "asset:///video_alpha.webm".toUri()
                )

                exoPlayer.setMediaItem(mediaItem)
                exoPlayer.repeatMode = Player.REPEAT_MODE_OFF
                exoPlayer.prepare()
                exoPlayer.play()

                // Listen for playback completion
                exoPlayer.addListener(object : Player.Listener {
                    override fun onPlaybackStateChanged(state: Int) {
                        if (state == Player.STATE_ENDED) {
                            Log.d("VideoOverlay", "Video playback ended")
                            onClose()
                        }
                    }
                })

                textureView
            },
            modifier = if (isFullscreen) {
                Modifier.fillMaxSize()
            } else {
                Modifier.fillMaxWidth()
            }
        )
    }
}