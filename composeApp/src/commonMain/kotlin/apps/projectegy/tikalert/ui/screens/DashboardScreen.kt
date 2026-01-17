package apps.projectegy.tikalert.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import apps.projectegy.tikalert.ui.state.UiState
import apps.projectegy.tikalert.ui.viewmodels.StreamerDashboardViewModel
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import tikalert.composeapp.generated.resources.Res
import tikalert.composeapp.generated.resources.alerts_count
import tikalert.composeapp.generated.resources.announcement
import tikalert.composeapp.generated.resources.announcement_message
import tikalert.composeapp.generated.resources.badge_coming_soon
import tikalert.composeapp.generated.resources.badge_discount_5
import tikalert.composeapp.generated.resources.badge_live
import tikalert.composeapp.generated.resources.icon_alerts
import tikalert.composeapp.generated.resources.icon_announcement
import tikalert.composeapp.generated.resources.icon_bell
import tikalert.composeapp.generated.resources.icon_briefcase
import tikalert.composeapp.generated.resources.icon_chart
import tikalert.composeapp.generated.resources.icon_diamond
import tikalert.composeapp.generated.resources.icon_link
import tikalert.composeapp.generated.resources.icon_megaphone
import tikalert.composeapp.generated.resources.icon_person
import tikalert.composeapp.generated.resources.icon_revenue
import tikalert.composeapp.generated.resources.icon_rocket
import tikalert.composeapp.generated.resources.icon_shopping_cart
import tikalert.composeapp.generated.resources.icon_sparkles
import tikalert.composeapp.generated.resources.icon_supporters
import tikalert.composeapp.generated.resources.icon_target
import tikalert.composeapp.generated.resources.icon_video
import tikalert.composeapp.generated.resources.last_30_days
import tikalert.composeapp.generated.resources.performance_summary
import tikalert.composeapp.generated.resources.qa_create_alert_desc
import tikalert.composeapp.generated.resources.qa_create_alert_title
import tikalert.composeapp.generated.resources.qa_custom_alerts_desc
import tikalert.composeapp.generated.resources.qa_custom_alerts_title
import tikalert.composeapp.generated.resources.qa_integrations_desc
import tikalert.composeapp.generated.resources.qa_integrations_title
import tikalert.composeapp.generated.resources.qa_links_desc
import tikalert.composeapp.generated.resources.qa_links_title
import tikalert.composeapp.generated.resources.qa_live_goal_desc
import tikalert.composeapp.generated.resources.qa_live_goal_title
import tikalert.composeapp.generated.resources.qa_live_stats_desc
import tikalert.composeapp.generated.resources.qa_live_stats_title
import tikalert.composeapp.generated.resources.qa_packages_desc
import tikalert.composeapp.generated.resources.qa_packages_title
import tikalert.composeapp.generated.resources.qa_platform_promo_desc
import tikalert.composeapp.generated.resources.qa_platform_promo_title
import tikalert.composeapp.generated.resources.qa_product_requests_desc
import tikalert.composeapp.generated.resources.qa_product_requests_title
import tikalert.composeapp.generated.resources.qa_promo_campaign_desc
import tikalert.composeapp.generated.resources.qa_promo_campaign_title
import tikalert.composeapp.generated.resources.qa_store_visit_desc
import tikalert.composeapp.generated.resources.qa_store_visit_title
import tikalert.composeapp.generated.resources.qa_supporter_settings_desc
import tikalert.composeapp.generated.resources.qa_supporter_settings_title
import tikalert.composeapp.generated.resources.qa_videos_desc
import tikalert.composeapp.generated.resources.qa_videos_title
import tikalert.composeapp.generated.resources.quick_actions_title
import tikalert.composeapp.generated.resources.supporters_count
import tikalert.composeapp.generated.resources.total_revenue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: StreamerDashboardViewModel = koinViewModel(),
    onNavigateToCustomAlerts: () -> Unit = {},
    onNavigateToStoreVisit: () -> Unit = {},
    onNavigateToPromotionalCampaign: () -> Unit = {},
    onNavigateToLiveGoal: () -> Unit = {},
    onNavigateToCreateAlert: () -> Unit = {},
    onNavigateToProductRequests: () -> Unit = {},
    onNavigateToPackages: () -> Unit = {},
    onNavigateToVideos: () -> Unit = {},
    onNavigateToIntegrations: () -> Unit = {},
    onNavigateToLiveStats: () -> Unit = {},
    onNavigateToLinks: () -> Unit = {},
    onNavigateToPlatformPromotion: () -> Unit = {},
    onNavigateToSupporterSettings: () -> Unit = {}
) {
    val statsState by viewModel.statsState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.getLast30DaysStats()
    }

    Scaffold(
        containerColor = Color(0xFF0F0F1E)
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Announcement Banner
            AnnouncementBanner()

            Spacer(modifier = Modifier.height(24.dp))

            // Performance Summary Title
            Text(
                text = stringResource(Res.string.performance_summary),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Stats Cards
            when (val state = statsState) {
                is UiState.Success -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Supporters Card
                        StatsCard(
                            title = stringResource(Res.string.supporters_count),
                            value = state.data.uniqueSupportersLast30Days.toString(),
                            gradient = Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF1E3A5F),
                                    Color(0xFF0F2744)
                                )
                            ),
                            icon = stringResource(Res.string.icon_supporters),
                            iconColor = Color(0xFF4ECDC4),
                            modifier = Modifier.weight(1f)
                        )

                        // Alerts Card
                        StatsCard(
                            title = stringResource(Res.string.alerts_count),
                            value = state.data.totalAlertsLast30Days.toString(),
                            gradient = Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF4A3F2F),
                                    Color(0xFF2D261F)
                                )
                            ),
                            icon = stringResource(Res.string.icon_alerts),
                            iconColor = Color(0xFFFDB913),
                            modifier = Modifier.weight(1f)
                        )

                        // Revenue Card
                        StatsCard(
                            title = stringResource(Res.string.total_revenue),
                            value = "${state.data.totalAmountLast30Days}",
                            gradient = Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFF4A2F4A),
                                    Color(0xFF2D1F2D)
                                )
                            ),
                            icon = stringResource(Res.string.icon_revenue),
                            iconColor = Color(0xFFE74C3C),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                is UiState.Loading -> {
                    Box(
                        modifier = Modifier.fillMaxWidth().height(180.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is UiState.Error -> {
                    Text(
                        text = state.message,
                        color = Color.Red,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                }

                else -> {}
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Quick Actions Title
            Text(
                text = stringResource(Res.string.quick_actions_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Quick Actions Grid
            QuickActionsGrid(
                onNavigateToCustomAlerts = onNavigateToCustomAlerts,
                onNavigateToStoreVisit = onNavigateToStoreVisit,
                onNavigateToPromotionalCampaign = onNavigateToPromotionalCampaign,
                onNavigateToLiveGoal = onNavigateToLiveGoal,
                onNavigateToCreateAlert = onNavigateToCreateAlert,
                onNavigateToProductRequests = onNavigateToProductRequests,
                onNavigateToPackages = onNavigateToPackages,
                onNavigateToVideos = onNavigateToVideos,
                onNavigateToIntegrations = onNavigateToIntegrations,
                onNavigateToLiveStats = onNavigateToLiveStats,
                onNavigateToLinks = onNavigateToLinks,
                onNavigateToPlatformPromotion = onNavigateToPlatformPromotion,
                onNavigateToSupporterSettings = onNavigateToSupporterSettings
            )
        }
    }
}

@Composable
fun QuickActionsGrid(
    onNavigateToCustomAlerts: () -> Unit,
    onNavigateToStoreVisit: () -> Unit,
    onNavigateToPromotionalCampaign: () -> Unit,
    onNavigateToLiveGoal: () -> Unit,
    onNavigateToCreateAlert: () -> Unit,
    onNavigateToProductRequests: () -> Unit,
    onNavigateToPackages: () -> Unit,
    onNavigateToVideos: () -> Unit,
    onNavigateToIntegrations: () -> Unit,
    onNavigateToLiveStats: () -> Unit,
    onNavigateToLinks: () -> Unit,
    onNavigateToPlatformPromotion: () -> Unit,
    onNavigateToSupporterSettings: () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        getQuickActions().chunked(3).forEach { rowActions ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowActions.forEach { action ->
                    QuickActionCard(
                        action = action,
                        onClick = {
                            when (action.id) {
                                "custom_alerts" -> onNavigateToCustomAlerts()
                                "store_visit" -> onNavigateToStoreVisit()
                                "promotional_campaign" -> onNavigateToPromotionalCampaign()
                                "live_goal" -> onNavigateToLiveGoal()
                                "create_alert" -> onNavigateToCreateAlert()
                                "product_requests" -> onNavigateToProductRequests()
                                "packages" -> onNavigateToPackages()
                                "videos" -> onNavigateToVideos()
                                "integrations" -> onNavigateToIntegrations()
                                "live_stats" -> onNavigateToLiveStats()
                                "links" -> onNavigateToLinks()
                                "platform_promotion" -> onNavigateToPlatformPromotion()
                                "supporter_settings" -> onNavigateToSupporterSettings()
                            }
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
                // Fill empty spaces in row
                repeat(3 - rowActions.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun AnnouncementBanner() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF1E2237)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Megaphone Icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE74C3C)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(Res.string.icon_announcement),
                    fontSize = 24.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Announcement Text
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = stringResource(Res.string.announcement),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(Res.string.announcement_message),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f),
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun StatsCard(
    title: String,
    value: String,
    gradient: Brush,
    icon: String,
    iconColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.height(180.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.End
            ) {
                // Icon
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(iconColor.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = icon,
                        fontSize = 32.sp
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Value
                Text(
                    text = value,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.End
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Title
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.End
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Date indicator
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Text(
                        text = stringResource(Res.string.last_30_days),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.5f)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.Default.CalendarToday,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.5f),
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun QuickActionCard(
    action: QuickAction,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(180.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(action.gradient)
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Badge (if any)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start
                ) {
                    action.badge?.let { badge ->
                        Surface(
                            color = badge.backgroundColor,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = badge.text,
                                color = badge.textColor,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                // Icon
                Text(
                    text = action.icon,
                    fontSize = 48.sp,
                    modifier = Modifier.align(Alignment.End)
                )

                // Title and Description
                Column(
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        text = action.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        textAlign = TextAlign.End
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = action.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.7f),
                        textAlign = TextAlign.End,
                        lineHeight = 16.sp
                    )
                }
            }
        }
    }
}

data class QuickAction(
    val id: String,
    val title: String,
    val description: String,
    val icon: String,
    val gradient: Brush,
    val badge: Badge? = null
)

data class Badge(
    val text: String,
    val backgroundColor: Color,
    val textColor: Color
)

@Composable
fun getQuickActions(): List<QuickAction> {
    return listOf(
        QuickAction(
            id = "custom_alerts",
            title = stringResource(Res.string.qa_custom_alerts_title),
            description = stringResource(Res.string.qa_custom_alerts_desc),
            icon = stringResource(Res.string.icon_megaphone),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF4A3F5F),
                    Color(0xFF2D2744)
                )
            )
        ),
        QuickAction(
            id = "store_visit",
            title = stringResource(Res.string.qa_store_visit_title),
            description = stringResource(Res.string.qa_store_visit_desc),
            icon = stringResource(Res.string.icon_shopping_cart),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF1E3A5F),
                    Color(0xFF0F2744)
                )
            ),
            badge = Badge(
                stringResource(Res.string.badge_coming_soon),
                Color(0xFFFDB913),
                Color.White
            )
        ),
        QuickAction(
            id = "promotional_campaign",
            title = stringResource(Res.string.qa_promo_campaign_title),
            description = stringResource(Res.string.qa_promo_campaign_desc),
            icon = stringResource(Res.string.icon_rocket),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF4A2F4A),
                    Color(0xFF2D1F2D)
                )
            ),
            badge = Badge(
                stringResource(Res.string.badge_coming_soon),
                Color(0xFFFDB913),
                Color.White
            )
        ),
        QuickAction(
            id = "live_goal",
            title = stringResource(Res.string.qa_live_goal_title),
            description = stringResource(Res.string.qa_live_goal_desc),
            icon = stringResource(Res.string.icon_target),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF3F4A5F),
                    Color(0xFF27293D)
                )
            )
        ),
        QuickAction(
            id = "create_alert",
            title = stringResource(Res.string.qa_create_alert_title),
            description = stringResource(Res.string.qa_create_alert_desc),
            icon = stringResource(Res.string.icon_sparkles),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF4A3F2F),
                    Color(0xFF2D261F)
                )
            )
        ),
        QuickAction(
            id = "product_requests",
            title = stringResource(Res.string.qa_product_requests_title),
            description = stringResource(Res.string.qa_product_requests_desc),
            icon = stringResource(Res.string.icon_briefcase),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF5F4A3F),
                    Color(0xFF3D2D27)
                )
            )
        ),
        QuickAction(
            id = "packages",
            title = stringResource(Res.string.qa_packages_title),
            description = stringResource(Res.string.qa_packages_desc),
            icon = stringResource(Res.string.icon_diamond),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF2F4A5F),
                    Color(0xFF1F2D3D)
                )
            )
        ),
        QuickAction(
            id = "videos",
            title = stringResource(Res.string.qa_videos_title),
            description = stringResource(Res.string.qa_videos_desc),
            icon = stringResource(Res.string.icon_video),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF4A3F5F),
                    Color(0xFF2D273D)
                )
            )
        ),
        QuickAction(
            id = "integrations",
            title = stringResource(Res.string.qa_integrations_title),
            description = stringResource(Res.string.qa_integrations_desc),
            icon = stringResource(Res.string.icon_link),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF1E2A5F),
                    Color(0xFF0F1A3D)
                )
            )
        ),
        QuickAction(
            id = "live_stats",
            title = stringResource(Res.string.qa_live_stats_title),
            description = stringResource(Res.string.qa_live_stats_desc),
            icon = stringResource(Res.string.icon_chart),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF5F2F2F),
                    Color(0xFF3D1F1F)
                )
            ),
            badge = Badge(
                stringResource(Res.string.badge_live),
                Color(0xFFE74C3C),
                Color.White
            )
        ),
        QuickAction(
            id = "links",
            title = stringResource(Res.string.qa_links_title),
            description = stringResource(Res.string.qa_links_desc),
            icon = stringResource(Res.string.icon_link),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF2A3F5F),
                    Color(0xFF1A2744)
                )
            )
        ),
        QuickAction(
            id = "platform_promotion",
            title = stringResource(Res.string.qa_platform_promo_title),
            description = stringResource(Res.string.qa_platform_promo_desc),
            icon = stringResource(Res.string.icon_bell),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF5F3F2F),
                    Color(0xFF3D271F)
                )
            ),
            badge = Badge(
                stringResource(Res.string.badge_discount_5),
                Color(0xFF4ECDC4),
                Color.White
            )
        ),
        QuickAction(
            id = "supporter_settings",
            title = stringResource(Res.string.qa_supporter_settings_title),
            description = stringResource(Res.string.qa_supporter_settings_desc),
            icon = stringResource(Res.string.icon_person),
            gradient = Brush.linearGradient(
                colors = listOf(
                    Color(0xFF3F2F5F),
                    Color(0xFF271F3D)
                )
            )
        )
    )
}