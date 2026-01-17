package apps.projectegy.tikalert.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush

private val AppDarkColorScheme = darkColorScheme(
    primary = colorPrimary,
    onPrimary = colorOnPrimary,

    primaryContainer = colorPrimaryContainer,
    onPrimaryContainer = colorOnPrimary,

    background = colorBackground,
    onBackground = colorOnBackground,

    surface = colorSurface,
    onSurface = colorOnSurface,

    error = colorError,
    onError = colorOnError,

    outline = colorOutline
)
@Composable
fun GradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        colorPrimaryContainer,
                        colorBackground
                    )
                )
            )
    ) {
        content()
    }
}

@Composable
fun TikAlertTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = AppDarkColorScheme,
        typography = Typography,
        content = content
    )
}
