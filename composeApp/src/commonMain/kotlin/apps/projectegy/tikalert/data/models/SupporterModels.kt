package apps.projectegy.tikalert.data.models

import kotlinx.serialization.Serializable

// Auth Models
@Serializable
data class SupporterRegisterRequest(
    val fullName: String,
    val email: String? = null,
    val phoneNumber: String? = null,
    val phoneCountryCode: String? = null,
    val password: String,
    val confirmPassword: String,
    val acceptTerms: Boolean
)

@Serializable
data class SupporterLoginRequest(
    val emailOrPhone: String,
    val password: String
)

@Serializable
data class SupporterAuthResponse(
    val supporterId: String,
    val fullName: String,
    val email: String?,
    val phoneNumber: String?,
    val token: String,
    val refreshToken: String,
    val requiresOtp: Boolean = false,
    val isVerified: Boolean = false
)

// Profile Models
@Serializable
data class SupporterProfileDto(
    val id: String,
    val fullName: String,
    val email: String?,
    val phoneNumber: String?,
    val avatarUrl: String?,
    val status: SupporterStatus,
    val isPhoneVerified: Boolean,
    val isEmailVerified: Boolean,
    val walletBalance: Double,
    val isPublicInLeaderboards: Boolean,
    val createdAt: String
)

@Serializable
data class UpdateSupporterProfileRequest(
    val fullName: String? = null
)

@Serializable
data class UpdateLeaderboardVisibilityRequest(
    val isPublicInLeaderboards: Boolean
)

// Wallet Models
@Serializable
data class WalletBalanceDto(
    val balance: Double,
    val currency: String
)

@Serializable
data class ChargeWalletRequest(
    val amount: Double,
    val paymentMethodId: Int,
    val phoneNumber: String? = null
)

@Serializable
data class ChargeWalletResponse(
    val isSuccess: Boolean,
    val paymentUrl: String?,
    val paymentCode: String?,
    val invoiceId: String?,
    val message: String?
)

@Serializable
data class WalletTransactionHistoryDto(
    val transactions: List<SupporterWalletTransactionDto>,
    val totalCount: Int,
    val page: Int,
    val pageSize: Int,
    val currentBalance: Double
)

@Serializable
data class SupporterWalletTransactionDto(
    val id: Long,
    val type: SupporterWalletTransactionType,
    val typeText: String,
    val amount: Double,
    val description: String,
    val balanceAfter: Double,
    val referenceId: String?,
    val referenceType: String?,
    val streamerId: String?,
    val streamerName: String?,
    val createdOn: String
)

@Serializable
enum class SupporterWalletTransactionType {
    DEPOSIT,
    WITHDRAWAL,
    SUPPORT,
    REFUND,
    ADJUSTMENT,
    COMMISSION
}

// Support Models
@Serializable
data class SupportFromWalletRequest(
    val streamerId: String,
    val amount: Double,
    val message: String? = null,
    val displayName: String? = null
)

@Serializable
data class SupportResponse(
    val isSuccess: Boolean,
    val transactionId: Long?,
    val newWalletBalance: Double?,
    val message: String?,
    val streamerName: String?
)

@Serializable
data class SupportHistoryListDto(
    val supports: List<SupporterSupportHistoryDto>,
    val totalCount: Int,
    val page: Int,
    val pageSize: Int,
    val totalAmountSupported: Double
)

@Serializable
data class SupporterSupportHistoryDto(
    val id: Long,
    val streamerId: String,
    val streamerName: String,
    val streamerAvatarUrl: String?,
    val amount: Double,
    val currency: String,
    val message: String?,
    val paymentMethod: String,
    val supportedAt: String
)

// Statistics Models
@Serializable
data class SupporterStatsDto(
    val totalAmountSupported: Double,
    val totalSupportCount: Int,
    val uniqueStreamersSupported: Int,
    val walletBalance: Double,
    val highestSingleSupport: Double,
    val lastSupportAt: String?
)

@Serializable
data class FavoriteStreamerDto(
    val streamerId: String,
    val streamerName: String,
    val streamerAvatarUrl: String?,
    val streamerUsername: String,
    val totalAmountSupported: Double,
    val supportCount: Int,
    val lastSupportAt: String?
)

// Password & Recovery Models
@Serializable
data class ChangeSupporterPasswordRequest(
    val currentPassword: String,
    val newPassword: String,
    val confirmPassword: String
)