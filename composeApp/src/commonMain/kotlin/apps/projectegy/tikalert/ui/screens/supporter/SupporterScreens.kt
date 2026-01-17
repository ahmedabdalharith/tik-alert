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
import apps.projectegy.tikalert.ui.viewmodels.SupporterWalletViewModel
import apps.projectegy.tikalert.ui.viewmodels.SupporterStatsViewModel
import apps.projectegy.tikalert.ui.viewmodels.SupporterProfileViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupporterHomeScreen(
    navController: NavController,
    statsViewModel: SupporterStatsViewModel = koinViewModel()
) {
    val statsState by statsViewModel.statsState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Home") }) }) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text("My Statistics", style = MaterialTheme.typography.headlineMedium)
            }

            when (val state = statsState) {
                is UiState.Loading -> item { CircularProgressIndicator() }
                is UiState.Error -> item { Text(state.message, color = MaterialTheme.colorScheme.error) }
                is UiState.Success -> {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                StatRow("Total Supported", "$${state.data.totalAmountSupported}")
                                StatRow("Support Count", "${state.data.totalSupportCount}")
                                StatRow("Streamers Supported", "${state.data.uniqueStreamersSupported}")
                                StatRow("Wallet Balance", "$${state.data.walletBalance}")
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
fun SupporterWalletScreen(
    navController: NavController,
    viewModel: SupporterWalletViewModel = koinViewModel()
) {
    val walletBalanceState by viewModel.balanceState.collectAsState()
    val transactionsState by viewModel.transactionsState.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Wallet") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { /* Navigate to charge wallet */ }) {
                Text("+")
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            when (val state = walletBalanceState) {
                is UiState.Success -> {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(24.dp)) {
                            Text("Balance", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "${state.data.currency} ${state.data.balance}",
                                style = MaterialTheme.typography.headlineLarge
                            )
                        }
                    }
                }
                else -> {}
            }

            Spacer(Modifier.height(16.dp))
            Text("Transactions", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(8.dp))

            when (val state = transactionsState) {
                is UiState.Loading -> CircularProgressIndicator()
                is UiState.Success -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(state.data.transactions) { transaction ->
                            Card(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    Modifier.fillMaxWidth().padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(transaction.typeText)
                                        Text(transaction.description, style = MaterialTheme.typography.bodySmall)
                                    }
                                    Text("${transaction.amount}")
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
fun SupporterProfileScreen(
    navController: NavController,
    viewModel: SupporterProfileViewModel = koinViewModel()
) {
    val profileState by viewModel.profileState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Profile") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when (val state = profileState) {
                is UiState.Loading -> CircularProgressIndicator()
                is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
                is UiState.Success -> {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text(state.data.fullName, style = MaterialTheme.typography.headlineMedium)
                        state.data.email?.let { Text("Email: $it") }
                        state.data.phoneNumber?.let { Text("Phone: $it") }
                        Text("Wallet: $${state.data.walletBalance}")
                    }
                }
                else -> {}
            }
        }
    }
}

@Composable
private fun StatRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label)
        Text(value, style = MaterialTheme.typography.titleMedium)
    }
}
