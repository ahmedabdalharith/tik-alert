package apps.projectegy.tikalert.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// =======================
// Store Category Models
// =======================

@Serializable
data class StoreCategoryDto(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String?,
    @SerialName("iconUrl")
    val iconUrl: String?,
    @SerialName("displayOrder")
    val displayOrder: Int,
    @SerialName("videoCount")
    val videoCount: Int,
    @SerialName("isActive")
    val isActive: Boolean
)

// =======================
// Store Video Models
// =======================

@Serializable
data class StoreVideoDto(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String?,
    @SerialName("videoUrl")
    val videoUrl: String,
    @SerialName("thumbnailUrl")
    val thumbnailUrl: String?,
    @SerialName("previewUrl")
    val previewUrl: String?,
    @SerialName("categoryId")
    val categoryId: Long?,
    @SerialName("categoryName")
    val categoryName: String?,
    @SerialName("price")
    val price: Double,
    @SerialName("discountedPrice")
    val discountedPrice: Double?,
    @SerialName("currency")
    val currency: String,
    @SerialName("durationSeconds")
    val durationSeconds: Int,
    @SerialName("purchaseCount")
    val purchaseCount: Int,
    @SerialName("rating")
    val rating: Double?,
    @SerialName("isFeatured")
    val isFeatured: Boolean,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("createdOn")
    val createdOn: String,
    @SerialName("canPurchase")
    val canPurchase: Boolean,
    @SerialName("alreadyOwned")
    val alreadyOwned: Boolean
)

@Serializable
data class StoreVideosResponse(
    @SerialName("videos")
    val videos: List<StoreVideoDto>,
    @SerialName("totalCount")
    val totalCount: Int,
    @SerialName("page")
    val page: Int,
    @SerialName("pageSize")
    val pageSize: Int,
    @SerialName("totalPages")
    val totalPages: Int
)

@Serializable
data class StoreVideoFilterRequest(
    @SerialName("categoryId")
    val categoryId: Long? = null,
    @SerialName("searchTerm")
    val searchTerm: String? = null,
    @SerialName("minPrice")
    val minPrice: Double? = null,
    @SerialName("maxPrice")
    val maxPrice: Double? = null,
    @SerialName("sortBy")
    val sortBy: String? = "name",
    @SerialName("sortDescending")
    val sortDescending: Boolean = false,
    @SerialName("page")
    val page: Int = 1,
    @SerialName("pageSize")
    val pageSize: Int = 20
)

// =======================
// Cart Models
// =======================

@Serializable
data class CartDto(
    @SerialName("id")
    val id: Long,
    @SerialName("supporterId")
    val supporterId: String,
    @SerialName("items")
    val items: List<CartItemDto>,
    @SerialName("targetStreamerId")
    val targetStreamerId: String?,
    @SerialName("targetStreamerName")
    val targetStreamerName: String?,
    @SerialName("targetStreamerAvatar")
    val targetStreamerAvatar: String?,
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
    @SerialName("itemCount")
    val itemCount: Int,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("updatedAt")
    val updatedAt: String
)

@Serializable
data class CartItemDto(
    @SerialName("id")
    val id: Long,
    @SerialName("cartId")
    val cartId: Long,
    @SerialName("videoId")
    val videoId: Long,
    @SerialName("videoName")
    val videoName: String,
    @SerialName("videoThumbnailUrl")
    val videoThumbnailUrl: String?,
    @SerialName("price")
    val price: Double,
    @SerialName("discountedPrice")
    val discountedPrice: Double?,
    @SerialName("giftMessage")
    val giftMessage: String?,
    @SerialName("addedAt")
    val addedAt: String
)

@Serializable
data class AddToCartRequest(
    @SerialName("videoId")
    val videoId: Long,
    @SerialName("giftMessage")
    val giftMessage: String? = null
)

@Serializable
data class SetTargetStreamerRequest(
    @SerialName("streamerId")
    val streamerId: String
)

@Serializable
data class UpdateGiftMessageRequest(
    @SerialName("giftMessage")
    val giftMessage: String
)

// =======================
// Coupon Models
// =======================

@Serializable
data class ValidateCouponRequest(
    @SerialName("couponCode")
    val couponCode: String
)

@Serializable
data class ValidateCouponResponse(
    @SerialName("isValid")
    val isValid: Boolean,
    @SerialName("couponCode")
    val couponCode: String?,
    @SerialName("discountType")
    val discountType: String?,
    @SerialName("discountValue")
    val discountValue: Double?,
    @SerialName("message")
    val message: String?
)

@Serializable
data class ApplyCouponToCartRequest(
    @SerialName("couponCode")
    val couponCode: String
)

// =======================
// Order Models
// =======================

@Serializable
data class StoreOrderDto(
    @SerialName("id")
    val id: Long,
    @SerialName("orderNumber")
    val orderNumber: String,
    @SerialName("supporterId")
    val supporterId: String,
    @SerialName("supporterName")
    val supporterName: String,
    @SerialName("targetStreamerId")
    val targetStreamerId: String?,
    @SerialName("targetStreamerName")
    val targetStreamerName: String?,
    @SerialName("items")
    val items: List<StoreOrderItemDto>,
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
    @SerialName("paymentMethod")
    val paymentMethod: String,
    @SerialName("status")
    val status: OrderStatus,
    @SerialName("statusText")
    val statusText: String,
    @SerialName("paidAt")
    val paidAt: String?,
    @SerialName("completedAt")
    val completedAt: String?,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
data class StoreOrderItemDto(
    @SerialName("id")
    val id: Long,
    @SerialName("orderId")
    val orderId: Long,
    @SerialName("videoId")
    val videoId: Long,
    @SerialName("videoName")
    val videoName: String,
    @SerialName("videoUrl")
    val videoUrl: String?,
    @SerialName("price")
    val price: Double,
    @SerialName("giftMessage")
    val giftMessage: String?
)

@Serializable
data class CreateStoreOrderRequest(
    @SerialName("paymentMethodId")
    val paymentMethodId: Int,
    @SerialName("phoneNumber")
    val phoneNumber: String? = null
)

@Serializable
data class StoreOrdersResponse(
    @SerialName("orders")
    val orders: List<StoreOrderDto>,
    @SerialName("totalCount")
    val totalCount: Int,
    @SerialName("page")
    val page: Int,
    @SerialName("pageSize")
    val pageSize: Int
)

// =======================
// Owned Videos Models
// =======================

@Serializable
data class OwnedVideoDto(
    @SerialName("id")
    val id: Long,
    @SerialName("supporterId")
    val supporterId: String,
    @SerialName("videoId")
    val videoId: Long,
    @SerialName("videoName")
    val videoName: String,
    @SerialName("videoUrl")
    val videoUrl: String,
    @SerialName("thumbnailUrl")
    val thumbnailUrl: String?,
    @SerialName("categoryName")
    val categoryName: String?,
    @SerialName("durationSeconds")
    val durationSeconds: Int,
    @SerialName("purchasePrice")
    val purchasePrice: Double,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("purchasedAt")
    val purchasedAt: String,
    @SerialName("purchaseSource")
    val purchaseSource: String,
    @SerialName("timesUsed")
    val timesUsed: Int
)

// =======================
// Gift Alert Models
// =======================

@Serializable
data class GiftAlertDto(
    @SerialName("id")
    val id: Long,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("supporterId")
    val supporterId: String,
    @SerialName("supporterName")
    val supporterName: String,
    @SerialName("supporterAvatarUrl")
    val supporterAvatarUrl: String?,
    @SerialName("videoId")
    val videoId: Long,
    @SerialName("videoName")
    val videoName: String,
    @SerialName("videoUrl")
    val videoUrl: String,
    @SerialName("giftMessage")
    val giftMessage: String?,
    @SerialName("status")
    val status: GiftAlertStatus,
    @SerialName("statusText")
    val statusText: String,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("playedAt")
    val playedAt: String?,
    @SerialName("queuePosition")
    val queuePosition: Int?
)

@Serializable
enum class GiftAlertStatus {
    @SerialName("PENDING") PENDING,
    @SerialName("QUEUED") QUEUED,
    @SerialName("PLAYING") PLAYING,
    @SerialName("PLAYED") PLAYED,
    @SerialName("SKIPPED") SKIPPED,
    @SerialName("REJECTED") REJECTED
}

@Serializable
data class UpdateAlertStatusRequest(
    @SerialName("status")
    val status: GiftAlertStatus
)

@Serializable
data class GiftAlertQueueResponse(
    @SerialName("alerts")
    val alerts: List<GiftAlertDto>,
    @SerialName("totalCount")
    val totalCount: Int,
    @SerialName("nextAlert")
    val nextAlert: GiftAlertDto?
)
