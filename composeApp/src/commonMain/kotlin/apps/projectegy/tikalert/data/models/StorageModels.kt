package apps.projectegy.tikalert.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// =======================
// Storage Plan Models
// =======================

@Serializable
data class StoragePlanDto(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String?,
    @SerialName("storageSizeGB")
    val storageSizeGB: Int,
    @SerialName("price")
    val price: Double,
    @SerialName("currency")
    val currency: String,
    @SerialName("durationDays")
    val durationDays: Int,
    @SerialName("isPopular")
    val isPopular: Boolean,
    @SerialName("features")
    val features: List<String>?,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("sortOrder")
    val sortOrder: Int
)

// =======================
// Storage Info Models
// =======================

@Serializable
data class StorageDto(
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("totalStorageMB")
    val totalStorageMB: Double,
    @SerialName("usedStorageMB")
    val usedStorageMB: Double,
    @SerialName("remainingStorageMB")
    val remainingStorageMB: Double,
    @SerialName("usagePercentage")
    val usagePercentage: Double,
    @SerialName("baseStorageMB")
    val baseStorageMB: Double,
    @SerialName("boughtStorageMB")
    val boughtStorageMB: Double,
    @SerialName("canUpload")
    val canUpload: Boolean,
    @SerialName("activePlans")
    val activePlans: List<ActiveStoragePlanDto>?
)

@Serializable
data class ActiveStoragePlanDto(
    @SerialName("id")
    val id: Long,
    @SerialName("planName")
    val planName: String,
    @SerialName("storageSizeGB")
    val storageSizeGB: Int,
    @SerialName("purchasedAt")
    val purchasedAt: String,
    @SerialName("expiresAt")
    val expiresAt: String,
    @SerialName("isExpired")
    val isExpired: Boolean,
    @SerialName("daysRemaining")
    val daysRemaining: Int?
)

@Serializable
data class CanUploadResponse(
    @SerialName("canUpload")
    val canUpload: Boolean,
    @SerialName("remainingStorageMB")
    val remainingStorageMB: Double,
    @SerialName("message")
    val message: String?
)

// =======================
// Storage Order Models
// =======================

@Serializable
data class StorageOrderCreateDto(
    @SerialName("storagePlanId")
    val storagePlanId: Long,
    @SerialName("couponCode")
    val couponCode: String? = null,
    @SerialName("paymentMethodId")
    val paymentMethodId: Int,
    @SerialName("phoneNumber")
    val phoneNumber: String? = null
)

@Serializable
data class StorageOrderDto(
    @SerialName("id")
    val id: Long,
    @SerialName("orderNumber")
    val orderNumber: String,
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("streamerName")
    val streamerName: String,
    @SerialName("planId")
    val planId: Long,
    @SerialName("planName")
    val planName: String,
    @SerialName("storageSizeGB")
    val storageSizeGB: Int,
    @SerialName("durationDays")
    val durationDays: Int,
    @SerialName("price")
    val price: Double,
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
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("paidAt")
    val paidAt: String?,
    @SerialName("activatedAt")
    val activatedAt: String?,
    @SerialName("expiresAt")
    val expiresAt: String?
)

@Serializable
data class StorageOrdersResponse(
    @SerialName("orders")
    val orders: List<StorageOrderDto>,
    @SerialName("totalCount")
    val totalCount: Int,
    @SerialName("page")
    val page: Int,
    @SerialName("pageSize")
    val pageSize: Int
)

// =======================
// Storage Coupon Models
// =======================

@Serializable
data class ApplyStorageCouponRequest(
    @SerialName("couponCode")
    val couponCode: String,
    @SerialName("storagePlanId")
    val storagePlanId: Long
)

@Serializable
data class StorageCouponResponse(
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
    @SerialName("finalPrice")
    val finalPrice: Double?,
    @SerialName("message")
    val message: String?
)
