package apps.projectegy.tikalert.ui.screens.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.data.models.SupporterRegisterRequest
import apps.projectegy.tikalert.ui.navigation.Screen
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.SupporterAuthViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SupporterRegisterScreen(
    navController: NavController,
    viewModel: SupporterAuthViewModel = koinViewModel()
) {
    var fullName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    val registerState by viewModel.registerState.collectAsState()

    LaunchedEffect(registerState) {
        when (registerState) {
            is UiState.Success -> {
                navController.navigate(Screen.SupporterHome) {
                    popUpTo<Screen.Login> { inclusive = true }
                }
            }
            else -> {}
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Supporter Registration", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = fullName,
            onValueChange = { fullName = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email (Optional)") },
            modifier = Modifier.fillMaxWidth()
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
                val request = SupporterRegisterRequest(
                    fullName = fullName,
                    phoneNumber = phoneNumber,
                    email = email,
                    password = password,
                    confirmPassword = confirmPassword,
                    acceptTerms = true
                )
                viewModel.registerSupporter(
                    request
                )
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = registerState !is UiState.Loading
        ) {
            Text("Register")
        }

        TextButton(onClick = { navController.popBackStack() }) {
            Text("Already have an account? Login")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpVerificationScreen(
    navController: NavController,
    userId: String,
    userType: String
) {
    var otpCode by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Verify OTP") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Enter the verification code", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = otpCode,
                onValueChange = { otpCode = it },
                label = { Text("OTP Code") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { /* Verify OTP */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Verify")
            }

            TextButton(onClick = { /* Resend OTP */ }) {
                Text("Resend Code")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(navController: NavController) {
    var emailOrPhone by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Forgot Password") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Reset your password", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = emailOrPhone,
                onValueChange = { emailOrPhone = it },
                label = { Text("Email or Phone") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { 
                    // Navigate with OTP code (would typically come from OTP screen)
                    navController.navigate(Screen.ResetPassword(emailOrPhone = emailOrPhone, otpCode = "")) 
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Send Reset Code")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResetPasswordScreen(
    navController: NavController,
    emailOrPhone: String = "",
    otpCode: String = ""
) {
    var code by remember { mutableStateOf(otpCode) }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Reset Password") }) }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = code,
                onValueChange = { code = it },
                label = { Text("Reset Code") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = newPassword,
                onValueChange = { newPassword = it },
                label = { Text("New Password") },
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

            Button(
                onClick = { 
                    navController.navigate(Screen.Login) { 
                        popUpTo<Screen.Login> { inclusive = true } 
                    } 
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Reset Password")
            }
        }
    }
}
