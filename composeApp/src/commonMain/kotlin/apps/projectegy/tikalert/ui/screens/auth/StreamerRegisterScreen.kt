package apps.projectegy.tikalert.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.data.models.StreamerRegisterRequest
import apps.projectegy.tikalert.ui.navigation.Screen
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StreamerAuthViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun StreamerRegisterScreen(
    navController: NavController,
    viewModel: StreamerAuthViewModel = koinViewModel()
) {
    var fullName by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var whatsAppNumber by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var tikTokLink by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var acceptTerms by remember { mutableStateOf(false) }

    val registerState by viewModel.registerState.collectAsState()

    LaunchedEffect(registerState) {
        when (registerState) {
            is UiState.Success -> {
                navController.navigate(Screen.StreamerDashboard) {
                    popUpTo<Screen.Login> { inclusive = true }
                }
            }
            else -> {}
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Streamer Registration",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = whatsAppNumber,
            onValueChange = { whatsAppNumber = it },
            label = { Text("WhatsApp Number") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tikTokLink,
            onValueChange = { tikTokLink = it },
            label = { Text("TikTok Link") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description (Optional)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirm Password") },
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = acceptTerms,
                onCheckedChange = { acceptTerms = it }
            )
            Text("I accept the Terms and Conditions")
        }

        when (registerState) {
            is UiState.Loading -> CircularProgressIndicator()
            is UiState.Error -> Text(
                text = (registerState as UiState.Error).message,
                color = MaterialTheme.colorScheme.error
            )
            else -> {}
        }

        Button(
            onClick = {
                val request = StreamerRegisterRequest(
                    fullName = fullName,
                    username = username,
                    whatsAppNumber = whatsAppNumber,
                    email = email,
                    password = password,
                    confirmPassword = confirmPassword,
                    acceptTerms = acceptTerms,
                    description = description.ifEmpty { null },
                    tikTokLink = tikTokLink
                )
                viewModel.registerStreamer(
                    request
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = registerState !is UiState.Loading && acceptTerms
        ) {
            Text("Register")
        }

        TextButton(onClick = { navController.popBackStack() }) {
            Text("Already have an account? Login")
        }
    }
}
