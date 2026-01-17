package apps.projectegy.tikalert.ui.screens.advertiser

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.*
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvertiserProfileScreen(
    navController: NavController,
    viewModel: AdvertiserProfileViewModel = koinViewModel()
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
                        state.data.email?.let { Text("Email: $it") }
                        state.data.phoneNumber?.let { Text("Phone: $it") }
                        state.data.description?.let { Text("Bio: $it") }
                        Text("Wallet: $${state.data.walletBalance}")
                    }
                }
                else -> {}
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvertiserVideosScreen(
    navController: NavController,
    viewModel: AdvertiserVideoViewModel = koinViewModel()
) {
    val videosState by viewModel.videosState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadVideos()
    }

    Scaffold(topBar = { TopAppBar(title = { Text("My Videos") }) }) { padding ->
        when (val state = videosState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.data.videos) { video ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(video.title, style = MaterialTheme.typography.titleMedium)
                                Text("Category: ${video.categoryName ?: "N/A"}")
                                Text(
                                    video.approvalStatus,
                                    color = when {
                                        video.isApproved == true -> MaterialTheme.colorScheme.primary
                                        else -> MaterialTheme.colorScheme.outline
                                    }
                                )
                                Text("Views: ${video.viewCount}")
                                Text("Earnings: $${video.earnings}")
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
fun AdvertiserWalletScreen(
    navController: NavController,
    viewModel: AdvertiserWalletViewModel = koinViewModel()
) {
    val transactionsState by viewModel.transactionsState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadTransactions()
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Wallet & Transactions") }) }) { padding ->
        when (val state = transactionsState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(24.dp)) {
                                Text("Total Balance")
                                Text("$${state.data.currentBalance}", style = MaterialTheme.typography.headlineLarge)
                            }
                        }
                    }

                    item { Text("Transactions", style = MaterialTheme.typography.titleLarge) }

                    items(state.data.transactions) { transaction ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(transaction.type.name)
                                    Text(transaction.description, style = MaterialTheme.typography.bodySmall)
                                }
                                Text("$${transaction.amount}")
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}
