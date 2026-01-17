package apps.projectegy.tikalert.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import apps.projectegy.tikalert.data.models.KycStatus
import apps.projectegy.tikalert.data.models.StreamerLoginRequest
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.theme.TikAlertTheme
import apps.projectegy.tikalert.ui.theme.colorPrimary
import apps.projectegy.tikalert.ui.theme.colorPrimaryContainer
import apps.projectegy.tikalert.ui.theme.colorBackground
import apps.projectegy.tikalert.ui.theme.colorTextSecondary
import apps.projectegy.tikalert.ui.viewmodels.StreamerAuthViewModel
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import tikalert.composeapp.generated.resources.Res
import tikalert.composeapp.generated.resources.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: StreamerAuthViewModel = koinViewModel(),
    onLoginSuccess: () -> Unit = {},
    onNavigateToRegister: () -> Unit = {},
    onNavigateToSupporter: () -> Unit = {},
    onNavigateToContentCreator: () -> Unit = {},
    onNavigateToForgotPassword: () -> Unit = {}
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var rememberMe by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Observe login state
    val loginState by viewModel.loginState.collectAsState()

    // Handle login state changes
    LaunchedEffect(loginState) {
        when (val state = loginState) {
            is UiState.Success -> {
                val response = state.data
                // Check user verification status
                if (!response.user.isEmailVerified && !response.user.isPhoneVerified) {
                    snackbarHostState.showSnackbar(
                        message = "Please verify your email and phone number",
                        duration = SnackbarDuration.Long
                    )
                } else if (response.user.kycStatus == KycStatus.PENDING.value) {
                    snackbarHostState.showSnackbar(
                        message = "Your KYC verification is pending",
                        duration = SnackbarDuration.Long
                    )
                } else if (!response.user.isActive) {
                    snackbarHostState.showSnackbar(
                        message = "Your account is not active. Please contact support",
                        duration = SnackbarDuration.Long
                    )
                } else {
                    // All checks passed, navigate to home
                    onLoginSuccess()
                }
                viewModel.resetLoginState()
            }
            is UiState.Error -> {
                snackbarHostState.showSnackbar(
                    message = state.message,
                    duration = SnackbarDuration.Short
                )
                viewModel.resetLoginState()
            }
            else -> {}
        }
    }

    TikAlertTheme {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                colorPrimaryContainer,
                                colorBackground
                            )
                        )
                    )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    Spacer(modifier = Modifier.height(40.dp))

                    // Welcome Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = colorPrimaryContainer.copy(alpha = 0.6f)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(22.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            // Wave Emoji
                            Text(
                                text = stringResource(Res.string.icon_wave),
                                fontSize = 40.sp,
                            )

                            // Welcome Text
                            Text(
                                text = stringResource(Res.string.welcome),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )

                            // Subtitle
                            Text(
                                text = stringResource(Res.string.welcome_subtitle),
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Login Form Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.3f)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            // Login Title
                            Text(
                                text = stringResource(Res.string.login),
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )

                            // Username Field
                            OutlinedTextField(
                                value = username,
                                onValueChange = { username = it },
                                modifier = Modifier.fillMaxWidth(),
                                label = {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Person,
                                            contentDescription = stringResource(Res.string.username),
                                            tint = colorPrimary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(text = stringResource(Res.string.username_email_phone))
                                    }
                                },
                                placeholder = {
                                    Text(
                                        text = stringResource(Res.string.username_placeholder),
                                        color = colorTextSecondary
                                    )
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
                                    unfocusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
                                    focusedBorderColor = colorTextSecondary,
                                    unfocusedBorderColor = colorTextSecondary.copy(alpha = 0.5f),
                                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    focusedLabelColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedLabelColor = colorTextSecondary
                                ),
                                shape = RoundedCornerShape(16.dp),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Next
                                ),
                                keyboardActions = KeyboardActions(
                                    onNext = { focusManager.moveFocus(FocusDirection.Down) }
                                ),
                                enabled = loginState !is UiState.Loading
                            )

                            // Password Field
                            OutlinedTextField(
                                value = password,
                                onValueChange = { password = it },
                                modifier = Modifier.fillMaxWidth(),
                                label = {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Lock,
                                            contentDescription = stringResource(Res.string.password),
                                            tint = colorPrimary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(text = stringResource(Res.string.password))
                                    }
                                },
                                placeholder = {
                                    Text(
                                        text = stringResource(Res.string.password_placeholder),
                                        color = colorTextSecondary
                                    )
                                },
                                trailingIcon = {
                                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                        Icon(
                                            imageVector = if (passwordVisible)
                                                Icons.Default.Visibility
                                            else
                                                Icons.Default.VisibilityOff,
                                            contentDescription = if (passwordVisible)
                                                stringResource(Res.string.hide_password)
                                            else
                                                stringResource(Res.string.show_password),
                                            tint = colorTextSecondary
                                        )
                                    }
                                },
                                visualTransformation = if (passwordVisible)
                                    VisualTransformation.None
                                else
                                    PasswordVisualTransformation(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
                                    unfocusedContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f),
                                    focusedBorderColor = colorTextSecondary,
                                    unfocusedBorderColor = colorTextSecondary.copy(alpha = 0.5f),
                                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    focusedLabelColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedLabelColor = colorTextSecondary
                                ),
                                shape = RoundedCornerShape(16.dp),
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Password,
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        focusManager.clearFocus()
                                        if (username.isNotBlank() && password.isNotBlank()) {
                                            handleLogin(
                                                viewModel = viewModel,
                                                username = username,
                                                password = password
                                            )
                                        }
                                    }
                                ),
                                enabled = loginState !is UiState.Loading
                            )

                            // Remember Me & Forgot Password
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = rememberMe,
                                        onCheckedChange = { rememberMe = it },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = colorPrimary,
                                            uncheckedColor = colorTextSecondary,
                                            checkmarkColor = MaterialTheme.colorScheme.onPrimary
                                        )
                                    )
                                    Text(
                                        text = stringResource(Res.string.remember_me),
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                }

                                TextButton(onClick = onNavigateToForgotPassword) {
                                    Text(
                                        text = stringResource(Res.string.forgot_password),
                                        fontSize = 14.sp,
                                        color = colorPrimary
                                    )
                                }
                            }
                        }
                    }

                    // Login Button
                    Button(
                        onClick = {
                            if (username.isNotBlank() && password.isNotBlank()) {
                                handleLogin(
                                    viewModel = viewModel,
                                    username = username,
                                    password = password
                                )
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorPrimary
                        ),
                        shape = RoundedCornerShape(16.dp),
                        enabled = loginState !is UiState.Loading &&
                                username.isNotBlank() &&
                                password.isNotBlank()
                    ) {
                        if (loginState is UiState.Loading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary,
                                strokeWidth = 2.dp
                            )
                        } else {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Login,
                                    contentDescription = stringResource(Res.string.login),
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = stringResource(Res.string.login),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Or Sign Up
                    Text(
                        text = stringResource(Res.string.or_sign_up_as),
                        fontSize = 14.sp,
                        color = colorTextSecondary,
                        modifier = Modifier.padding(vertical = 8.dp).clickable(
                            onClick = onNavigateToRegister
                        )
                    )

                    // Supporter and Content Creator Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Supporter Button
                        OutlinedButton(
                            onClick = onNavigateToSupporter,
                            modifier = Modifier
                                .weight(1f)
                                .wrapContentHeight(),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.Transparent,
                                contentColor = Color(0xFFFFD700)
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                2.dp,
                                Color(0xFFFFD700)
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = stringResource(Res.string.supporter),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Icon(
                                    imageVector = Icons.Default.Favorite,
                                    contentDescription = stringResource(Res.string.supporter),
                                    modifier = Modifier.size(24.dp),
                                    tint = Color(0xFFFFD700)
                                )
                            }
                        }

                        // Content Creator Button
                        OutlinedButton(
                            onClick = onNavigateToContentCreator,
                            modifier = Modifier
                                .weight(1f)
                                .wrapContentHeight(),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = Color.Transparent,
                                contentColor = colorPrimary
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                2.dp,
                                colorPrimary
                            ),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = stringResource(Res.string.content_creator),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Icon(
                                    imageVector = Icons.Default.PhotoCamera,
                                    contentDescription = stringResource(Res.string.content_creator),
                                    modifier = Modifier.size(24.dp),
                                    tint = colorPrimary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                }
            }
        }
    }
}

/**
 * Handle login with ViewModel
 */
private fun handleLogin(
    viewModel: StreamerAuthViewModel,
    username: String,
    password: String
) {
    val request = StreamerLoginRequest(
        usernameOrEmailOrPhone = username.trim(),
        password = password
    )
    viewModel.loginStreamer(request)
}