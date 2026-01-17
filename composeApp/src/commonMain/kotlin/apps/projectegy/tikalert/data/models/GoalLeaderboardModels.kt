package apps.projectegy.tikalert.data.models

import kotlinx.serialization.Serializable

// Goal Models
@Serializable
data class GoalDto(
    val id: Long,
    val streamerId: String,
    val name: String,
    val description: String?,
    val type: GoalType,
    val targetValue: Double,
    val currentValue: Double,
    val isActive: Boolean,
    val isAchieved: Boolean,
    val achievementMessage: String?,
    val videoId: Long?,
    val videoUrl: String?,
    val startedAt: String,
    val achievedAt: String?,
    val completedAt: String?
)

@Serializable
enum class GoalType {
    MONETARY,
    FOLLOWERS,
    LIKES,
    COMMENTS,
    SHARES,
    VIEWS
}

@Serializable
data class CreateGoalRequest(
    val name: String,
    val description: String? = null,
    val type: String,
    val targetValue: Double,
    val achievementMessage: String? = null,
    val videoId: Long? = null
)

@Serializable
data class UpdateGoalRequest(
    val name: String? = null,
    val description: String? = null,
    val targetValue: Double? = null,
    val isActive: Boolean? = null,
    val achievementMessage: String? = null,
    val videoId: Long? = null
)

@Serializable
data class MonetaryGoalConfigDto(
    val streamerId: String,
    val targetAmount: Double,
    val currentAmount: Double,
    val currency: String,
    val autoReset: Boolean,
    val isActive: Boolean,
    val titleText: String?,
    val goalText: String?,
    val completedText: String?,
    val fontFamily: String?,
    val fontSize: Int?,
    val backgroundColor: String?,
    val progressBarColor: String?,
    val progressBarBackgroundColor: String?,
    val textColor: String?,
    val borderColor: String?,
    val shape: String?,
    val borderRadius: Int?,
    val borderWidth: Int?,
    val width: Int?,
    val height: Int?,
    val animation: String?,
    val animationSpeed: Int?,
    val animateOnProgress: Boolean?,
    val animateOnComplete: Boolean?,
    val showPercentage: Boolean?,
    val showAmount: Boolean?,
    val playSoundOnComplete: Boolean?,
    val customShapeUrl: String?,
    val createdOn: String,
    val modifiedOn: String?
)

@Serializable
data class SaveMonetaryGoalConfigRequest(
    val targetAmount: Double? = null,
    val currency: String? = null,
    val autoReset: Boolean? = null,
    val titleText: String? = null,
    val goalText: String? = null,
    val completedText: String? = null,
    val fontFamily: String? = null,
    val fontSize: Int? = null,
    val backgroundColor: String? = null,
    val progressBarColor: String? = null,
    val progressBarBackgroundColor: String? = null,
    val textColor: String? = null,
    val borderColor: String? = null,
    val shape: String? = null,
    val borderRadius: Int? = null,
    val borderWidth: Int? = null,
    val width: Int? = null,
    val height: Int? = null,
    val animation: String? = null,
    val animationSpeed: Int? = null,
    val animateOnProgress: Boolean? = null,
    val animateOnComplete: Boolean? = null,
    val showPercentage: Boolean? = null,
    val showAmount: Boolean? = null,
    val playSoundOnComplete: Boolean? = null
)

@Serializable
data class GoalContributionDto(
    val id: Long,
    val goalId: Long,
    val supporterId: String?,
    val supporterName: String,
    val supporterAvatarUrl: String?,
    val amount: Double,
    val message: String?,
    val contributedAt: String
)

@Serializable
data class GoalStatsDto(
    val totalGoals: Int,
    val activeGoals: Int,
    val achievedGoals: Int,
    val totalContributions: Double,
    val averageCompletionTime: Long?,
    val fastestGoalCompletion: Long?
)

@Serializable
data class GoalWidgetDto(
    val streamerId: String,
    val streamerUsername: String,
    val hasActiveGoal: Boolean,
    val goal: GoalDto?,
    val config: MonetaryGoalConfigDto?
)

// Leaderboard Models
@Serializable
data class TopSupporterSimpleDto(
    val displayName: String,
    val avatarUrl: String?
)

@Serializable
data class TopStreamerSimpleDto(
    val username: String,
    val displayName: String,
    val avatarUrl: String?
)

@Serializable
data class LatestSupportDto(
    val supportId: Long,
    val supportedAt: String,
    val amount: Double,
    val currency: String,
    val supporterDisplayName: String,
    val supporterType: String,
    val supporterId: String?,
    val streamerId: String,
    val streamerDisplayName: String,
    val message: String?
)

@Serializable
data class LeaderboardPeriod(
    val year: Int,
    val month: Int
)

// Last Supporter Widget Models
@Serializable
data class LastSupporterSettingsDto(
    val id: Long,
    val streamerId: String,
    val streamerUsername: String,
    val videoEnabled: Boolean,
    val selectedVideoId: Long?,
    val selectedVideoUrl: String?,
    val selectedVideoName: String?,
    val layout: String,
    val nameColor: String,
    val amountColor: String,
    val nameFontSize: Int,
    val amountFontSize: Int,
    val animationEnabled: Boolean,
    val createdOn: String,
    val modifiedOn: String?
)

@Serializable
data class LastSupporterSettingsRequest(
    val videoEnabled: Boolean? = null,
    val selectedVideoId: Long? = null,
    val selectedVideoUrl: String? = null,
    val layout: String? = null,
    val nameColor: String? = null,
    val amountColor: String? = null,
    val nameFontSize: Int? = null,
    val amountFontSize: Int? = null,
    val animationEnabled: Boolean? = null
)

@Serializable
data class LastSupporterWidgetDto(
    val streamerId: String,
    val streamerUsername: String,
    val videoEnabled: Boolean,
    val videoUrl: String?,
    val layout: String,
    val nameColor: String,
    val amountColor: String,
    val nameFontSize: Int,
    val amountFontSize: Int,
    val animationEnabled: Boolean,
    val lastSupporterName: String?,
    val lastSupportAmount: Double?,
    val lastSupportCurrency: String?
)