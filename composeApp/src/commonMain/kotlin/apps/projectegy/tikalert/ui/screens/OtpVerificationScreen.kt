package apps.projectegy.tikalert.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.theme.*
import apps.projectegy.tikalert.ui.viewmodels.StreamerAuthViewModel
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import tikalert.composeapp.generated.resources.Res
import tikalert.composeapp.generated.resources.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpVerificationScreen(
    viewModel: StreamerAuthViewModel = koinViewModel(),
    verificationType: VerificationType = VerificationType.EMAIL,
    onVerificationSuccess: () -> Unit = {},
    onNavigateBack: () -> Unit = {}
) {
    var otpCode by remember { mutableStateOf("") }
    var resendEnabled by remember { mutableStateOf(false) }
    var countdown by remember { mutableStateOf(60) }

    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Observe OTP verification state
    val otpState by viewModel.otpVerificationState.collectAsState()
    val resendOtpState by viewModel.resendOtpState.collectAsState()

    // Countdown timer for resend button
    LaunchedEffect(Unit) {
        while (countdown > 0) {
            delay(1000)
            countdown--
        }
        resendEnabled = true
    }

    // Handle OTP verification state
    LaunchedEffect(otpState) {
        when (val state = otpState) {
            is UiState.Success -> {
                snackbarHostState.showSnackbar(
                    message = "Verification successful!",
                    duration = SnackbarDuration.Short
                )
                onVerificationSuccess()
                viewModel.resetOtpState()
            }
            is UiState.Error -> {
                snackbarHostState.showSnackbar(
                    message = state.message,
                    duration = SnackbarDuration.Short
                )
                viewModel.resetOtpState()
            }
            else -> {}
        }
    }

    // Handle resend OTP state
    LaunchedEffect(resendOtpState) {
        when (val state = resendOtpState) {
            is UiState.Success -> {
                snackbarHostState.showSnackbar(
                    message = "Verification code sent successfully",
                    duration = SnackbarDuration.Short
                )
                // Reset countdown
                countdown = 60
                resendEnabled = false
                viewModel.resetResendOtpState()
            }
            is UiState.Error -> {
                snackbarHostState.showSnackbar(
                    message = state.message,
                    duration = SnackbarDuration.Short
                )
                viewModel.resetResendOtpState()
            }
            else -> {}
        }
    }

    TikAlertTheme {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = { Text("") },
                    navigationIcon = {
                        IconButton(onClick = onNavigateBack) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = stringResource(Res.string.back)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = colorPrimaryContainer
                    )
                )
            }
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

                    // Verification Icon
                    Icon(
                        imageVector = when (verificationType) {
                            VerificationType.EMAIL -> Icons.Default.MarkEmailRead
                            VerificationType.PHONE -> Icons.Default.PhoneAndroid
                        },
                        contentDescription = stringResource(Res.string.verification),
                        modifier = Modifier.size(80.dp),
                        tint = colorPrimary
                    )

                    // Title
                    Text(
                        text = stringResource(
                            Res.string.verification_title,
                            verificationType.getDisplayName()
                        ),
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )

                    // Subtitle
                    Text(
                        text = stringResource(
                            Res.string.verification_subtitle,
                            verificationType.getDisplayName().lowercase()
                        ),
                        fontSize = 16.sp,
                        color = colorTextSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 32.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // OTP Input Card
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
                            verticalArrangement = Arrangement.spacedBy(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // OTP Input Field
                            OutlinedTextField(
                                value = otpCode,
                                onValueChange = { if (it.length <= 6) otpCode = it },
                                modifier = Modifier.fillMaxWidth(),
                                label = {
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Pin,
                                            contentDescription = stringResource(Res.string.otp),
                                            tint = colorPrimary,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Text(text = stringResource(Res.string.verification_code))
                                    }
                                },
                                placeholder = {
                                    Text(
                                        text = stringResource(Res.string.otp_placeholder),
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
                                    keyboardType = KeyboardType.Number,
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        focusManager.clearFocus()
                                        if (otpCode.length == 6) {
                                            viewModel.verifyOtp(otpCode)
                                        }
                                    }
                                ),
                                enabled = otpState !is UiState.Loading
                            )

                            // Resend OTP
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = stringResource(Res.string.didnt_receive_code),
                                    fontSize = 14.sp,
                                    color = colorTextSecondary
                                )
                                TextButton(
                                    onClick = {
                                        if (resendEnabled) {
                                            viewModel.resendOtp()
                                        }
                                    },
                                    enabled = resendEnabled && resendOtpState !is UiState.Loading
                                ) {
                                    Text(
                                        text = if (resendEnabled)
                                            stringResource(Res.string.resend)
                                        else
                                            stringResource(Res.string.resend_countdown, countdown),
                                        fontSize = 14.sp,
                                        color = if (resendEnabled) colorPrimary else colorTextSecondary
                                    )
                                }
                            }
                        }
                    }

                    // Verify Button
                    Button(
                        onClick = {
                            if (otpCode.length == 6) {
                                viewModel.verifyOtp(otpCode)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorPrimary
                        ),
                        shape = RoundedCornerShape(16.dp),
                        enabled = otpCode.length == 6 && otpState !is UiState.Loading
                    ) {
                        if (otpState is UiState.Loading) {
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
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = stringResource(Res.string.verify),
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = stringResource(
                                        Res.string.verify_type,
                                        verificationType.getDisplayName()
                                    ),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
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
 * Enum for verification type
 */
enum class VerificationType(private val displayNameKey: String) {
    EMAIL("email"),
    PHONE("phone");

    @Composable
    fun getDisplayName(): String {
        return when (this) {
            EMAIL -> stringResource(Res.string.email)
            PHONE -> stringResource(Res.string.phone)
        }
    }
}