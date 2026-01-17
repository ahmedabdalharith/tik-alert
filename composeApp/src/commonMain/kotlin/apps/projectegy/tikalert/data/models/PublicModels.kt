package apps.projectegy.tikalert.data.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

// =======================
// Announcement Models
// =======================

@Serializable
data class AnnouncementDto(
    @SerialName("id")
    val id: Long,
    @SerialName("title")
    val title: String,
    @SerialName("content")
    val content: String,
    @SerialName("type")
    val type: AnnouncementType,
    @SerialName("typeText")
    val typeText: String,
    @SerialName("priority")
    val priority: Int,
    @SerialName("iconUrl")
    val iconUrl: String?,
    @SerialName("linkUrl")
    val linkUrl: String?,
    @SerialName("linkText")
    val linkText: String?,
    @SerialName("startDate")
    val startDate: String,
    @SerialName("endDate")
    val endDate: String?,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("createdAt")
    val createdAt: String
)

@Serializable
enum class AnnouncementType {
    @SerialName("INFO") INFO,
    @SerialName("WARNING") WARNING,
    @SerialName("SUCCESS") SUCCESS,
    @SerialName("ERROR") ERROR,
    @SerialName("PROMOTION") PROMOTION,
    @SerialName("UPDATE") UPDATE,
    @SerialName("MAINTENANCE") MAINTENANCE
}

// =======================
// Home Video Models
// =======================

@Serializable
data class HomeVideoDto(
    @SerialName("id")
    val id: Long,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String?,
    @SerialName("videoUrl")
    val videoUrl: String,
    @SerialName("thumbnailUrl")
    val thumbnailUrl: String?,
    @SerialName("durationSeconds")
    val durationSeconds: Int?,
    @SerialName("displayOrder")
    val displayOrder: Int,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("viewCount")
    val viewCount: Long,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("activatedAt")
    val activatedAt: String?
)

@Serializable
data class HomeVideoAdminDto(
    @SerialName("id")
    val id: Long,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String?,
    @SerialName("videoUrl")
    val videoUrl: String,
    @SerialName("thumbnailUrl")
    val thumbnailUrl: String?,
    @SerialName("durationSeconds")
    val durationSeconds: Int?,
    @SerialName("displayOrder")
    val displayOrder: Int,
    @SerialName("isActive")
    val isActive: Boolean,
    @SerialName("viewCount")
    val viewCount: Long,
    @SerialName("uploadedBy")
    val uploadedBy: String?,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("updatedAt")
    val updatedAt: String?,
    @SerialName("activatedAt")
    val activatedAt: String?
)

@Serializable
data class LastSupporterSettingsRequestDto(
    @SerialName("isEnabled")
    val isEnabled: Boolean,
    @SerialName("displayDurationSeconds")
    val displayDurationSeconds: Int = 5,
    @SerialName("position")
    val position: AlertPosition = AlertPosition.BOTTOM_RIGHT,
    @SerialName("showSupporterName")
    val showSupporterName: Boolean = true,
    @SerialName("showSupporterAvatar")
    val showSupporterAvatar: Boolean = true,
    @SerialName("showAmount")
    val showAmount: Boolean = true,
    @SerialName("showMessage")
    val showMessage: Boolean = true,
    @SerialName("videoId")
    val videoId: Long? = null,
    @SerialName("fadeInEnabled")
    val fadeInEnabled: Boolean = true,
    @SerialName("fadeOutEnabled")
    val fadeOutEnabled: Boolean = true,
    @SerialName("animationType")
    val animationType: AnimationType = AnimationType.FADE_IN,
    @SerialName("backgroundColor")
    val backgroundColor: String? = null,
    @SerialName("textColor")
    val textColor: String? = null,
    @SerialName("fontSize")
    val fontSize: Int = 16,
    @SerialName("borderRadius")
    val borderRadius: Int = 8,
    @SerialName("opacity")
    val opacity: Double = 1.0
)


@Serializable
data class LastSupportDto(
    @SerialName("supporterId")
    val supporterId: String?,
    @SerialName("supporterName")
    val supporterName: String,
    @SerialName("supporterAvatarUrl")
    val supporterAvatarUrl: String?,
    @SerialName("amount")
    val amount: Double,
    @SerialName("currency")
    val currency: String,
    @SerialName("message")
    val message: String?,
    @SerialName("supportedAt")
    val supportedAt: String
)

@Serializable
data class LastSupporterSettingsApiResponse(
    @SerialName("isSuccess")
    val isSuccess: Boolean,
    @SerialName("data")
    val data: LastSupporterSettingsDto?,
    @SerialName("message")
    val message: String?
)

// =======================
// Public Hero Models
// =======================

@Serializable
data class HeroDto(
    @SerialName("title")
    val title: String,
    @SerialName("subtitle")
    val subtitle: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("imageUrl")
    val imageUrl: String?,
    @SerialName("videoUrl")
    val videoUrl: String?,
    @SerialName("ctaText")
    val ctaText: String?,
    @SerialName("ctaUrl")
    val ctaUrl: String?,
    @SerialName("stats")
    val stats: HeroStatsDto?
)

@Serializable
data class HeroStatsDto(
    @SerialName("totalStreamers")
    val totalStreamers: Int,
    @SerialName("totalSupporters")
    val totalSupporters: Int,
    @SerialName("totalSupports")
    val totalSupports: Long,
    @SerialName("totalAmount")
    val totalAmount: Double
)

// =======================
// Featured Streamers Models
// =======================

@Serializable
data class FeaturedStreamerDto(
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("username")
    val username: String,
    @SerialName("displayName")
    val displayName: String,
    @SerialName("profileImageUrl")
    val profileImageUrl: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("tikTokLink")
    val tikTokLink: String?,
    @SerialName("isLive")
    val isLive: Boolean,
    @SerialName("viewerCount")
    val viewerCount: Int?,
    @SerialName("totalEarnings")
    val totalEarnings: Double?,
    @SerialName("supporterCount")
    val supporterCount: Int?,
    @SerialName("rank")
    val rank: Int?
)

// =======================
// Search Models
// =======================

@Serializable
data class SearchStreamerDto(
    @SerialName("streamerId")
    val streamerId: String,
    @SerialName("username")
    val username: String,
    @SerialName("displayName")
    val displayName: String,
    @SerialName("profileImageUrl")
    val profileImageUrl: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("isLive")
    val isLive: Boolean,
    @SerialName("isVerified")
    val isVerified: Boolean
)

// =======================
// Public Video Location Models
// =======================

@Serializable
data class PublicVideoDto(
    @SerialName("id")
    val id: Long,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String?,
    @SerialName("videoUrl")
    val videoUrl: String,
    @SerialName("thumbnailUrl")
    val thumbnailUrl: String?,
    @SerialName("durationSeconds")
    val durationSeconds: Int?,
    @SerialName("location")
    val location: String,
    @SerialName("viewCount")
    val viewCount: Long,
    @SerialName("displayOrder")
    val displayOrder: Int
)

// =======================
// App Links Models
// =======================

@Serializable
data class AppLinksDto(
    @SerialName("androidAppUrl")
    val androidAppUrl: String?,
    @SerialName("iosAppUrl")
    val iosAppUrl: String?,
    @SerialName("websiteUrl")
    val websiteUrl: String?,
    @SerialName("facebookUrl")
    val facebookUrl: String?,
    @SerialName("instagramUrl")
    val instagramUrl: String?,
    @SerialName("twitterUrl")
    val twitterUrl: String?,
    @SerialName("youtubeUrl")
    val youtubeUrl: String?,
    @SerialName("tiktokUrl")
    val tiktokUrl: String?
)

// =======================
// Contact Info Models
// =======================

@Serializable
data class ContactInfoDto(
    @SerialName("email")
    val email: String?,
    @SerialName("phone")
    val phone: String?,
    @SerialName("whatsapp")
    val whatsapp: String?,
    @SerialName("address")
    val address: String?,
    @SerialName("supportHours")
    val supportHours: String?
)
