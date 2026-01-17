package apps.projectegy.tikalert.ui.screens.store

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StoreOrderViewModel
import apps.projectegy.tikalert.ui.viewmodels.OwnedVideosViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreOrdersScreen(
    navController: NavController,
    viewModel: StoreOrderViewModel = koinViewModel()
) {
    val ordersState by viewModel.ordersState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadOrders()
    }

    Scaffold(topBar = { TopAppBar(title = { Text("My Orders") }) }) { padding ->
        when (val state = ordersState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.data.orders) { order ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text("Order #${order.id}", style = MaterialTheme.typography.titleMedium)
                                Text("Status: ${order.status}")
                                Text("Items: ${order.items.size}")
                                Text("Total: ${order.currency} ${order.total}")
                                order.targetStreamerName?.let { Text("For: @$it") }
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
fun OwnedVideosScreen(
    navController: NavController,
    viewModel: OwnedVideosViewModel = koinViewModel()
) {
    val ownedVideosState by viewModel.ownedVideosState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("My Videos") }) }) { padding ->
        when (val state = ownedVideosState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.data) { video ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                Modifier.fillMaxWidth().padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(video.videoName, style = MaterialTheme.typography.titleMedium)
                                    Text(
                                        if (video.isActive) "Active" else "Inactive",
                                        color = if (video.isActive) MaterialTheme.colorScheme.primary
                                                else MaterialTheme.colorScheme.outline
                                    )
                                }
                                Switch(
                                    checked = video.isActive,
                                    onCheckedChange = { viewModel.toggleVideoActive(video.id) }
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
fun GiftAlertQueueScreen(
    navController: NavController,
    viewModel: OwnedVideosViewModel = koinViewModel()
) {
    val giftAlertsState by viewModel.giftAlertsState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadGiftAlertQueue()
    }

    Scaffold(topBar = { TopAppBar(title = { Text("Gift Alert Queue") }) }) { padding ->
        when (val state = giftAlertsState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                    Text("Queue: ${state.data.totalCount} pending", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(16.dp))

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(state.data.alerts) { alert ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(alert.videoName, style = MaterialTheme.typography.titleMedium)
                                    Text("From: ${alert.supporterName}")
                                    alert.giftMessage?.let { Text("Message: $it") }
                                    Button(onClick = { viewModel.markGiftAlertAsPlayed(alert.id) }) {
                                        Text("Mark as Played")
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
