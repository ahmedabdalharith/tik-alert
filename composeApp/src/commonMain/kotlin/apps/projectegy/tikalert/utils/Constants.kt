package apps.projectegy.tikalert.utils

/**
 * Constants - Application-wide constants
 */
object Constants {

    /**
     * Application Information
     */
    object App {
        const val NAME = "TikAlert"
        const val VERSION = "1.0.0"
        const val VERSION_CODE = 1

    }

    /**
     * Network Configuration
     */
    object Network {
        // Timeouts
        const val REQUEST_TIMEOUT_MILLIS = 30_000L  // 30 seconds
        const val CONNECT_TIMEOUT_SECONDS = 30L      // 30 seconds
        const val READ_TIMEOUT_SECONDS = 30L         // 30 seconds

        // Retry
        const val MAX_RETRY_ATTEMPTS = 3
        const val RETRY_DELAY_MILLIS = 1000L


        // Content Types
        const val CONTENT_TYPE_JSON = "application/json"
        const val CONTENT_TYPE_MULTIPART = "multipart/form-data"

        // Response Codes
        const val HTTP_OK = 200
        const val HTTP_CREATED = 201
        const val HTTP_NO_CONTENT = 204
        const val HTTP_BAD_REQUEST = 400
        const val HTTP_UNAUTHORIZED = 401
        const val HTTP_FORBIDDEN = 403
        const val HTTP_NOT_FOUND = 404
        const val HTTP_TIMEOUT = 408
        const val HTTP_TOO_MANY_REQUESTS = 429
        const val HTTP_INTERNAL_ERROR = 500
        const val HTTP_SERVICE_UNAVAILABLE = 503
    }

    /**
     * Storage Keys (for SettingsManager)
     */
    object StorageKeys {
        // Authentication
        const val AUTH_TOKEN = "auth_token"
        const val REFRESH_TOKEN = "refresh_token"
        const val USER_ID = "user_id"
        const val USER_TYPE = "user_type" // "streamer" or "supporter"
        const val USERNAME = "username"
        const val FULL_NAME = "full_name"
        const val EMAIL = "email"
        const val PHONE = "phone"
        const val AVATAR_URL = "avatar_url"
        const val IS_VERIFIED = "is_verified"
        const val IS_LOGGED_IN = "is_logged_in"
        const val ADVERTISER_ID = "advertiser_id"
        const val ADVERTISER_TOKEN = "advertiser_token"


        // App Preferences
        const val THEME_MODE = "theme_mode"
        const val LANGUAGE = "language"
        const val NOTIFICATIONS_ENABLED = "notifications_enabled"
        const val SOUND_ENABLED = "sound_enabled"

        // Onboarding
        const val ONBOARDING_COMPLETED = "onboarding_completed"
        const val FIRST_LAUNCH = "first_launch"

        // Cache
        const val WALLET_BALANCE = "wallet_balance"
        const val LAST_SYNC_TIME = "last_sync_time"
    }

    /**
     * Default Values
     */
    object Defaults {
        const val THEME_MODE = "system" // "light", "dark", "system"
        const val LANGUAGE = "en"
        const val PAGE_SIZE = 20
        const val ITEMS_PER_PAGE = 10
        const val MAX_VIDEO_SIZE_MB = 100
        const val MAX_IMAGE_SIZE_MB = 5
        const val VIDEO_CHUNK_SIZE = 1024 * 1024 // 1MB chunks for upload
    }

    /**
     * Validation Rules
     */
    object Validation {
        // Username
        const val USERNAME_MIN_LENGTH = 3
        const val USERNAME_MAX_LENGTH = 30
        const val USERNAME_PATTERN = "^[a-zA-Z0-9_]+$"

        // Password
        const val PASSWORD_MIN_LENGTH = 8
        const val PASSWORD_MAX_LENGTH = 128

        // Name
        const val NAME_MIN_LENGTH = 2
        const val NAME_MAX_LENGTH = 100

        // Email
        const val EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"

        // Phone
        const val PHONE_MIN_LENGTH = 10
        const val PHONE_MAX_LENGTH = 15

        // OTP
        const val OTP_LENGTH = 6

        // Amount
        const val MIN_SUPPORT_AMOUNT = 1.0
        const val MAX_SUPPORT_AMOUNT = 10000.0
        const val MIN_WITHDRAWAL_AMOUNT = 50.0
    }

    /**
     * File Types
     */
    object FileTypes {
        // Video
        val VIDEO_EXTENSIONS = listOf("mp4", "mov", "avi", "mkv")
        val VIDEO_MIME_TYPES = listOf(
            "video/mp4",
            "video/quicktime",
            "video/x-msvideo",
            "video/x-matroska"
        )

        // Image
        val IMAGE_EXTENSIONS = listOf("jpg", "jpeg", "png", "gif", "webp")
        val IMAGE_MIME_TYPES = listOf(
            "image/jpeg",
            "image/png",
            "image/gif",
            "image/webp"
        )

        // Audio
        val AUDIO_EXTENSIONS = listOf("mp3", "wav", "m4a", "aac")
        val AUDIO_MIME_TYPES = listOf(
            "audio/mpeg",
            "audio/wav",
            "audio/mp4",
            "audio/aac"
        )
    }

    /**
     * Animation Durations (milliseconds)
     */
    object Animation {
        const val SHORT = 150
        const val MEDIUM = 300
        const val LONG = 500
        const val EXTRA_LONG = 1000
    }

    /**
     * UI Constants
     */
    object UI {
        // Padding
        const val PADDING_SMALL = 8
        const val PADDING_MEDIUM = 16
        const val PADDING_LARGE = 24
        const val PADDING_EXTRA_LARGE = 32

        // Corner Radius
        const val CORNER_RADIUS_SMALL = 4
        const val CORNER_RADIUS_MEDIUM = 8
        const val CORNER_RADIUS_LARGE = 16
        const val CORNER_RADIUS_EXTRA_LARGE = 24

        // Icon Size
        const val ICON_SIZE_SMALL = 16
        const val ICON_SIZE_MEDIUM = 24
        const val ICON_SIZE_LARGE = 32
        const val ICON_SIZE_EXTRA_LARGE = 48

        // Image Size
        const val AVATAR_SIZE_SMALL = 32
        const val AVATAR_SIZE_MEDIUM = 48
        const val AVATAR_SIZE_LARGE = 64
        const val AVATAR_SIZE_EXTRA_LARGE = 96

        // List
        const val LIST_ITEM_HEIGHT = 72
        const val DIVIDER_THICKNESS = 1
    }

    /**
     * Date & Time Formats
     */
    object DateFormat {
        const val DATE_TIME_FULL = "yyyy-MM-dd HH:mm:ss"
        const val DATE_TIME_SHORT = "dd/MM/yyyy HH:mm"
        const val DATE_ONLY = "dd/MM/yyyy"
        const val TIME_ONLY = "HH:mm"
        const val DATE_TIME_API = "yyyy-MM-dd'T'HH:mm:ss'Z'"
        const val MONTH_YEAR = "MMMM yyyy"
    }

    /**
     * Regex Patterns
     */
    object Patterns {
        const val EMAIL = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        const val PHONE = "^[0-9]{10,15}$"
        const val USERNAME = "^[a-zA-Z0-9_]{3,30}$"
        const val URL = "^(https?://)?(www\\.)?[-a-zA-Z0-9@:%._+~#=]{1,256}\\.[a-zA-Z0-9()]{1,6}\\b([-a-zA-Z0-9()@:%_+.~#?&/=]*)$"
        const val TIKTOK_URL = "^(https?://)?(www\\.)?(tiktok\\.com|vm\\.tiktok\\.com)/@?[a-zA-Z0-9._-]+/?.*$"
    }

    /**
     * Cache Settings
     */
    object Cache {
        const val MAX_AGE_SECONDS = 3600 // 1 hour
        const val MAX_STALE_SECONDS = 86400 // 24 hours
        const val MAX_SIZE_MB = 50
    }

    /**
     * Pagination
     */
    object Pagination {
        const val DEFAULT_PAGE = 1
        const val DEFAULT_PAGE_SIZE = 20
        const val MIN_PAGE_SIZE = 5
        const val MAX_PAGE_SIZE = 100
    }

    /**
     * Currency
     */
    object Currency {
        const val EGP_SYMBOL = "EGP"
        const val USD_SYMBOL = "USD"
        const val DEFAULT_CURRENCY = EGP_SYMBOL
    }

    /**
     * Social Media
     */
    object SocialMedia {
        const val TIKTOK_BASE_URL = "https://www.tiktok.com"
        const val TIKTOK_PROFILE_PREFIX = "@"
    }

    /**
     * Notification Channels
     */
    object NotificationChannels {
        const val CHANNEL_SUPPORT = "support_notifications"
        const val CHANNEL_WITHDRAWAL = "withdrawal_notifications"
        const val CHANNEL_GOAL = "goal_notifications"
        const val CHANNEL_SYSTEM = "system_notifications"
    }

    /**
     * Deep Links
     */
    object DeepLinks {
        const val SCHEME = "tikalert"
        const val HOST = "app"
        const val STREAMER_PROFILE = "$SCHEME://$HOST/streamer"
        const val SUPPORTER_PROFILE = "$SCHEME://$HOST/supporter"
        const val SUPPORT_STREAMER = "$SCHEME://$HOST/support"
        const val VIDEO_DETAIL = "$SCHEME://$HOST/video"
    }

    /**
     * Error Messages
     */
    object ErrorMessages {
        const val NETWORK_ERROR = "Network error. Please check your connection."
        const val SERVER_ERROR = "Server error. Please try again later."
        const val UNAUTHORIZED = "Session expired. Please login again."
        const val INVALID_INPUT = "Invalid input. Please check your data."
        const val UNKNOWN_ERROR = "An unexpected error occurred."
    }

    /**
     * Success Messages
     */
    object SuccessMessages {
        const val LOGIN_SUCCESS = "Login successful!"
        const val REGISTER_SUCCESS = "Registration successful!"
        const val UPDATE_SUCCESS = "Updated successfully!"
        const val DELETE_SUCCESS = "Deleted successfully!"
        const val UPLOAD_SUCCESS = "Upload successful!"
    }
}