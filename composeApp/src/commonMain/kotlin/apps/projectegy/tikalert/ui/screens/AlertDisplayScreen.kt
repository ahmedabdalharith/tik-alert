package apps.projectegy.tikalert.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import apps.projectegy.tikalert.signalr.*
import apps.projectegy.tikalert.ui.viewmodels.AlertSignalRViewModel
import coil3.compose.AsyncImage
import kotlinx.coroutines.delay
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun AlertDisplayScreen(
    viewModel: AlertSignalRViewModel = koinViewModel()
) {
    val alertHubState by viewModel.alertHubState.collectAsState()
    val goalHubState by viewModel.goalHubState.collectAsState()

    val donationAlert by viewModel.currentDonationAlert.collectAsState()
    val goalAlert by viewModel.currentGoalAlert.collectAsState()
    val promotionAlert by viewModel.currentPromotionAlert.collectAsState()

    val goalProgress by viewModel.goalProgress.collectAsState()
    val goalCompleted by viewModel.goalCompleted.collectAsState()

    val alertQueue by viewModel.alertQueue.collectAsState()
    val isPlaying by viewModel.isPlayingAlert.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.connectToHubs()
    }

    DisposableEffect(Unit) {
        onDispose {
            viewModel.disconnectFromHubs()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Connection Status
        ConnectionStatusBar(
            alertHubState = alertHubState,
            goalHubState = goalHubState,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
        )

        // Alert Display Area
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            // Donation Alert
            donationAlert?.let { alert ->
                DonationAlertDisplay(
                    alert = alert,
                    onFinished = { viewModel.alertFinished() }
                )
            }

            // Goal Alert
            goalAlert?.let { alert ->
                GoalAlertDisplay(
                    alert = alert,
                    onFinished = { viewModel.alertFinished() }
                )
            }

            // Promotion Alert
            promotionAlert?.let { alert ->
                PromotionAlertDisplay(
                    alert = alert,
                    onFinished = { viewModel.alertFinished() }
                )
            }
        }

        // Goal Progress Widget (always visible)
        goalProgress?.let { progress ->
            GoalProgressWidget(
                progress = progress,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            )
        }

        // Alert Queue Info
        AlertQueueInfo(
            queueSize = alertQueue.size,
            isPlaying = isPlaying,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(16.dp)
        )

        // Control Buttons
        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Skip Button
            if (isPlaying) {
                FloatingActionButton(
                    onClick = { viewModel.skipCurrentAlert() },
                    containerColor = Color(0xFFFFA726)
                ) {
                    Icon(Icons.Default.SkipNext, "Skip")
                }
            }

            // Clear Queue
            if (alertQueue.isNotEmpty()) {
                FloatingActionButton(
                    onClick = { viewModel.clearAllAlerts() },
                    containerColor = Color(0xFFEF5350)
                ) {
                    Icon(Icons.Default.Clear, "Clear All")
                }
            }

            // Reconnect
            FloatingActionButton(
                onClick = { viewModel.reconnectToHubs() },
                containerColor = Color(0xFF66BB6A)
            ) {
                Icon(Icons.Default.Refresh, "Reconnect")
            }
        }
    }
}

@Composable
fun ConnectionStatusBar(
    alertHubState: ConnectionState,
    goalHubState: ConnectionState,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E1E)
        ),
        shape = RoundedCornerShape(24.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatusIndicator("Alerts", alertHubState)
            Divider(
                modifier = Modifier
                    .height(20.dp)
                    .width(1.dp),
                color = Color.Gray
            )
            StatusIndicator("Goals", goalHubState)
        }
    }
}

@Composable
fun StatusIndicator(label: String, state: ConnectionState) {
    val color = when (state) {
        ConnectionState.CONNECTED -> Color(0xFF66BB6A)
        ConnectionState.CONNECTING, ConnectionState.RECONNECTING -> Color(0xFFFFA726)
        ConnectionState.ERROR -> Color(0xFFEF5350)
        ConnectionState.DISCONNECTED -> Color.Gray
    }

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            color = Color.White,
            fontSize = 12.sp
        )
    }
}

@Composable
fun DonationAlertDisplay(
    alert: DonationAlert,
    onFinished: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(alert) {
        delay(alert.startDelaySeconds * 1000L)
        visible = true
        delay(alert.displayDurationSeconds * 1000L)
        visible = false
        delay(500) // Animation exit time
        onFinished()
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + scaleIn(),
        exit = fadeOut() + scaleOut()
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 500.dp)
                .padding(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1E1E1E)
            ),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF6A11CB),
                                Color(0xFF2575FC)
                            )
                        )
                    )
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Supporter Image
                if (alert.showSupporterImage && !alert.supporterImage.isNullOrEmpty()) {
                    AsyncImage(
                        model = alert.supporterImage,
                        contentDescription = "Supporter",
                        modifier = Modifier
                            .size((80 * alert.imageSizePercent / 100).dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                // Supporter Name
                if (alert.showSupporterName) {
                    Text(
                        text = alert.supporterName,
                        fontSize = (24 * alert.nameSizePercent / 100).sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.Center
                    )
                }

                // Amount
                if (alert.showSupportAmount) {
                    AnimatedCounter(
                        targetValue = alert.amount,
                        currencySymbol = alert.currencySymbol,
                        fontSize = (32 * alert.amountSizePercent / 100).sp
                    )
                }

                // Message
                alert.message?.let { message ->
                    Text(
                        text = message,
                        fontSize = (18 * alert.messageSizePercent / 100).sp,
                        color = Color.White.copy(alpha = 0.9f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // Thank you
                Text(
                    text = "شكراً على دعمك! ❤️",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFFD700),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun AnimatedCounter(
    targetValue: Double,
    currencySymbol: String,
    fontSize: androidx.compose.ui.unit.TextUnit
) {
    var displayValue by remember { mutableStateOf(0.0) }

    LaunchedEffect(targetValue) {
        val duration = 1500L
        val steps = 30
        val increment = targetValue / steps

        repeat(steps) {
            displayValue += increment
            delay(duration / steps)
        }
        displayValue = targetValue
    }

    val animatedScale by animateFloatAsState(
        targetValue = 1.2f,
        animationSpec = repeatable(
            iterations = 2,
            animation = tween(durationMillis = 500),
            repeatMode = RepeatMode.Reverse
        )
    )


    Text(
        text = "$displayValue $currencySymbol",
        fontSize = fontSize,
        fontWeight = FontWeight.Black,
        color = Color(0xFFFFD700),
        modifier = Modifier.scale(animatedScale)
    )
}

@Composable
fun GoalAlertDisplay(
    alert: GoalAlert,
    onFinished: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(alert) {
        visible = true
        delay(alert.displayDurationSeconds * 1000L)
        visible = false
        delay(500)
        onFinished()
    }

    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically() + fadeIn(),
        exit = slideOutVertically() + fadeOut()
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .padding(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1A1A2E)
            ),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFFF6B6B),
                                Color(0xFFFFD93D)
                            )
                        )
                    )
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(64.dp)
                )

                Text(
                    text = "🎯 هدف جديد محقق!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Black,
                    color = Color.White
                )

                Text(
                    text = alert.goalMessage ?: "تم تحقيق الهدف!",
                    fontSize = 20.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    textAlign = TextAlign.Center
                )

                if (alert.showUserName) {
                    Text(
                        text = alert.displayName ?: alert.userName,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun PromotionAlertDisplay(
    alert: PromotionAlert,
    onFinished: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(alert) {
        visible = true
        delay(alert.displayDurationSeconds * 1000L)
        visible = false
        delay(500)
        onFinished()
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandIn(),
        exit = fadeOut() + shrinkOut()
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 500.dp)
                .padding(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF2D2D2D)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                alert.productImageUrl?.let { imageUrl ->
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = "Product",
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = alert.productName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    alert.productDescription?.let { desc ->
                        Text(
                            text = desc,
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.7f)
                        )
                    }

                    Text(
                        text = "من: ${alert.promoterName}",
                        fontSize = 12.sp,
                        color = Color(0xFF66BB6A)
                    )
                }
            }
        }
    }
}

@Composable
fun GoalProgressWidget(
    progress: GoalProgress,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.width(200.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E1E1E)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "الهدف المالي",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            LinearProgressIndicator(
                progress = (progress.progressPercentage / 100).toFloat(),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = Color(0xFF66BB6A),
                trackColor = Color(0xFF424242)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${progress.currentAmount}",
                    fontSize = 12.sp,
                    color = Color.White
                )
                Text(
                    text = "${progress.targetAmount}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Text(
                text = "${progress.progressPercentage}%",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF66BB6A),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun AlertQueueInfo(
    queueSize: Int,
    isPlaying: Boolean,
    modifier: Modifier = Modifier
) {
    if (queueSize > 0 || isPlaying) {
        Card(
            modifier = modifier,
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1E1E1E)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.PlayArrow else Icons.Default.Pending,
                    contentDescription = null,
                    tint = if (isPlaying) Color(0xFF66BB6A) else Color.Gray,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "في الانتظار: $queueSize",
                    fontSize = 14.sp,
                    color = Color.White
                )
            }
        }
    }
}