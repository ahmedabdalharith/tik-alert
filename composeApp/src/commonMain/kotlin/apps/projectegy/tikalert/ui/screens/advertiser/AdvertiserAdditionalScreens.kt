package apps.projectegy.tikalert.ui.screens.advertiser

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvertiserVideoDetailScreen(
    navController: NavController,
    videoId: Long
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Video Details") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Video ID: $videoId")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvertiserWithdrawalScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Withdrawal") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Request withdrawal from advertiser earnings")
        }
    }
}
