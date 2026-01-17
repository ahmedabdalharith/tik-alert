package apps.projectegy.tikalert.ui.screens.storage

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StoragePlansViewModel
import apps.projectegy.tikalert.ui.viewmodels.StorageOrderViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoragePlansScreen(
    navController: NavController,
    viewModel: StoragePlansViewModel = koinViewModel()
) {
    val plansState by viewModel.plansState.collectAsState()
    val storageInfoState by viewModel.storageInfoState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Storage Plans") }) }) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when (val state = storageInfoState) {
                is UiState.Success -> {
                    item {
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Current Storage", style = MaterialTheme.typography.titleLarge)
                                Spacer(Modifier.height(8.dp))
                                LinearProgressIndicator(
                                    progress = (state.data.usedStorageMB / state.data.boughtStorageMB).toFloat(),
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Spacer(Modifier.height(4.dp))
                                Text("${state.data.usagePercentage} GB / ${state.data.boughtStorageMB} GB")
                            }
                        }
                    }
                }
                else -> {}
            }

            item { Text("Available Plans", style = MaterialTheme.typography.titleLarge) }

            when (val state = plansState) {
                is UiState.Loading -> item { CircularProgressIndicator() }
                is UiState.Error -> item { Text(state.message, color = MaterialTheme.colorScheme.error) }
                is UiState.Success -> {
                    items(state.data) { plan ->
                        Card(
                            modifier = Modifier.fillMaxWidth().clickable { /* Purchase */ }
                        ) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(plan.name, style = MaterialTheme.typography.titleMedium)
                                plan.description?.let { Text(it) }
                                Text("${plan.storageSizeGB} GB")
                                Text("${plan.currency} ${plan.price} / ${plan.durationDays} days")
                                Button(onClick = { /* Purchase */ }) {
                                    Text("Purchase")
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
fun StorageOrdersScreen(
    navController: NavController,
    viewModel: StorageOrderViewModel = koinViewModel()
) {
    val ordersState by viewModel.ordersState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Storage Orders") }) }) { padding ->
        when (val state = ordersState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize().padding(padding)) { CircularProgressIndicator() }
            is UiState.Error -> Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
                Text(state.message, color = MaterialTheme.colorScheme.error)
            }
            is UiState.Success -> {
                LazyColumn(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.data) { order ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Order #${order.id}")
                                Text("Plan: ${order.planId}")
                                Text("Status: ${order.status}")
                                Text("Total: ${order.currency} ${order.total}")
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}
