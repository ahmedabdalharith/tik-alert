package apps.projectegy.tikalert.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// =======================
// Auth Models
// =======================

@Serializable
data class AdvertiserRegisterRequest(
    @SerialName("displayName")
    val displayName: String,
    @SerialName("email")
    val email: String,
    @SerialName("phoneNumber")
    val phoneNumber: String,
    @SerialName("password")
    val password: String,
    @SerialName("confirmPassword")
    val confirmPassword: String,
    @SerialName("description")
    val description: String? = null
)

@Serializable
data class AdvertiserLoginRequest(
    @SerialName("emailOrPhone")
    val emailOrPhone: String,
    @SerialName("password")
    val password: String
)

@Serializable
data class AdvertiserAuthResponse(
    @SerialName("token")
    val token: String,
    @SerialName("refreshToken")
    val refreshToken: String?,
    @SerialName("expiresAt")
    val expiresAt: String,
    @SerialName("advertiser")
    val advertiser: AdvertiserDto
)

// =======================
// Profile Models
// =======================

@Serializable
data class AdvertiserDto(
    @SerialName("id")
    val id: String,
    @SerialName("displayName")
    val displayName: String,
    @SerialName("email")
    val email: String,
    @SerialName("phoneNumber")
    val phoneNumber: String,
    @SerialName("description")
    val description: String?,
    @SerialName("profileImageUrl")
    val profileImageUrl: String?,
    @SerialName("walletBalance")
    val walletBalance: Double,
    @SerialName("totalEarnings")
    val totalEarnings: Double,
    @SerialName("withdrawalPhoneNumber")
    val withdrawalPhoneNumber: String?,
    @SerialName("preferredWithdrawalMethod")
    val preferredWithdrawalMethod: WithdrawalMethod?,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class UpdateAdvertiserProfileRequest(
    @SerialName("displayName")
    val displayName: String,
    @SerialName("description")
    val description: String? = null,
    @SerialName("withdrawalPhoneNumber")
    val withdrawalPhoneNumber: String? = null,
    @SerialName("preferredWithdrawalMethod")
    val preferredWithdrawalMethod: WithdrawalMethod? = null
)

// =======================
// Dashboard Models
// =======================

@Serializable
data class AdvertiserDashboardDto(
    @SerialName("totalVideos")
    val totalVideos: Int,
    @SerialName("approvedVideos")
    val approvedVideos: Int,
    @SerialName("pendingVideos")
    val pendingVideos: Int,
    @SerialName("rejectedVideos")
    val rejectedVideos: Int,
    @SerialName("totalViews")
    val totalViews: Long,
    @SerialName("totalEarnings")
    val totalEarnings: Double,
    @SerialName("walletBalance")
    val walletBalance: Double,
    @SerialName("thisMonthEarnings")
    val thisMonthEarnings: Double,
    @SerialName("lastMonthEarnings")
    val lastMonthEarnings: Double
)

// =======================
// Video Models
// =======================

@Serializable
data class AdvertiserVideoDto(
    @SerialName("id")
    val id: Long,
    @SerialName("advertiserId")
    val advertiserId: String,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String?,
    @SerialName("videoUrl")
    val videoUrl: String,
    @SerialName("thumbnailUrl")
    val thumbnailUrl: String?,
    @SerialName("categoryId")
    val categoryId: Long?,
    @SerialName("categoryName")
    val categoryName: String?,
    @SerialName("durationSeconds")
    val durationSeconds: Int,
    @SerialName("viewCount")
    val viewCount: Long,
    @SerialName("earnings")
    val earnings: Double,
    @SerialName("isApproved")
    val isApproved: Boolean?,
    @SerialName("approvalStatus")
    val approvalStatus: String,
    @SerialName("rejectionReason")
    val rejectionReason: String?,
    @SerialName("uploadedAt")
    val uploadedAt: String,
    @SerialName("approvedAt")
    val approvedAt: String?
)

@Serializable
data class AdvertiserVideosResponse(
    @SerialName("videos")
    val videos: List<AdvertiserVideoDto>,
    @SerialName("totalCount")
    val totalCount: Int,
    @SerialName("page")
    val page: Int,
    @SerialName("pageSize")
    val pageSize: Int
)

// =======================
// Wallet Models
// =======================

@Serializable
data class AdvertiserWalletTransactionDto(
    @SerialName("id")
    val id: Long,
    @SerialName("advertiserId")
    val advertiserId: String,
    @SerialName("amount")
    val amount: Double,
    @SerialName("type")
    val type: AdvertiserWalletTransactionType,
    @SerialName("typeText")
    val typeText: String,
    @SerialName("description")
    val description: String,
    @SerialName("balanceAfter")
    val balanceAfter: Double,
    @SerialName("referenceId")
    val referenceId: String?,
    @SerialName("referenceType")
    val referenceType: String?,
    @SerialName("createdOn")
    val createdOn: String
)

@Serializable
enum class AdvertiserWalletTransactionType {
    @SerialName("EARNINGS") EARNINGS,
    @SerialName("WITHDRAWAL") WITHDRAWAL,
    @SerialName("REFUND") REFUND,
    @SerialName("ADJUSTMENT") ADJUSTMENT
}

@Serializable
data class AdvertiserWalletTransactionsResponse(
    @SerialName("transactions")
    val transactions: List<AdvertiserWalletTransactionDto>,
    @SerialName("totalCount")
    val totalCount: Int,
    @SerialName("page")
    val page: Int,
    @SerialName("pageSize")
    val pageSize: Int,
    @SerialName("currentBalance")
    val currentBalance: Double
)

// =======================
// Withdrawal Models
// =======================

@Serializable
data class AdvertiserWithdrawalRequestDto(
    @SerialName("amount")
    val amount: Double,
    @SerialName("withdrawalMethod")
    val withdrawalMethod: WithdrawalMethod,
    @SerialName("phoneNumber")
    val phoneNumber: String? = null,
    @SerialName("notes")
    val notes: String? = null
)

@Serializable
data class AdvertiserWithdrawalDto(
    @SerialName("id")
    val id: Long,
    @SerialName("advertiserId")
    val advertiserId: String,
    @SerialName("amount")
    val amount: Double,
    @SerialName("status")
    val status: WithdrawalStatus,
    @SerialName("statusText")
    val statusText: String,
    @SerialName("withdrawalMethod")
    val withdrawalMethod: WithdrawalMethod,
    @SerialName("phoneNumber")
    val phoneNumber: String?,
    @SerialName("notes")
    val notes: String?,
    @SerialName("adminNotes")
    val adminNotes: String?,
    @SerialName("requestedAt")
    val requestedAt: String,
    @SerialName("processedAt")
    val processedAt: String?,
    @SerialName("completedAt")
    val completedAt: String?
)

@Serializable
data class AdvertiserWithdrawalsResponse(
    @SerialName("withdrawals")
    val withdrawals: List<AdvertiserWithdrawalDto>,
    @SerialName("totalCount")
    val totalCount: Int,
    @SerialName("page")
    val page: Int,
    @SerialName("pageSize")
    val pageSize: Int
)

// =======================
// Category Models
// =======================

@Serializable
data class AdvertiserCategoryDto(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String?,
    @SerialName("isActive")
    val isActive: Boolean
)
