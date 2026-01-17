package apps.projectegy.tikalert.data.models

import kotlinx.serialization.Serializable

// Video Models
@Serializable
data class StreamerVideoDto(
    val id: Int,
    val streamerId: String,
    val name: String,
    val description: String?,
    val videoUrl: String,
    val thumbnailUrl: String?,
    val categoryId: Long?,
    val categoryName: String?,
    val minAmount: Double?,
    val maxAmount: Double?,
    val durationInSeconds: Int,
    val isActive: Boolean,
    val source: StreamerVideoSource,
    val createdOn: String,
    val modifiedOn: String?
)

@Serializable
data class CreateVideoRequest(
    val name: String,
    val description: String? = null,
    val categoryId: Long? = null,
    val durationInSeconds: Int? = null
)

@Serializable
data class UpdateVideoRequest(
    val name: String,
    val description: String? = null,
    val categoryId: Long? = null,
    val minAmount: Double? = null,
    val maxAmount: Double? = null,
    val durationInSeconds: Int? = null
)

@Serializable
data class VideoCategoryDto(
    val id: Long,
    val name: String,
    val description: String?,
    val displayOrder: Int,
    val isActive: Boolean
)

@Serializable
data class StorageInfoDto(
    val usedStorageMB: Double,
    val totalStorageMB: Double,
    val remainingStorageMB: Double,
    val usagePercentage: Double,
    val canUpload: Boolean
)

// Alert Models
@Serializable
data class StreamerAlertDto(
    val id: Long,
    val streamerId: String,
    val name: String,
    val alertType: AlertType,
    val isEnabled: Boolean,
    val minAmount: Double?,
    val maxAmount: Double?,
    val currency: AlertCurrency,
    val goalTarget: Int?,
    val goalMessage: String?,
    val categoryId: Long?,
    val categoryName: String?,
    val videoId: Long?,
    val videoName: String?,
    val videoUrl: String?,
    val soundEnabled: Boolean,
    val soundVolume: Int,
    val fadeInEnabled: Boolean,
    val fadeOutEnabled: Boolean,
    val displayDurationSeconds: Int,
    val startDelaySeconds: Int,
    val showSupporterImage: Boolean,
    val showSupporterName: Boolean,
    val showSupportAmount: Boolean,
    val position: AlertPosition,
    val messageAnimation: AnimationType,
    val nameAnimation: AnimationType,
    val amountAnimation: AnimationType,
    val imageSizePercent: Int,
    val nameSizePercent: Int,
    val amountSizePercent: Int,
    val messageSizePercent: Int,
    val sortOrder: Int,
    val notes: String?,
    val createdOn: String,
    val modifiedOn: String?
)

@Serializable
data class CreateAlertRequest(
    val name: String,
    val alertType: AlertType,
    val isEnabled: Boolean = true,
    val minAmount: Double? = null,
    val maxAmount: Double? = null,
    val currency: AlertCurrency = AlertCurrency.EGP,
    val goalTarget: Int? = null,
    val goalMessage: String? = null,
    val categoryId: Long? = null,
    val videoId: Long? = null,
    val soundEnabled: Boolean = true,
    val soundVolume: Int = 100,
    val fadeInEnabled: Boolean = true,
    val fadeOutEnabled: Boolean = true,
    val displayDurationSeconds: Int = 5,
    val startDelaySeconds: Int = 0,
    val showSupporterImage: Boolean = true,
    val showSupporterName: Boolean = true,
    val showSupportAmount: Boolean = true,
    val position: AlertPosition = AlertPosition.TOP_CENTER,
    val messageAnimation: AnimationType = AnimationType.FADE_IN,
    val nameAnimation: AnimationType = AnimationType.FADE_IN,
    val amountAnimation: AnimationType = AnimationType.FADE_IN,
    val imageSizePercent: Int = 100,
    val nameSizePercent: Int = 100,
    val amountSizePercent: Int = 100,
    val messageSizePercent: Int = 100,
    val sortOrder: Int = 0,
    val notes: String? = null
)

@Serializable
data class UpdateAlertRequest(
    val name: String,
    val alertType: AlertType,
    val isEnabled: Boolean,
    val minAmount: Double? = null,
    val maxAmount: Double? = null,
    val currency: AlertCurrency,
    val goalTarget: Int? = null,
    val goalMessage: String? = null,
    val categoryId: Long? = null,
    val videoId: Long? = null,
    val soundEnabled: Boolean,
    val soundVolume: Int,
    val fadeInEnabled: Boolean,
    val fadeOutEnabled: Boolean,
    val displayDurationSeconds: Int,
    val startDelaySeconds: Int,
    val showSupporterImage: Boolean,
    val showSupporterName: Boolean,
    val showSupportAmount: Boolean,
    val position: AlertPosition,
    val messageAnimation: AnimationType,
    val nameAnimation: AnimationType,
    val amountAnimation: AnimationType,
    val imageSizePercent: Int,
    val nameSizePercent: Int,
    val amountSizePercent: Int,
    val messageSizePercent: Int,
    val sortOrder: Int,
    val notes: String? = null
)

@Serializable
data class AlertOptionsDto(
    val alertTypes: List<AlertTypeOption>,
    val currencies: List<CurrencyOption>,
    val positions: List<PositionOption>,
    val animations: List<AnimationOption>
)

@Serializable
data class AlertTypeOption(
    val value: AlertType,
    val label: String,
    val description: String
)

@Serializable
data class CurrencyOption(
    val value: AlertCurrency,
    val label: String,
    val symbol: String
)

@Serializable
data class PositionOption(
    val value: AlertPosition,
    val label: String
)

@Serializable
data class AnimationOption(
    val value: AnimationType,
    val label: String
)

// Alert Event Models
@Serializable
data class AlertEventDto(
    val id: Long,
    val streamerId: String,
    val alertId: Long,
    val alertName: String,
    val supporterName: String,
    val supporterAvatarUrl: String?,
    val amount: Double,
    val currency: String,
    val message: String?,
    val videoUrl: String?,
    val status: AlertEventStatus,
    val createdAt: String,
    val playedAt: String?
)

@Serializable
data class AlertQueueDto(
    val queuedAlerts: List<AlertEventDto>,
    val totalCount: Int
)