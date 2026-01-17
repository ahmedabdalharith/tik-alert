package apps.projectegy.tikalert.ui.screens.public

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.PublicHomeViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerSearchViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PublicHomeScreen(
    navController: NavController,
    viewModel: PublicHomeViewModel = koinViewModel()
) {
    val heroState by viewModel.heroState.collectAsState()
    val featuredStreamersState by viewModel.featuredStreamersState.collectAsState()
    val announcementsState by viewModel.announcementsState.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Hero Section
        when (val state = heroState) {
            is UiState.Success -> {
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(state.data.title, style = MaterialTheme.typography.headlineLarge)
                            state.data.subtitle?.let { Text(it, style = MaterialTheme.typography.titleMedium) }
                            state.data.description?.let { Text(it) }
                        }
                    }
                }
            }
            else -> {}
        }

        // Announcements
        when (val state = announcementsState) {
            is UiState.Success -> {
                if (state.data.isNotEmpty()) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Announcements", style = MaterialTheme.typography.titleLarge)
                            state.data.forEach { announcement ->
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = when (announcement.type) {
                                        apps.projectegy.tikalert.data.models.AnnouncementType.WARNING -> 
                                            CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                                        else -> CardDefaults.cardColors()
                                    }
                                ) {
                                    Column(Modifier.padding(16.dp)) {
                                        Text(announcement.title, style = MaterialTheme.typography.titleMedium)
                                        Text(announcement.content)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            else -> {}
        }

        // Featured Streamers
        when (val state = featuredStreamersState) {
            is UiState.Success -> {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Featured Streamers", style = MaterialTheme.typography.titleLarge)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(state.data) { streamer ->
                                Card(
                                    modifier = Modifier.width(200.dp).clickable { }
                                ) {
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
                }
            }
            else -> {}
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerSearchScreen(
    navController: NavController,
    viewModel: StreamerSearchViewModel = koinViewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    val searchState by viewModel.searchState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Search Streamers") })
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                    viewModel.search(it)
                },
                label = { Text("Search...") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            when (val state = searchState) {
                is UiState.Loading -> CircularProgressIndicator()
                is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
                is UiState.Success -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(state.data) { streamer ->
                            Card(modifier = Modifier.fillMaxWidth().clickable { }) {
                                Row(Modifier.padding(16.dp)) {
                                    Column {
                                        Text(streamer.displayName, style = MaterialTheme.typography.titleMedium)
                                        Text("@${streamer.username}")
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
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Leaderboard") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Leaderboard - Top Supporters and Streamers rankings")
        }
    }
}
