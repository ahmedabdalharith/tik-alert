package apps.projectegy.tikalert.ui.screens.advertiser

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.AdvertiserDashboardViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AdvertiserDashboardScreen(
    navController: NavController,
    viewModel: AdvertiserDashboardViewModel = koinViewModel()
) {
    val dashboardState by viewModel.dashboardState.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Advertiser Dashboard",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        when (val state = dashboardState) {
            is UiState.Loading -> item { CircularProgressIndicator() }
            is UiState.Error -> item { Text(state.message, color = MaterialTheme.colorScheme.error) }
            is UiState.Success -> {
                val data = state.data
                
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Videos", style = MaterialTheme.typography.titleMedium)
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                StatItem("Total", data.totalVideos.toString())
                                StatItem("Approved", data.approvedVideos.toString())
                                StatItem("Pending", data.pendingVideos.toString())
                                StatItem("Rejected", data.rejectedVideos.toString())
                            }
                        }
                    }
                }

                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Statistics", style = MaterialTheme.typography.titleMedium)
                            StatRow("Total Views", data.totalViews.toString())
                            StatRow("Total Earnings", "$${data.totalEarnings}")
                            StatRow("Wallet Balance", "$${data.walletBalance}")
                        }
                    }
                }

                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Monthly Earnings", style = MaterialTheme.typography.titleMedium)
                            StatRow("This Month", "$${data.thisMonthEarnings}")
                            StatRow("Last Month", "$${data.lastMonthEarnings}")
                        }
                    }
                }
            }
            else -> {}
        }
    }
}

@Composable
private fun StatItem(label: String, value: String) {
    Column {
        Text(value, style = MaterialTheme.typography.headlineSmall)
        Text(label, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label)
        Text(value, style = MaterialTheme.typography.titleMedium)
    }
}
