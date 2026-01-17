package apps.projectegy.tikalert.repository

import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.data.remote.KtorApiService

/**
 * Single repository using KtorApiService directly
 */
class TikAlertRepository(
    private val apiService: KtorApiService
) {

    // ==================== Authentication ====================

    suspend fun registerStreamer(request: StreamerRegisterRequest): Result<StreamerAuthResponse> =
        apiService.registerStreamer(request).mapCatching { it.data!! }

    suspend fun loginStreamer(request: StreamerLoginRequest): Result<StreamerAuthResponse> =
        apiService.loginStreamer(request).mapCatching { it.data!! }

    suspend fun verifyStreamerOtp(streamerId: String, code: VerifyOtpRequest): Result<StreamerAuthResponse> =
        apiService.verifyStreamerOtp(code.code).mapCatching { it.data!! }

    suspend fun resendStreamerOtp(streamerId: String): Result<ApiResponse<Unit>> =
        apiService.resendStreamerOtp()

    suspend fun forgotPassword(request: ForgotPasswordRequest): Result<ApiResponse<Unit>> =
        apiService.forgotPassword(request)

    suspend fun resetPassword(request: ResetPasswordRequest): Result<ApiResponse<Unit>> =
        apiService.resetPassword(request)

    suspend fun getStreamerKycStatus(streamerId: String): Result<VerificationStatusDto> =
        apiService.getStreamerKycStatus(streamerId).mapCatching { it.data!! }

    suspend fun getStreamerAccessStatus(streamerId: String): Result<AccessStatusDto> =
        apiService.getStreamerAccessStatus(streamerId).mapCatching { it.data!! }

    // Supporter Auth
    suspend fun registerSupporter(request: SupporterRegisterRequest): Result<SupporterAuthResponse> =
        apiService.registerSupporter(request).mapCatching { it.data!! }

    suspend fun loginSupporter(request: SupporterLoginRequest): Result<SupporterAuthResponse> =
        apiService.loginSupporter(request).mapCatching { it.data!! }

    suspend fun verifySupporterOtp(supporterId: String, code: String): Result<SupporterAuthResponse> =
        apiService.verifySupporterOtp(code).mapCatching { it.data!! }

    suspend fun resendSupporterOtp(supporterId: String): Result<ApiResponse<Unit>> =
        apiService.resendSupporterOtp()

    suspend fun changeSupporterPassword(
        supporterId: String,
        request: ChangeSupporterPasswordRequest
    ): Result<ApiResponse<Unit>> =
        apiService.changeSupporterPassword(request)

    // ==================== Streamer Profile ====================

    suspend fun getStreamerProfile(): Result<StreamerProfileDto> =
        apiService.getStreamerProfile().mapCatching { it.data!! }

    suspend fun getStreamerProfileByUsername(username: String): Result<StreamerProfileDto> =
        apiService.getStreamerProfileByUsername(username).mapCatching { it.data!! }

    suspend fun updateStreamerProfile(request: UpdateStreamerProfileRequest): Result<StreamerProfileDto> =
        apiService.updateStreamerProfile(request).mapCatching { it.data!! }

    suspend fun changeStreamerPassword(request: ChangePasswordRequest): Result<ApiResponse<Unit>> =
        apiService.changeStreamerPassword(request)

    // ==================== Streamer Dashboard ====================

    suspend fun getStreamerLast30DaysStats(): Result<StreamerLast30DaysStatsDto> =
        apiService.getStreamerLast30DaysStats().mapCatching { it }

    suspend fun getStreamerAchievements(): Result<StreamerAchievementsDto> =
        apiService.getStreamerAchievements().mapCatching { it.data!! }

    // ==================== Streamer Wallet & Withdrawals ====================

    suspend fun getWalletTransactions(): Result<List<WalletTransactionDto>> =
        apiService.getWalletTransactions().mapCatching { it.data!! }

    suspend fun requestWithdrawal(request: WithdrawalRequestDto): Result<WithdrawalDto> =
        apiService.requestWithdrawal(request).mapCatching { it.data!! }

    suspend fun getWithdrawals(): Result<List<WithdrawalDto>> =
        apiService.getWithdrawals().mapCatching { it.data!! }

    suspend fun getLastWithdrawal(): Result<WithdrawalDto> =
        apiService.getLastWithdrawal().mapCatching { it.data!! }

    suspend fun deleteWithdrawal(id: Int): Result<ApiResponse<Unit>> =
        apiService.deleteWithdrawal(id)

    // ==================== Streamer Notifications ====================

    suspend fun getNotifications(): Result<List<NotificationDto>> =
        apiService.getNotifications().mapCatching { it.data!! }

    suspend fun markNotificationAsRead(id: Long): Result<ApiResponse<Unit>> =
        apiService.markNotificationAsRead(id)

    // ==================== Supporter Profile ====================

    suspend fun getSupporterProfile(): Result<SupporterProfileDto> =
        apiService.getSupporterProfile().mapCatching { it.data!! }

    suspend fun updateSupporterProfile(request: UpdateSupporterProfileRequest): Result<SupporterProfileDto> =
        apiService.updateSupporterProfile(request).mapCatching { it.data!! }

    suspend fun updateLeaderboardVisibility(
        request: UpdateLeaderboardVisibilityRequest
    ): Result<ApiResponse<Unit>> =
        apiService.updateLeaderboardVisibility(request)

    // ==================== Supporter Wallet ====================

    suspend fun getSupporterWalletBalance(): Result<WalletBalanceDto> =
        apiService.getSupporterWalletBalance().mapCatching { it.data!! }

    suspend fun getSupporterWalletTransactions(
        page: Int,
        pageSize: Int
    ): Result<WalletTransactionHistoryDto> =
        apiService.getSupporterWalletTransactions(page, pageSize).mapCatching { it.data!! }

    suspend fun chargeSupporterWallet(request: ChargeWalletRequest): Result<ChargeWalletResponse> =
        apiService.chargeSupporterWallet(request).mapCatching { it.data!! }

    // ==================== Support Transactions ====================

    suspend fun supportStreamer(request: SupportFromWalletRequest): Result<SupportResponse> =
        apiService.supportStreamer(request).mapCatching { it.data!! }

    suspend fun getSupportHistory(page: Int, pageSize: Int): Result<SupportHistoryListDto> =
        apiService.getSupportHistory(page, pageSize).mapCatching { it.data!! }

    suspend fun getSupporterStats(): Result<SupporterStatsDto> =
        apiService.getSupporterStats().mapCatching { it.data!! }

    suspend fun getFavoriteStreamers(limit: Int): Result<List<FavoriteStreamerDto>> =
        apiService.getFavoriteStreamers(limit).mapCatching { it.data!! }

    // ==================== Videos ====================

    suspend fun getStreamerVideos(
        categoryId: Long? = null,
        sourceType: StreamerVideoSource? = null
    ): Result<List<StreamerVideoDto>> =
        apiService.getStreamerVideos(categoryId, sourceType).mapCatching { it.data!! }

    suspend fun uploadVideo(
        request: CreateVideoRequest,
        videoFile: ByteArray
    ): Result<StreamerVideoDto> =
        apiService.uploadVideo(request, videoFile).mapCatching { it.data!! }

    suspend fun updateVideo(id: Int, request: UpdateVideoRequest): Result<StreamerVideoDto> =
        apiService.updateVideo(id, request).mapCatching { it.data!! }

    suspend fun deleteVideo(id: Int): Result<ApiResponse<Unit>> =
        apiService.deleteVideo(id)

    suspend fun toggleVideoActive(id: Int): Result<ApiResponse<Unit>> =
        apiService.toggleVideoActive(id)

    suspend fun getStorageInfo(): Result<StorageInfoDto> =
        apiService.getStorageInfo().mapCatching { it.data!! }

    suspend fun getVideoPlayUrl(id: Int): Result<String> =
        apiService.getVideoPlayUrl(id).mapCatching { it.data!! }

    // ==================== Alerts ====================

    suspend fun getAlerts(
        alertType: AlertType? = null,
        isEnabled: Boolean? = null
    ): Result<List<StreamerAlertDto>> =
        apiService.getAlerts(alertType, isEnabled).mapCatching { it.data!! }

    suspend fun getAlertById(id: Long): Result<StreamerAlertDto> =
        apiService.getAlertById(id).mapCatching { it.data!! }

    suspend fun createAlert(request: CreateAlertRequest): Result<StreamerAlertDto> =
        apiService.createAlert(request).mapCatching { it.data!! }

    suspend fun updateAlert(id: Long, request: UpdateAlertRequest): Result<StreamerAlertDto> =
        apiService.updateAlert(id, request).mapCatching { it.data!! }

    suspend fun deleteAlert(id: Long): Result<ApiResponse<Unit>> =
        apiService.deleteAlert(id)

    suspend fun toggleAlert(id: Long): Result<StreamerAlertDto> =
        apiService.toggleAlert(id).mapCatching { it.data!! }

    suspend fun getAlertOptions(): Result<AlertOptionsDto> =
        apiService.getAlertOptions().mapCatching { it.data!! }

    suspend fun getAlertCategoriesWithVideos(): Result<List<VideoCategoryDto>> =
        apiService.getAlertCategoriesWithVideos().mapCatching { it.data!! }

    // ==================== Alert Events ====================

    suspend fun getAlertQueue(): Result<AlertQueueDto> =
        apiService.getAlertQueue().mapCatching { it.data!! }

    suspend fun getNextAlert(): Result<AlertEventDto?> =
        apiService.getNextAlert().mapCatching { it.data }

    suspend fun markAlertAsPlayed(id: Long): Result<ApiResponse<Unit>> =
        apiService.markAlertAsPlayed(id)

    // ==================== Goals ====================

    suspend fun getGoals(): Result<List<GoalDto>> =
        apiService.getGoals().mapCatching { it.data!! }

    suspend fun getGoalById(id: Long): Result<GoalDto> =
        apiService.getGoalById(id).mapCatching { it.data!! }

    suspend fun createGoal(request: CreateGoalRequest): Result<GoalDto> =
        apiService.createGoal(request).mapCatching { it.data!! }

    suspend fun updateGoal(id: Long, request: UpdateGoalRequest): Result<GoalDto> =
        apiService.updateGoal(id, request).mapCatching { it.data!! }

    suspend fun deleteGoal(id: Long): Result<ApiResponse<Unit>> =
        apiService.deleteGoal(id)

    suspend fun getGoalConfig(): Result<MonetaryGoalConfigDto> =
        apiService.getGoalConfig().mapCatching { it.data!! }

    suspend fun saveGoalConfig(request: SaveMonetaryGoalConfigRequest): Result<MonetaryGoalConfigDto> =
        apiService.saveGoalConfig(request).mapCatching { it.data!! }

    suspend fun resetGoal(): Result<ApiResponse<Unit>> =
        apiService.resetGoal()

    suspend fun cancelGoal(): Result<ApiResponse<Unit>> =
        apiService.cancelGoal()

    suspend fun getGoalHistory(page: Int, pageSize: Int): Result<PaginatedResponse<GoalDto>> =
        apiService.getGoalHistory(page, pageSize).mapCatching { it.data!! }

    suspend fun getGoalContributions(
        goalId: Long,
        page: Int,
        pageSize: Int
    ): Result<PaginatedResponse<GoalContributionDto>> =
        apiService.getGoalContributions(goalId, page, pageSize).mapCatching { it.data!! }

    suspend fun getGoalStats(): Result<GoalStatsDto> =
        apiService.getGoalStats().mapCatching { it.data!! }

    suspend fun getGoalWidget(streamerId: String): Result<GoalWidgetDto> =
        apiService.getGoalWidget(streamerId).mapCatching { it.data!! }

    // ==================== Leaderboard ====================

    suspend fun getTopSupporters(limit: Int): Result<List<TopSupporterSimpleDto>> =
        apiService.getTopSupporters(limit).mapCatching { it.data!! }

    suspend fun getTopSupportersMonthly(
        year: Int,
        month: Int,
        limit: Int
    ): Result<List<TopSupporterSimpleDto>> =
        apiService.getTopSupportersMonthly(year, month, limit).mapCatching { it.data!! }

    suspend fun getTopStreamers(limit: Int): Result<List<TopStreamerSimpleDto>> =
        apiService.getTopStreamers(limit).mapCatching { it.data!! }

    suspend fun getTopStreamersMonthly(
        year: Int,
        month: Int,
        limit: Int
    ): Result<List<TopStreamerSimpleDto>> =
        apiService.getTopStreamersMonthly(year, month, limit).mapCatching { it.data!! }

    suspend fun getLatestSupports(limit: Int): Result<List<LatestSupportDto>> =
        apiService.getLatestSupports(limit).mapCatching { it.data!! }

    suspend fun getLatestSupportsByStreamerId(
        streamerId: String,
        limit: Int
    ): Result<List<LatestSupportDto>> =
        apiService.getLatestSupportsByStreamerId(streamerId, limit).mapCatching { it.data!! }

    suspend fun getLatestSupportsByUsername(
        username: String,
        limit: Int
    ): Result<List<LatestSupportDto>> =
        apiService.getLatestSupportsByUsername(username, limit).mapCatching { it.data!! }

    // ==================== Last Supporter Settings ====================

    suspend fun getLastSupporterSettings(): Result<LastSupporterSettingsDto> =
        apiService.getLastSupporterSettings().mapCatching { it.data!! }

    suspend fun getLastSupporterSettingsByUsername(username: String): Result<LastSupporterSettingsDto> =
        apiService.getLastSupporterSettingsByUsername(username).mapCatching { it.data!! }

    suspend fun saveLastSupporterSettings(request: LastSupporterSettingsRequest): Result<LastSupporterSettingsDto> =
        apiService.saveLastSupporterSettings(request).mapCatching { it.data!! }

    suspend fun updateLastSupporterSettings(request: LastSupporterSettingsRequest): Result<LastSupporterSettingsDto> =
        apiService.updateLastSupporterSettings(request).mapCatching { it.data!! }

    suspend fun getLastSupporterWidget(username: String): Result<LastSupporterWidgetDto> =
        apiService.getLastSupporterWidget(username).mapCatching { it.data!! }

    // ==================== Public APIs ====================

    suspend fun getFeaturedStreamers(limit: Int): Result<List<Any>> =
        apiService.getFeaturedStreamers(limit).mapCatching { it.data!! }

    suspend fun searchStreamers(query: String, limit: Int): Result<List<Any>> =
        apiService.searchStreamers(query, limit).mapCatching { it.data!! }

    suspend fun getHomeVideos(): Result<List<Any>> =
        apiService.getHomeVideos().mapCatching { it.data!! }

    suspend fun getActiveAnnouncements(): Result<List<Any>> =
        apiService.getActiveAnnouncements().mapCatching { it.data!! }

    suspend fun getStoreCategories(userType: String? = null): Result<List<Any>> =
        apiService.getStoreCategories(userType).mapCatching { it.data!! }

    suspend fun getStoreVideos(
        categoryId: Long? = null,
        searchTerm: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        page: Int = 1,
        pageSize: Int = 20
    ): Result<PaginatedResponse<Any>> =
        apiService.getStoreVideos(categoryId, searchTerm, minPrice, maxPrice, page, pageSize)
            .mapCatching { it.data!! }

    suspend fun getStoreVideoById(id: Long): Result<Any> =
        apiService.getStoreVideoById(id).mapCatching { it.data!! }

    suspend fun getCart(): Result<Any> =
        apiService.getCart().mapCatching { it.data!! }

}