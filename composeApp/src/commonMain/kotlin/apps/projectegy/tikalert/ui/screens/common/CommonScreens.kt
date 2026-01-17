package apps.projectegy.tikalert.ui.screens.common

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import apps.projectegy.tikalert.ui.navigation.Screen

@Composable
fun ChooseUserTypeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Choose Account Type",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(Modifier.height(48.dp))

        Button(
            onClick = { navController.navigate(Screen.StreamerRegister) },
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("Register as Streamer", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate(Screen.SupporterRegister) },
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("Register as Supporter", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate(Screen.AdvertiserRegister) },
            modifier = Modifier.fillMaxWidth().height(64.dp)
        ) {
            Text("Register as Advertiser", style = MaterialTheme.typography.titleMedium)
        }

        Spacer(Modifier.height(32.dp))

        TextButton(onClick = { navController.navigate(Screen.Login) }) {
            Text("Already have an account? Login")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Settings") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Account", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    TextButton(onClick = { }) { Text("Edit Profile") }
                    TextButton(onClick = { }) { Text("Change Password") }
                    TextButton(onClick = { }) { Text("Privacy Settings") }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("Preferences", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    TextButton(onClick = { }) { Text("Notifications") }
                    TextButton(onClick = { }) { Text("Language") }
                    TextButton(onClick = { }) { Text("Theme") }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("About", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))
                    TextButton(onClick = { navController.navigate(Screen.About) }) { Text("About App") }
                    TextButton(onClick = { navController.navigate(Screen.Terms) }) { Text("Terms of Service") }
                    TextButton(onClick = { navController.navigate(Screen.Privacy) }) { Text("Privacy Policy") }
                    TextButton(onClick = { navController.navigate(Screen.Contact) }) { Text("Contact Us") }
                }
            }

            Spacer(Modifier.weight(1f))

            Button(
                onClick = { navController.navigate(Screen.Login) {
                    popUpTo<Screen.Login> { inclusive = true }
                }},
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
            ) {
                Text("Logout")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("About") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("TikAlert", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(8.dp))
            Text("Version 1.0.0")
            Spacer(Modifier.height(24.dp))
            Text("Multi-vendor platform connecting streamers, supporters, and advertisers.")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TermsScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Terms of Service") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Terms of Service", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))
            Text("Your terms and conditions content here...")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrivacyScreen(navController: NavController) {
    Scaffold(topBar = { TopAppBar(title = { Text("Privacy Policy") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Text("Privacy Policy", style = MaterialTheme.typography.headlineMedium)
            Spacer(Modifier.height(16.dp))
            Text("Your privacy policy content here...")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(navController: NavController, viewModel: apps.projectegy.tikalert.ui.viewmodels.AppInfoViewModel = org.koin.compose.viewmodel.koinViewModel()) {
    val contactInfoState by viewModel.contactInfoState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Contact Us") }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            when (val state = contactInfoState) {
                is apps.projectegy.tikalert.ui.state.UiState.Success -> {
                    Text("Contact Information", style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(16.dp))
                    state.data.email?.let { Text("Email: $it") }
                    state.data.phone?.let { Text("Phone: $it") }
                    state.data.address?.let { Text("Address: $it") }
                }
                else -> CircularProgressIndicator()
            }
        }
    }
}
