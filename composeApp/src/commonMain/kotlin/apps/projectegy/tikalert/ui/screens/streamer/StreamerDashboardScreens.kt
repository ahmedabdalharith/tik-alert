package apps.projectegy.tikalert.ui.screens.streamer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.VideoOverlayManager
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StreamerDashboardViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerProfileViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerNotificationViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerWalletViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerWithdrawalViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerDashboardScreen(
    navController: NavController,
    viewModel: StreamerDashboardViewModel = koinViewModel()
) {
    val dashboardState by viewModel.statsState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Dashboard") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            when (val state = dashboardState) {
                is UiState.Loading -> CircularProgressIndicator()
                is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
                is UiState.Success -> {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("Welcome!", style = MaterialTheme.typography.headlineMedium)
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Your Stats", style = MaterialTheme.typography.titleMedium)
                                Text("Total Earnings: $${state.data.totalAmountLast30Days}")
                                Text("Wallet Balance: $${state.data.totalAlertsLast30Days}")
                            }
                        }
                    }
                }
                else -> {}
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerProfileScreen(
    navController: NavController,
    viewModel: StreamerProfileViewModel = koinViewModel()
) {
    val profileState by viewModel.profileState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Profile") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            when (val state = profileState) {
                is UiState.Loading -> CircularProgressIndicator()
                is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
                is UiState.Success -> {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(state.data.displayName, style = MaterialTheme.typography.headlineMedium)
                        Text("@${state.data.username}")
                        state.data.email?.let { Text("Email: $it") }
                        state.data.phoneNumber?.let { Text("Phone: $it") }
                        state.data.description?.let { Text("Bio: $it") }
                    }
                }
                else -> {}
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerVideoUploadScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Upload Video") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Video upload functionality")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerVideoDetailScreen(navController: NavController, videoId: Int) {
    Scaffold(topBar = { TopAppBar(title = { Text("Video Details") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Video ID: $videoId")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerAlertConfigScreen(navController: NavController, alertId: Long) {
    Scaffold(topBar = { TopAppBar(title = { Text("Alert Configuration") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Configure Alert ID: $alertId")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerAlertCreateScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Create Alert") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Create new alert configuration")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerGoalConfigScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Goal Configuration") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Configure streaming goals")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerWithdrawalScreen(
    navController: NavController,
    viewModel: StreamerWithdrawalViewModel = koinViewModel()
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Withdrawal") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Request withdrawal")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerNotificationsScreen(
    navController: NavController,
    viewModel: StreamerNotificationViewModel = koinViewModel()
) {
    val notificationsState by viewModel.notificationsState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Notifications") }) }) { padding ->
        when (val state = notificationsState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.data) { notification ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(notification.title, style = MaterialTheme.typography.titleMedium)
                                Text(notification.message)
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerSettingsScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Streamer Settings") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Streamer-specific settings")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerLastSupporterWidgetScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Last Supporter Widget") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Configure last supporter widget display")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerAlertDisplayScreen(
    navController: NavController,
    streamerId: String,
    videoOverlayManager: VideoOverlayManager
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Alert Display") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Alert display for streamer: $streamerId")
        }
    }
}
