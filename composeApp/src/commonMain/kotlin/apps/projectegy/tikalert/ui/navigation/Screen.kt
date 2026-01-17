package apps.projectegy.tikalert.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe navigation routes for TikAlert application
 * Using Kotlin Serialization for Compose Navigation 2.9+
 */
sealed interface Screen {
    
    // ========== Common/Auth ==========
    @Serializable
    data object Login : Screen
    
    @Serializable
    data object ChooseUserType : Screen
    
    @Serializable
    data object StreamerRegister : Screen
    
    @Serializable
    data object SupporterRegister : Screen
    
    @Serializable
    data object AdvertiserRegister : Screen
    
    @Serializable
    data class OtpVerification(val userId: String, val userType: String) : Screen
    
    @Serializable
    data object Alert : Screen
    
    @Serializable
    data object Home : Screen
    
    @Serializable
    data object Register : Screen
    
    @Serializable
    data object ForgotPassword : Screen
    
    @Serializable
    data class ResetPassword(val emailOrPhone: String, val otpCode: String) : Screen
    
    // ========== Streamer Module ==========
    @Serializable
    data object StreamerDashboard : Screen
    
    @Serializable
    data object StreamerProfile : Screen
    
    @Serializable
    data object StreamerVideos : Screen
    
    @Serializable
    data object StreamerVideoUpload : Screen
    
    @Serializable
    data class StreamerVideoDetail(val videoId: Int) : Screen
    
    @Serializable
    data object StreamerAlerts : Screen
    
    @Serializable
    data class StreamerAlertConfig(val alertId: Long) : Screen
    
    @Serializable
    data object StreamerAlertCreate : Screen
    
    @Serializable
    data object StreamerGoals : Screen
    
    @Serializable
    data object StreamerGoalConfig : Screen
    
    @Serializable
    data object StreamerWallet : Screen
    
    @Serializable
    data object StreamerWithdrawal : Screen
    
    @Serializable
    data object StreamerNotifications : Screen
    
    @Serializable
    data object StreamerPromotions : Screen
    
    @Serializable
    data object StreamerStorage : Screen
    
    @Serializable
    data object StreamerSettings : Screen
    
    @Serializable
    data object StreamerLastSupporterWidget : Screen
    
    // ========== Supporter Module ==========
    @Serializable
    data object SupporterHome : Screen
    
    @Serializable
    data object SupporterProfile : Screen
    
    @Serializable
    data object SupporterWallet : Screen
    
    @Serializable
    data object SupporterWalletCharge : Screen
    
    @Serializable
    data object SupporterHistory : Screen
    
    @Serializable
    data object SupporterFavorites : Screen
    
    @Serializable
    data object SupporterSearch : Screen
    
    @Serializable
    data class StreamerPublicProfile(val username: String) : Screen
    
    @Serializable
    data class SupportStreamer(val streamerId: String) : Screen
    
    // ========== Advertiser Module ==========
    @Serializable
    data object AdvertiserDashboard : Screen
    
    @Serializable
    data object AdvertiserProfile : Screen
    
    @Serializable
    data object AdvertiserVideos : Screen
    
    @Serializable
    data class AdvertiserVideoDetail(val videoId: Long) : Screen
    
    @Serializable
    data object AdvertiserWallet : Screen
    
    @Serializable
    data object AdvertiserWithdrawal : Screen
    
    // ========== Store Module ==========
    @Serializable
    data object StoreCatalog : Screen
    
    @Serializable
    data class StoreVideoDetail(val videoId: Long) : Screen
    
    @Serializable
    data object StoreCart : Screen
    
    @Serializable
    data object StoreCheckout : Screen
    
    @Serializable
    data object StoreOrders : Screen
    
    @Serializable
    data class StoreOrderDetail(val orderId: Long) : Screen
    
    @Serializable
    data object OwnedVideos : Screen
    
    @Serializable
    data object GiftAlertQueue : Screen
    
    // ========== Promotion Module ==========
    @Serializable
    data object PromotionRequest : Screen
    
    @Serializable
    data class PromotionPayment(val requestId: Long) : Screen
    
    @Serializable
    data object MyPromotionRequests : Screen
    
    // ========== Public/Home ==========
    @Serializable
    data object PublicHome : Screen
    
    @Serializable
    data object Leaderboard : Screen
    
    @Serializable
    data object SearchStreamers : Screen
    
    @Serializable
    data object FeaturedStreamers : Screen
    
    @Serializable
    data object Announcements : Screen
    
    // ========== Storage Module ==========
    @Serializable
    data object StoragePlans : Screen
    
    @Serializable
    data object StorageOrders : Screen
    
    // ========== Alert Display ==========
    @Serializable
    data class AlertDisplay(val streamerId: String) : Screen
    
    // ========== Settings & About ==========
    @Serializable
    data object Settings : Screen
    
    @Serializable
    data object About : Screen
    
    @Serializable
    data object Terms : Screen
    
    @Serializable
    data object Privacy : Screen
    
    @Serializable
    data object Contact : Screen
}
