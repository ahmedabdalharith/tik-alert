package apps.projectegy.tikalert.ui.screens.public

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.PublicHomeViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeaturedStreamersScreen(
    navController: NavController,
    viewModel: PublicHomeViewModel = koinViewModel()
) {
    val featuredState by viewModel.featuredStreamersState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Featured Streamers") }) }) { padding ->
        when (val state = featuredState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.data) { streamer ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(streamer.displayName, style = MaterialTheme.typography.titleMedium)
                                Text("@${streamer.username}")
                                if (streamer.isLive) {
                                    Text("🔴 LIVE", color = MaterialTheme.colorScheme.error)
                                }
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
fun AnnouncementsScreen(
    navController: NavController,
    viewModel: PublicHomeViewModel = koinViewModel()
) {
    val announcementsState by viewModel.announcementsState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Announcements") }) }) { padding ->
        when (val state = announcementsState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.data) { announcement ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(announcement.title, style = MaterialTheme.typography.titleMedium)
                                Text(announcement.content)
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}
