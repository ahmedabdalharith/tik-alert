package apps.projectegy.tikalert.ui.screens.promotion

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.GuestPromotionViewModel
import apps.projectegy.tikalert.ui.viewmodels.StreamerPromotionViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PromotionRequestScreen(
    navController: NavController,
    viewModel: GuestPromotionViewModel = koinViewModel()
) {
    var phoneNumber by remember { mutableStateOf("") }
    var otpCode by remember { mutableStateOf("") }
    var showOtpField by remember { mutableStateOf(false) }

    val otpState by viewModel.otpState.collectAsState()
    val liveStreamersState by viewModel.liveStreamersState.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Request Promotion", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        if (!showOtpField) {
            Button(
                onClick = {
                    viewModel.sendOtp(phoneNumber)
                    showOtpField = true
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Send OTP")
            }
        } else {
            OutlinedTextField(
                value = otpCode,
                onValueChange = { otpCode = it },
                label = { Text("OTP Code") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { viewModel.verifyOtp(phoneNumber, otpCode) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Verify OTP")
            }
        }

        when (val state = liveStreamersState) {
            is UiState.Success -> {
                Text("Live Streamers", style = MaterialTheme.typography.titleMedium)
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.data) { streamer ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(streamer.displayName, style = MaterialTheme.typography.titleMedium)
                                Text("@${streamer.username}")
                                if (streamer.isLive) {
                                    Text("LIVE", color = MaterialTheme.colorScheme.error)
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

@Composable
fun StreamerPromotionManagementScreen(
    navController: NavController,
    viewModel: StreamerPromotionViewModel = koinViewModel()
) {
    val pendingPromotionsState by viewModel.pendingPromotionsState.collectAsState()

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Promotion Requests", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))

        when (val state = pendingPromotionsState) {
            is UiState.Loading -> CircularProgressIndicator()
            is UiState.Error -> Text(state.message, color = MaterialTheme.colorScheme.error)
            is UiState.Success -> {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(state.data) { promotion ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(promotion.title, style = MaterialTheme.typography.titleMedium)
                                Text(promotion.promotionText)
                                Text("Duration: ${promotion.durationSeconds}s")
                                Text("Price: ${promotion.currency} ${promotion.total}")
                                
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(onClick = { viewModel.approvePromotion(promotion.id) }) {
                                        Text("Approve")
                                    }
                                    OutlinedButton(onClick = { viewModel.rejectPromotion(promotion.id, "Declined") }) {
                                        Text("Reject")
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
