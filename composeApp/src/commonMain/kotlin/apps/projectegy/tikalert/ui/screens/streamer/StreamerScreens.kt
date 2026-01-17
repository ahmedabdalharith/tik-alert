package apps.projectegy.tikalert.ui.screens.streamer

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StreamerVideoViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerVideosScreen(
    navController: NavController,
    viewModel: StreamerVideoViewModel = koinViewModel()
) {
    val videosState by viewModel.videosState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getVideos()
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("My Videos") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Navigate to upload */ }) {
                Text("+")
            }
        }
    ) { padding ->
        when (val state = videosState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) {
                CircularProgressIndicator()
            }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.data) { video ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(12.dp)) {
                                Text(video.name, style = MaterialTheme.typography.titleSmall)
                                Text(
                                    if (video.isActive) "Active" else "Inactive",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (video.isActive) MaterialTheme.colorScheme.primary 
                                           else MaterialTheme.colorScheme.outline
                                )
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
fun StreamerAlertsScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Alert Configurations") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Alerts management screen - Configure your alert settings here")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerGoalsScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Goals") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Goals screen - Set and track your streaming goals")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerWalletScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Wallet") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Wallet screen - View your balance and transactions")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerPromotionsScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Promotions") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Promotions screen - Manage promotion requests")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerStorageScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Storage") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Storage screen - Manage your storage plans")
        }
    }
}
