package apps.projectegy.tikalert.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import apps.projectegy.tikalert.VideoOverlayManager
import apps.projectegy.tikalert.ui.screens.*
import apps.projectegy.tikalert.ui.screens.advertiser.*
import apps.projectegy.tikalert.ui.screens.auth.*
import apps.projectegy.tikalert.ui.screens.common.*
import apps.projectegy.tikalert.ui.screens.promotion.*
import apps.projectegy.tikalert.ui.screens.public.*
import apps.projectegy.tikalert.ui.screens.storage.*
import apps.projectegy.tikalert.ui.screens.store.*
import apps.projectegy.tikalert.ui.screens.streamer.*
import apps.projectegy.tikalert.ui.screens.supporter.*

@Composable
fun TikAlertNavigation(
    videoOverlayManager: VideoOverlayManager,
    navController: NavHostController,
    startDestination: Screen = Screen.Login
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        // ========== Common/Auth Routes ==========
        composable<Screen.Login> {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home) {
                        popUpTo<Screen.Login> { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.ChooseUserType)
                }
            )
        }

        composable<Screen.ChooseUserType> {
            ChooseUserTypeScreen(navController = navController)
        }

        composable<Screen.StreamerRegister> {
            StreamerRegisterScreen(navController = navController)
        }

        composable<Screen.SupporterRegister> {
            SupporterRegisterScreen(navController = navController)
        }

        composable<Screen.AdvertiserRegister> {
            AdvertiserRegisterScreen(navController = navController)
        }

        composable<Screen.OtpVerification> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.OtpVerification>()
            OtpVerificationScreen(
                navController = navController,
                userId = args.userId,
                userType = args.userType
            )
        }

        composable<Screen.Home> {
            DashboardScreen()
        }

        composable<Screen.Alert> {
            AlertDisplayScreen()
        }

        composable<Screen.ForgotPassword> {
            ForgotPasswordScreen(navController = navController)
        }

        composable<Screen.ResetPassword> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.ResetPassword>()
            ResetPasswordScreen(
                navController = navController,
                emailOrPhone = args.emailOrPhone,
                otpCode = args.otpCode
            )
        }

        // ========== Streamer Module Routes ==========
        composable<Screen.StreamerDashboard> {
            StreamerDashboardScreen(navController = navController)
        }

        composable<Screen.StreamerProfile> {
            StreamerProfileScreen(navController = navController)
        }

        composable<Screen.StreamerVideos> {
            StreamerVideosScreen(navController = navController)
        }

        composable<Screen.StreamerVideoUpload> {
            StreamerVideoUploadScreen(navController = navController)
        }

        composable<Screen.StreamerVideoDetail> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.StreamerVideoDetail>()
            StreamerVideoDetailScreen(navController = navController, videoId = args.videoId)
        }

        composable<Screen.StreamerAlerts> {
            StreamerAlertsScreen(navController = navController)
        }

        composable<Screen.StreamerAlertConfig> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.StreamerAlertConfig>()
            StreamerAlertConfigScreen(navController = navController, alertId = args.alertId)
        }

        composable<Screen.StreamerAlertCreate> {
            StreamerAlertCreateScreen(navController = navController)
        }

        composable<Screen.StreamerGoals> {
            StreamerGoalsScreen(navController = navController)
        }

        composable<Screen.StreamerGoalConfig> {
            StreamerGoalConfigScreen(navController = navController)
        }

        composable<Screen.StreamerWallet> {
            StreamerWalletScreen(navController = navController)
        }

        composable<Screen.StreamerWithdrawal> {
            StreamerWithdrawalScreen(navController = navController)
        }

        composable<Screen.StreamerNotifications> {
            StreamerNotificationsScreen(navController = navController)
        }

        composable<Screen.StreamerPromotions> {
            StreamerPromotionsScreen(navController = navController)
        }

        composable<Screen.StreamerStorage> {
            StreamerStorageScreen(navController = navController)
        }

        composable<Screen.StreamerSettings> {
            StreamerSettingsScreen(navController = navController)
        }

        composable<Screen.StreamerLastSupporterWidget> {
            StreamerLastSupporterWidgetScreen(navController = navController)
        }

        // ========== Supporter Module Routes ==========
        composable<Screen.SupporterHome> {
            SupporterHomeScreen(navController = navController)
        }

        composable<Screen.SupporterProfile> {
            SupporterProfileScreen(navController = navController)
        }

        composable<Screen.SupporterWallet> {
            SupporterWalletScreen(navController = navController)
        }

        composable<Screen.SupporterWalletCharge> {
            SupporterWalletChargeScreen(navController = navController)
        }

        composable<Screen.SupporterHistory> {
            SupporterHistoryScreen(navController = navController)
        }

        composable<Screen.SupporterFavorites> {
            SupporterFavoritesScreen(navController = navController)
        }

        composable<Screen.SupporterSearch> {
            SupporterSearchScreen(navController = navController)
        }

        composable<Screen.StreamerPublicProfile> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.StreamerPublicProfile>()
            StreamerPublicProfileScreen(navController = navController, username = args.username)
        }

        composable<Screen.SupportStreamer> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.SupportStreamer>()
            SupportStreamerScreen(navController = navController, streamerId = args.streamerId)
        }

        // ========== Advertiser Module Routes ==========
        composable<Screen.AdvertiserDashboard> {
            AdvertiserDashboardScreen(navController = navController)
        }

        composable<Screen.AdvertiserProfile> {
            AdvertiserProfileScreen(navController = navController)
        }

        composable<Screen.AdvertiserVideos> {
            AdvertiserVideosScreen(navController = navController)
        }

        composable<Screen.AdvertiserVideoDetail> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.AdvertiserVideoDetail>()
            AdvertiserVideoDetailScreen(navController = navController, videoId = args.videoId)
        }

        composable<Screen.AdvertiserWallet> {
            AdvertiserWalletScreen(navController = navController)
        }

        composable<Screen.AdvertiserWithdrawal> {
            AdvertiserWithdrawalScreen(navController = navController)
        }

        // ========== Store Module Routes ==========
        composable<Screen.StoreCatalog> {
            StoreCatalogScreen(navController = navController)
        }

        composable<Screen.StoreVideoDetail> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.StoreVideoDetail>()
            StoreVideoDetailScreen(navController = navController, videoId = args.videoId)
        }

        composable<Screen.StoreCart> {
            StoreCartScreen(navController = navController)
        }

        composable<Screen.StoreCheckout> {
            StoreCheckoutScreen(navController = navController)
        }

        composable<Screen.StoreOrders> {
            StoreOrdersScreen(navController = navController)
        }

        composable<Screen.StoreOrderDetail> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.StoreOrderDetail>()
            StoreOrderDetailScreen(navController = navController, orderId = args.orderId)
        }

        composable<Screen.OwnedVideos> {
            OwnedVideosScreen(navController = navController)
        }

        composable<Screen.GiftAlertQueue> {
            GiftAlertQueueScreen(navController = navController)
        }

        // ========== Promotion Module Routes ==========
        composable<Screen.PromotionRequest> {
            PromotionRequestScreen(navController = navController)
        }

        composable<Screen.PromotionPayment> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.PromotionPayment>()
            PromotionPaymentScreen(navController = navController, requestId = args.requestId)
        }

        composable<Screen.MyPromotionRequests> {
            MyPromotionRequestsScreen(navController = navController)
        }

        // ========== Public/Home Routes ==========
        composable<Screen.PublicHome> {
            PublicHomeScreen(navController = navController)
        }

        composable<Screen.Leaderboard> {
            LeaderboardScreen(navController = navController)
        }

        composable<Screen.SearchStreamers> {
            StreamerSearchScreen(navController = navController)
        }

        composable<Screen.FeaturedStreamers> {
            FeaturedStreamersScreen(navController = navController)
        }

        composable<Screen.Announcements> {
            AnnouncementsScreen(navController = navController)
        }

        // ========== Storage Module Routes ==========
        composable<Screen.StoragePlans> {
            StoragePlansScreen(navController = navController)
        }

        composable<Screen.StorageOrders> {
            StorageOrdersScreen(navController = navController)
        }

        // ========== Alert Display Route ==========
        composable<Screen.AlertDisplay> { backStackEntry ->
            val args = backStackEntry.toRoute<Screen.AlertDisplay>()
            StreamerAlertDisplayScreen(
                navController = navController,
                streamerId = args.streamerId,
                videoOverlayManager = videoOverlayManager
            )
        }

        // ========== Settings & About Routes ==========
        composable<Screen.Settings> {
            SettingsScreen(navController = navController)
        }

        composable<Screen.About> {
            AboutScreen(navController = navController)
        }

        composable<Screen.Terms> {
            TermsScreen(navController = navController)
        }

        composable<Screen.Privacy> {
            PrivacyScreen(navController = navController)
        }

        composable<Screen.Contact> {
            ContactScreen(navController = navController)
        }
    }
}