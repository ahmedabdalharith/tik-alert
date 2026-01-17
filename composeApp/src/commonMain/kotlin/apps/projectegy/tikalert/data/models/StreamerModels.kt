package apps.projectegy.tikalert.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class StreamerRegisterRequest(
    @SerialName("fullName")
    val fullName: String,
    @SerialName("username")
    val username: String,
    @SerialName("whatsAppNumber")
    val whatsAppNumber: String,
    @SerialName("email")
    val email: String,
    @SerialName("password")
    val password: String,
    @SerialName("confirmPassword")
    val confirmPassword: String,
    @SerialName("acceptTerms")
    val acceptTerms: Boolean,
    @SerialName("description")
    val description: String? = null,
    @SerialName("tikTokLink")
    val tikTokLink: String
)

@Serializable
data class StreamerLoginRequest(
    @SerialName("usernameOrEmailOrPhone")
    val usernameOrEmailOrPhone: String,
    @SerialName("password")
    val password: String
)

@Serializable
data class StreamerAuthResponse(
    @SerialName("token")
    val token: String,
    @SerialName("refreshToken")
    val refreshToken: String?, // nullable as API returns null
    @SerialName("expiresAt")
    val expiresAt: String,
    @SerialName("userType")
    val userType: Int,
    @SerialName("user")
    val user: StreamerAuthUser
)

@Serializable
data class StreamerAuthUser(
    @SerialName("id")
    val id: String,
    @SerialName("username")
    val username: String,
    @SerialName("displayName")
    val displayName: String,
    @SerialName("email")
    val email: String,
    @SerialName("phoneNumber")
    val phoneNumber: String?,
    @SerialName("profileImageUrl")
    val profileImageUrl: String,
    @SerialName("isAdmin")
    val isAdmin: Boolean,
    @SerialName("kycStatus")
    val kycStatus: Int,
    @SerialName("kycStatusName")
    val kycStatusName: String,
    @SerialName("kycRejectionReason")
    val kycRejectionReason: String?,
    @SerialName("isPhoneVerified")
    val isPhoneVerified: Boolean,
    @SerialName("isEmailVerified")
    val isEmailVerified: Boolean,
    @SerialName("needsReverification")
    val needsReverification: Boolean,
    @SerialName("reverificationDeadline")
    val reverificationDeadline: String?,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("isActive")
    val isActive: Boolean
)

// =======================
// Profile Models
// =======================

@Serializable
data class StreamerProfileDto(
    @SerialName("id")
    val id: String,
    @SerialName("username")
    val username: String,
    @SerialName("displayName")
    val displayName: String,
    @SerialName("email")
    val email: String,
    @SerialName("phoneNumber")
    val phoneNumber: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("profileImageUrl")
    val profileImageUrl: String?,
    @SerialName("tikTokLink")
    val tikTokLink: String?,
    @SerialName("walletBalance")
    val walletBalance: Double,
    @SerialName("totalEarnings")
    val totalEarnings: Double,
    @SerialName("commissionPercentage")
    val commissionPercentage: Double,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("isVerified")
    val isVerified: Boolean,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("lastLoginAt")
    val lastLoginAt: String?
)

@Serializable
data class UpdateStreamerProfileRequest(
    @SerialName("userName")
    val userName: String? = null,
    @SerialName("displayName")
    val displayName: String? = null,
    @SerialName("email")
    val email: String? = null,
    @SerialName("phoneNumber")
    val phoneNumber: String? = null,
    @SerialName("description")
    val description: String? = null,
    @SerialName("commissionPercentage")
    val commissionPercentage: Double? = null,
    @SerialName("tikTokLink")
    val tikTokLink: String? = null
)

// =======================
// Dashboard Models
// =======================

@Serializable
data class StreamerLast30DaysStatsDto(
    @SerialName("totalAmountLast30Days")
    val totalAmountLast30Days: Double,
    @SerialName("totalAlertsLast30Days")
    val totalAlertsLast30Days: Int,
    @SerialName("uniqueSupportersLast30Days")
    val uniqueSupportersLast30Days: Int
)

@Serializable
data class StreamerAchievementsDto(
    @SerialName("season")
    val season: AchievementSeasonDto,
    @SerialName("achievements")
    val achievements: List<AchievementProgressDto>
)

@Serializable
data class AchievementSeasonDto(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val name: String,
    @SerialName("startDate")
    val startDate: String,
    @SerialName("endDate")
    val endDate: String
)

@Serializable
data class AchievementProgressDto(
    @SerialName("code")
    val code: String,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String,
    @SerialName("icon")
    val icon: String,
    @SerialName("targetValue")
    val targetValue: Double,
    @SerialName("currentValue")
    val currentValue: Double,
    @SerialName("isAchieved")
    val isAchieved: Boolean,
    @SerialName("achievedAt")
    val achievedAt: String?
)

// =======================
// Withdrawal Models
// =======================

@Serializable
data class WithdrawalRequestDto(
    @SerialName("amount")
    val amount: Double,
    @SerialName("phoneNumber")
    val phoneNumber: String? = null,
    @SerialName("reason")
    val reason: String? = null,
    @SerialName("withdrawalMethod")
    val withdrawalMethod: WithdrawalMethod
)

@Serializable
data class WithdrawalDto(
    @SerialName("id")
    val id: Int,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("amount")
    val amount: Double,
    @SerialName("status")
    val status: WithdrawalStatus,
    @SerialName("withdrawalMethod")
    val withdrawalMethod: WithdrawalMethod,
    @SerialName("phoneNumber")
    val phoneNumber: String?,
    @SerialName("reason")
    val reason: String?,
    @SerialName("requestedAt")
    val requestedAt: String,
    @SerialName("processedAt")
    val processedAt: String?,
    @SerialName("notes")
    val notes: String?
)

// =======================
// Wallet Transaction Models
// =======================

@Serializable
data class WalletTransactionDto(
    @SerialName("id")
    val id: Long,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("amount")
    val amount: Double,
    @SerialName("type")
    val type: WalletTransactionType,
    @SerialName("description")
    val description: String,
    @SerialName("balanceAfter")
    val balanceAfter: Double,
    @SerialName("referenceId")
    val referenceId: String?,
    @SerialName("createdOn")
    val createdOn: String
)

@Serializable
enum class WalletTransactionType {
    @SerialName("DEPOSIT") DEPOSIT,
    @SerialName("WITHDRAWAL") WITHDRAWAL,
    @SerialName("COMMISSION") COMMISSION,
    @SerialName("REFUND") REFUND,
    @SerialName("ADJUSTMENT") ADJUSTMENT,
    @SerialName("SUPPORT_RECEIVED") SUPPORT_RECEIVED
}

// =======================
// Notification Models
// =======================

@Serializable
data class NotificationDto(
    @SerialName("id")
    val id: Long,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("title")
    val title: String,
    @SerialName("message")
    val message: String,
    @SerialName("type")
    val type: NotificationType,
    @SerialName("isRead")
    val isRead: Boolean,
    @SerialName("createdOn")
    val createdOn: String,
    @SerialName("data")
    val data: Map<String, String>?
)

@Serializable
enum class NotificationType {
    @SerialName("SUPPORT_RECEIVED") SUPPORT_RECEIVED,
    @SerialName("WITHDRAWAL_APPROVED") WITHDRAWAL_APPROVED,
    @SerialName("WITHDRAWAL_REJECTED") WITHDRAWAL_REJECTED,
    @SerialName("GOAL_ACHIEVED") GOAL_ACHIEVED,
    @SerialName("SYSTEM_ANNOUNCEMENT") SYSTEM_ANNOUNCEMENT,
    @SerialName("PROMOTION_REQUEST") PROMOTION_REQUEST
}

// =======================
// Live Session Models
// =======================

@Serializable
data class LiveSessionDto(
    @SerialName("id")
    val id: Long,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("startedAt")
    val startedAt: String,
    @SerialName("endedAt")
    val endedAt: String?,
    @SerialName("viewerCount")
    val viewerCount: Int?,
    @SerialName("likesCount")
    val likesCount: Int?,
    @SerialName("commentsCount")
    val commentsCount: Int?,
    @SerialName("totalEarnings")
    val totalEarnings: Double,
    @SerialName("isActive")
    val isActive: Boolean
)

@Serializable
data class LiveStatsDto(
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("isLive")
    val isLive: Boolean,
    @SerialName("currentViewers")
    val currentViewers: Int,
    @SerialName("totalLikes")
    val totalLikes: Int,
    @SerialName("totalComments")
    val totalComments: Int,
    @SerialName("sessionDuration")
    val sessionDuration: Long?,
    @SerialName("earnings")
    val earnings: Double
)

// =======================
// Password & Recovery Models
// =======================

@Serializable
data class ChangePasswordRequest(
    @SerialName("currentPassword")
    val currentPassword: String,
    @SerialName("newPassword")
    val newPassword: String,
    @SerialName("confirmPassword")
    val confirmPassword: String
)

@Serializable
data class ForgotPasswordRequest(
    @SerialName("emailOrPhone")
    val emailOrPhone: String
)

@Serializable
data class ResetPasswordRequest(
    @SerialName("code")
    val code: String,
    @SerialName("emailOrPhone")
    val emailOrPhone: String,
    @SerialName("newPassword")
    val newPassword: String,
    @SerialName("confirmPassword")
    val confirmPassword: String
)

// =======================
// OTP Models
// =======================

@Serializable
data class VerifyOtpRequest(
    @SerialName("code")
    val code: String
)

@Serializable
data class OtpSettingsDto(
    @SerialName("isOtpRequired")
    val isOtpRequired: Boolean,
    @SerialName("expiryMinutes")
    val expiryMinutes: Int,
    @SerialName("maxAttempts")
    val maxAttempts: Int
)

// =======================
// Verification Status Models
// =======================

@Serializable
data class VerificationStatusDto(
    @SerialName("isPhoneVerified")
    val isPhoneVerified: Boolean,
    @SerialName("isEmailVerified")
    val isEmailVerified: Boolean,
    @SerialName("isKycCompleted")
    val isKycCompleted: Boolean,
    @SerialName("kycStatus")
    val kycStatus: KycStatus,
    @SerialName("requiresReverification")
    val requiresReverification: Boolean,
    @SerialName("reverificationDeadline")
    val reverificationDeadline: String?
)

@Serializable
enum class KycStatus(val value: Int) {
    @SerialName("NOT_STARTED") NOT_STARTED(0),
    @SerialName("PENDING") PENDING(1),
    @SerialName("APPROVED") APPROVED(2),
    @SerialName("REJECTED") REJECTED(3),
    @SerialName("REQUIRES_UPDATE") REQUIRES_UPDATE(4)
}

@Serializable
data class AccessStatusDto(
    @SerialName("canAccess")
    val canAccess: Boolean,
    @SerialName("reason")
    val reason: String?,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("isSuspended")
    val isSuspended: Boolean,
    @SerialName("isBanned")
    val isBanned: Boolean
)
