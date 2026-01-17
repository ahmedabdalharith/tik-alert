package apps.projectegy.tikalert

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import apps.projectegy.tikalert.ui.navigation.Screen
import apps.projectegy.tikalert.ui.navigation.TikAlertNavigation
import apps.projectegy.tikalert.ui.theme.TikAlertTheme
import apps.projectegy.tikalert.ui.viewmodels.SettingsViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(
    videoOverlayManager: VideoOverlayManager,
    settingsViewModel: SettingsViewModel = koinViewModel()
) {
    val navController = rememberNavController()
    val startDestination = remember { mutableStateOf(Screen.Login) }

    TikAlertTheme {
        TikAlertNavigation(
            videoOverlayManager = videoOverlayManager,
            navController = navController,
            startDestination = if (settingsViewModel.isAuthenticated()) Screen.Home else startDestination.value
        )
    }


}