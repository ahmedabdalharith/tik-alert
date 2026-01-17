package apps.projectegy.tikalert.data.remote


object BaseUrl {
    const val BASE_URL = "https://tikalert.premiumasp.net"

    // Endpoints
    object Endpoints {
        // Auth
        const val STREAMER_REGISTER = "/api/auth/streamer/register"
        const val STREAMER_LOGIN = "/api/auth/streamer/login"
        const val SUPPORTER_REGISTER = "/api/auth/supporter/register"
        const val SUPPORTER_LOGIN = "/api/auth/supporter/login"
        const val VERIFY_OTP = "/api/auth/streamer/verify-otp"
        const val RESEND_OTP = "/api/auth/streamer/resend-otp"
        const val FORGOT_PASSWORD = "/api/auth/streamer/forgot-password"
        const val RESET_PASSWORD = "/api/auth/streamer/reset-password"

        // Streamer
        const val STREAMER_PROFILE = "/api/Streamer/myprofile"
        const val UPDATE_STREAMER_PROFILE = "/api/Streamer/profile"
        const val STREAMER_DASHBOARD_30DAYS = "/api/streamer/dashboard/last-30-days"
        const val STREAMER_ACHIEVEMENTS = "/api/streamer/dashboard/achievements"
        const val STREAMER_WALLET_TRANSACTIONS = "/api/Streamer/wallet-transactions"
        const val STREAMER_WITHDRAWAL = "/api/Streamer/withdrawal"
        const val STREAMER_WITHDRAWALS = "/api/Streamer/withdrawals"

        // Supporter
        const val SUPPORTER_PROFILE = "/api/Supporter/profile"
        const val UPDATE_SUPPORTER_PROFILE = "/api/Supporter/profile"
        const val SUPPORTER_WALLET_BALANCE = "/api/Supporter/wallet/balance"
        const val SUPPORTER_WALLET_TRANSACTIONS = "/api/Supporter/wallet/transactions"
        const val SUPPORTER_WALLET_CHARGE = "/api/Supporter/wallet/charge"
        const val SUPPORTER_SUPPORT = "/api/Supporter/support"
        const val SUPPORTER_SUPPORTS = "/api/Supporter/supports"
        const val SUPPORTER_STATS = "/api/Supporter/stats"
        const val SUPPORTER_FAVORITE_STREAMERS = "/api/Supporter/favorite-streamers"

        // Videos
        const val STREAMER_VIDEOS = "/api/StreamerVideo"
        const val STREAMER_VIDEO_BY_ID = "/api/StreamerVideo/{id}"
        const val UPLOAD_VIDEO = "/api/StreamerVideo"
        const val DELETE_VIDEO = "/api/StreamerVideo/{id}"
        const val TOGGLE_VIDEO_ACTIVE = "/api/StreamerVideo/{id}/toggle-active"
        const val STORAGE_INFO = "/api/StreamerVideo/storage-info"

        // Alerts
        const val ALERTS = "/api/StreamerAlert"
        const val ALERT_BY_ID = "/api/StreamerAlert/{id}"
        const val TOGGLE_ALERT = "/api/StreamerAlert/{id}/toggle"
        const val ALERT_OPTIONS = "/api/StreamerAlert/options"
        const val ALERT_CATEGORIES = "/api/StreamerAlert/categories-with-videos"

        // Goals
        const val GOALS = "/api/StreamerGoal"
        const val GOAL_BY_ID = "/api/StreamerGoal/{id}"
        const val GOAL_CONFIG = "/api/Streamer/goal/config"
        const val RESET_GOAL = "/api/Streamer/goal/reset"
        const val GOAL_HISTORY = "/api/Streamer/goal/history"

        // Leaderboard
        const val TOP_SUPPORTERS = "/api/Leaderboard/top-supporters"
        const val TOP_SUPPORTERS_MONTHLY = "/api/Leaderboard/top-supporters/monthly"
        const val TOP_STREAMERS = "/api/Leaderboard/top-streamers"
        const val TOP_STREAMERS_MONTHLY = "/api/Leaderboard/top-streamers/monthly"
        const val LATEST_SUPPORTS = "/api/Leaderboard/latest-supports"

        // Public
        const val HERO = "/api/Public/hero"
        const val FEATURED_STREAMERS = "/api/Public/featured-streamers"
        const val SEARCH_STREAMERS = "/api/Public/search-streamers"

        // Store
        const val STORE_CATEGORIES = "/api/Store/categories"
        const val STORE_VIDEOS = "/api/Store/videos"
        const val STORE_VIDEO_BY_ID = "/api/Store/videos/{id}"
        const val STORE_CART = "/api/Store/cart"
        const val STORE_ADD_TO_CART = "/api/Store/cart/add"
        const val STORE_ORDERS = "/api/Store/orders"

        // Storage Plans
        const val STORAGE_PLANS = "/api/Storage/plans"
        const val MY_STORAGE = "/api/Storage/my-storage"
        const val STORAGE_ORDERS = "/api/Storage/orders"

        // Announcements
        const val ACTIVE_ANNOUNCEMENTS = "/api/Announcement/active"

        // Home Videos
        const val HOME_VIDEOS = "/api/public/home-videos"
    }
}
