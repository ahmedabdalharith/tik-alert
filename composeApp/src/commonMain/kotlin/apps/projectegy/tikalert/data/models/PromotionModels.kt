package apps.projectegy.tikalert.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// =======================
// Guest OTP Models
// =======================

@Serializable
data class SendGuestOtpRequest(
    @SerialName("phoneNumber")
    val phoneNumber: String
)

@Serializable
data class VerifyGuestOtpRequest(
    @SerialName("phoneNumber")
    val phoneNumber: String,
    @SerialName("code")
    val code: String
)

@Serializable
data class GuestOtpResponse(
    @SerialName("isSuccess")
    val isSuccess: Boolean,
    @SerialName("message")
    val message: String?,
    @SerialName("temporaryToken")
    val temporaryToken: String?,
    @SerialName("expiresAt")
    val expiresAt: String?
)

// =======================
// Promotion Settings Models
// =======================

@Serializable
data class PromotionSettingsDto(
    @SerialName("isEnabled")
    val isEnabled: Boolean,
    @SerialName("pricePerSecond")
    val pricePerSecond: Double,
    @SerialName("minDurationSeconds")
    val minDurationSeconds: Int,
    @SerialName("maxDurationSeconds")
    val maxDurationSeconds: Int,
    @SerialName("minAmount")
    val minAmount: Double,
    @SerialName("maxAmount")
    val maxAmount: Double,
    @SerialName("currency")
    val currency: String,
    @SerialName("enableCoupons")
    val enableCoupons: Boolean
)

// =======================
// Live Streamers Models
// =======================

@Serializable
data class LiveStreamerDto(
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("username")
    val username: String,
    @SerialName("displayName")
    val displayName: String,
    @SerialName("profileImageUrl")
    val profileImageUrl: String?,
    @SerialName("isLive")
    val isLive: Boolean,
    @SerialName("viewerCount")
    val viewerCount: Int?,
    @SerialName("acceptsPromotions")
    val acceptsPromotions: Boolean,
    @SerialName("promotionPricePerSecond")
    val promotionPricePerSecond: Double?
)

// =======================
// Promotion Request Models
// =======================

@Serializable
data class CreatePromotionRequestDto(
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("phoneNumber")
    val phoneNumber: String,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String,
    @SerialName("promotionText")
    val promotionText: String,
    @SerialName("durationSeconds")
    val durationSeconds: Int,
    @SerialName("couponCode")
    val couponCode: String? = null
)

@Serializable
data class PromotionRequestDto(
    @SerialName("id")
    val id: Long,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("streamerName")
    val streamerName: String,
    @SerialName("streamerAvatar")
    val streamerAvatar: String?,
    @SerialName("requesterId")
    val requesterId: String?,
    @SerialName("requesterPhone")
    val requesterPhone: String,
    @SerialName("requesterName")
    val requesterName: String?,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String,
    @SerialName("promotionText")
    val promotionText: String,
    @SerialName("durationSeconds")
    val durationSeconds: Int,
    @SerialName("pricePerSecond")
    val pricePerSecond: Double,
    @SerialName("subtotal")
    val subtotal: Double,
    @SerialName("discount")
    val discount: Double,
    @SerialName("total")
    val total: Double,
    @SerialName("currency")
    val currency: String,
    @SerialName("couponCode")
    val couponCode: String?,
    @SerialName("status")
    val status: PromotionRequestStatus,
    @SerialName("statusText")
    val statusText: String,
    @SerialName("paymentMethod")
    val paymentMethod: String?,
    @SerialName("paidAt")
    val paidAt: String?,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("approvedAt")
    val approvedAt: String?,
    @SerialName("rejectedAt")
    val rejectedAt: String?,
    @SerialName("displayedAt")
    val displayedAt: String?,
    @SerialName("rejectionReason")
    val rejectionReason: String?,
    @SerialName("approvalNotes")
    val approvalNotes: String?
)

@Serializable
enum class PromotionRequestStatus {
    @SerialName("PENDING_PAYMENT") PENDING_PAYMENT,
    @SerialName("PAID") PAID,
    @SerialName("PENDING_APPROVAL") PENDING_APPROVAL,
    @SerialName("APPROVED") APPROVED,
    @SerialName("REJECTED") REJECTED,
    @SerialName("DISPLAYED") DISPLAYED,
    @SerialName("CANCELLED") CANCELLED,
    @SerialName("EXPIRED") EXPIRED
}

// =======================
// Promotion Payment Models
// =======================

@Serializable
data class PromotionPaymentResponse(
    @SerialName("isSuccess")
    val isSuccess: Boolean,
    @SerialName("paymentUrl")
    val paymentUrl: String?,
    @SerialName("message")
    val message: String?,
    @SerialName("promotionRequestId")
    val promotionRequestId: Long?
)

// =======================
// Streamer Promotion Management
// =======================

@Serializable
data class ApprovePromotionRequestDto(
    @SerialName("scheduledTime")
    val scheduledTime: String? = null,
    @SerialName("notes")
    val notes: String? = null
)

@Serializable
data class RejectPromotionRequestDto(
    @SerialName("reason")
    val reason: String
)

@Serializable
data class ActivePromotionDto(
    @SerialName("id")
    val id: Long,
    @SerialName("requesterName")
    val requesterName: String?,
    @SerialName("requesterPhone")
    val requesterPhone: String,
    @SerialName("title")
    val title: String,
    @SerialName("promotionText")
    val promotionText: String,
    @SerialName("durationSeconds")
    val durationSeconds: Int,
    @SerialName("approvedAt")
    val approvedAt: String,
    @SerialName("expiresAt")
    val expiresAt: String?
)

@Serializable
data class NextPromotionDto(
    @SerialName("hasNext")
    val hasNext: Boolean,
    @SerialName("nextPromotion")
    val nextPromotion: ActivePromotionDto?
)

@Serializable
data class PromotionStatisticsDto(
    @SerialName("totalPromotions")
    val totalPromotions: Int,
    @SerialName("pendingPromotions")
    val pendingPromotions: Int,
    @SerialName("approvedPromotions")
    val approvedPromotions: Int,
    @SerialName("displayedPromotions")
    val displayedPromotions: Int,
    @SerialName("totalEarnings")
    val totalEarnings: Double,
    @SerialName("thisMonthEarnings")
    val thisMonthEarnings: Double
)

// =======================
// Promotion Coupon Models
// =======================

@Serializable
data class ValidatePromotionCouponRequest(
    @SerialName("couponCode")
    val couponCode: String,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("amount")
    val amount: Double
)

@Serializable
data class PromotionCouponResponse(
    @SerialName("isValid")
    val isValid: Boolean,
    @SerialName("couponCode")
    val couponCode: String?,
    @SerialName("discountType")
    val discountType: String?,
    @SerialName("discountValue")
    val discountValue: Double?,
    @SerialName("discountAmount")
    val discountAmount: Double?,
    @SerialName("finalAmount")
    val finalAmount: Double?,
    @SerialName("message")
    val message: String?
)

// =======================
// Promotion Discount Models
// =======================

@Serializable
data class PromotionDiscountDto(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val name: String,
    @SerialName("discountPercentage")
    val discountPercentage: Double,
    @SerialName("startDate")
    val startDate: String,
    @SerialName("endDate")
    val endDate: String,
    @SerialName("isActive")
    val isActive: Boolean
)
