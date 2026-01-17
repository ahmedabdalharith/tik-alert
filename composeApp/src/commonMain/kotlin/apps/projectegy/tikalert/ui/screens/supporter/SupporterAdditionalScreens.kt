package apps.projectegy.tikalert.ui.screens.supporter

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupporterWalletChargeScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Charge Wallet") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Select Amount", style = MaterialTheme.typography.titleLarge)

            listOf(10, 25, 50, 100).forEach { amount ->
                Button(
                    onClick = { /* Checkout */ },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("$$amount")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupporterHistoryScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Support History") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Your support history will appear here")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupporterFavoritesScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Favorite Streamers") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Your favorite streamers will appear here")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupporterSearchScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Search Streamers") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search...") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(16.dp))
            Text("Search results will appear here")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StreamerPublicProfileScreen(
    navController: NavController,
    username: String
) {
    Scaffold(topBar = { TopAppBar(title = { Text("@$username") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Text("@$username", style = MaterialTheme.typography.headlineMedium)
                Button(onClick = { /* Support this streamer */ }, modifier = Modifier.fillMaxWidth()) {
                    Text("Support")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportStreamerScreen(
    navController: NavController,
    streamerId: String
) {
    var amount by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Support Streamer") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = amount,
                onValueChange = { amount = it },
                label = { Text("Amount") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                label = { Text("Message (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Button(onClick = { /* Process support */ }, modifier = Modifier.fillMaxWidth()) {
                Text("Send Support")
            }
        }
    }
}
