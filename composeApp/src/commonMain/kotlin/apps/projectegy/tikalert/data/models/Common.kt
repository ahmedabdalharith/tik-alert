package apps.projectegy.tikalert.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse<T>(
    @SerialName("isSuccess")
    val isSuccess: Boolean,
    @SerialName("data")
    val data: T? = null,
    @SerialName("error")
    val errorCode: ErrorCode? = null,
    @SerialName("errorMessages")
    val errorMessages: List<String>? = null
)

@Serializable
enum class ErrorCode {
    NONE,
    VALIDATION_ERROR,
    AUTHENTICATION_REQUIRED,
    UNAUTHORIZED,
    FORBIDDEN,
    NOT_FOUND,
    CONFLICT,
    INTERNAL_SERVER_ERROR,
    SERVICE_UNAVAILABLE,
    INVALID_CREDENTIALS,
    ACCOUNT_LOCKED,
    ACCOUNT_SUSPENDED,
    EMAIL_NOT_VERIFIED,
    PHONE_NOT_VERIFIED,
    INSUFFICIENT_BALANCE,
    INVALID_AMOUNT,
    WITHDRAWAL_FAILED,
    PAYMENT_FAILED,
    VIDEO_UPLOAD_FAILED,
    INVALID_FILE_TYPE,
    FILE_TOO_LARGE,
    INVALID_VIDEO_DURATION,
    STREAMER_NOT_FOUND,
    SUPPORTER_NOT_FOUND,
    TRANSACTION_NOT_FOUND,
    INVALID_OTP,
    OTP_EXPIRED,
    OTP_LIMIT_EXCEEDED,
    USERNAME_TAKEN,
    EMAIL_TAKEN,
    PHONE_TAKEN,
    INVALID_USERNAME,
    INVALID_EMAIL,
    INVALID_PHONE,
    INVALID_PASSWORD,
    PASSWORD_MISMATCH,
    WEAK_PASSWORD,
    INVALID_RESET_CODE,
    RESET_CODE_EXPIRED,
    INVALID_VERIFICATION_CODE,
    VERIFICATION_CODE_EXPIRED,
    TERMS_NOT_ACCEPTED,
    INVALID_WITHDRAWAL_METHOD,
    MINIMUM_WITHDRAWAL_NOT_MET,
    PENDING_WITHDRAWAL_EXISTS,
    GOAL_NOT_FOUND,
    GOAL_ALREADY_ACHIEVED,
    INVALID_GOAL_TYPE,
    ALERT_NOT_FOUND,
    VIDEO_NOT_FOUND,
    CATEGORY_NOT_FOUND,
    INVALID_ALERT_TYPE,
    INVALID_PAYMENT_METHOD,
    COUPON_INVALID,
    COUPON_EXPIRED,
    COUPON_LIMIT_EXCEEDED,
    STORAGE_LIMIT_EXCEEDED,
    PLAN_NOT_FOUND,
    ORDER_NOT_FOUND,
    CART_EMPTY,
    PROMOTION_NOT_FOUND,
    PROMOTION_REJECTED,
    LIVE_SESSION_NOT_FOUND,
    WIDGET_SETTINGS_NOT_FOUND,
    ANNOUNCEMENT_NOT_FOUND,
    HOME_VIDEO_NOT_FOUND
}

@Serializable
enum class CurrencyType {
    EGP,
    USD
}

@Serializable
enum class WithdrawalMethod {
    VODAFONE_CASH,
    BANK_TRANSFER
}

@Serializable
enum class WithdrawalStatus {
    PENDING,
    APPROVED,
    REJECTED,
    COMPLETED
}

@Serializable
enum class PaymentMethodType {
    WALLET,
    FAWATERAK
}

@Serializable
enum class OrderStatus {
    PENDING,
    PAID,
    PROCESSING,
    COMPLETED,
    CANCELLED
}

@Serializable
enum class SupporterStatus {
    ACTIVE,
    INACTIVE,
    SUSPENDED,
    BANNED
}

@Serializable
enum class AlertType {
    DONATION,
    GOAL_MONETARY,
    GOAL_FOLLOWERS,
    GOAL_LIKES
}

@Serializable
enum class AlertCurrency {
    EGP,
    USD
}

@Serializable
enum class AlertPosition {
    TOP_LEFT,
    TOP_CENTER,
    TOP_RIGHT,
    MIDDLE_LEFT,
    MIDDLE_CENTER,
    MIDDLE_RIGHT,
    BOTTOM_LEFT,
    BOTTOM_CENTER,
    BOTTOM_RIGHT
}

@Serializable
enum class AnimationType {
    NONE,
    FADE_IN,
    SLIDE_IN,
    BOUNCE,
    ZOOM_IN,
    ROTATE,
    FLIP,
    SHAKE,
    PULSE,
    SWING
}

@Serializable
enum class AlertEventStatus {
    PENDING,
    PLAYED,
    SKIPPED,
    FAILED
}

@Serializable
enum class StreamerVideoSource {
    UPLOADED,
    STORE_PURCHASED,
    ADMIN_UPLOADED
}

@Serializable
enum class CouponScope {
    ALL,
    STORAGE,
    STORE
}

@Serializable
data class PaginatedResponse<T>(
    val items: List<T>,
    val totalCount: Int,
    val page: Int,
    val pageSize: Int,
    val totalPages: Int
)