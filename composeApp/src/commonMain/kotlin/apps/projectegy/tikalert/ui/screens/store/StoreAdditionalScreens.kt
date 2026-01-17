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
import apps.projectegy.tikalert.ui.viewmodels.StoreCatalogViewModel
import org.koin.compose.viewmodel.koinViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreVideoDetailScreen(
    navController: NavController,
    videoId: Long
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Video Details") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Store Video ID: $videoId")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreCheckoutScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Checkout") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("Checkout", style = MaterialTheme.typography.headlineMedium)
                Button(onClick = { /* Process checkout */ }, modifier = Modifier.fillMaxWidth()) {
                    Text("Complete Purchase")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoreOrderDetailScreen(
    navController: NavController,
    orderId: Long
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Order #$orderId") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Order details for Order #$orderId")
        }
    }
}
