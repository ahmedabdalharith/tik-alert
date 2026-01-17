package apps.projectegy.tikalert.ui.screens.promotion

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.PromotionPaymentViewModel
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PromotionPaymentScreen(
    navController: NavController,
    requestId: Long,
    viewModel: PromotionPaymentViewModel = koinViewModel()
) {
    Scaffold(topBar = { TopAppBar(title = { Text("Payment") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Complete Payment", style = MaterialTheme.typography.headlineMedium)
            Text("Promotion Request #$requestId")

            Button(
                onClick = { viewModel.payWithWallet(requestId) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Pay with Wallet")
            }

            Button(
                onClick = { viewModel.payWithFawaterak(requestId) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Pay with Fawaterak")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyPromotionRequestsScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("My Promotion Requests") }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Your promotion requests will appear here")
        }
    }
}
