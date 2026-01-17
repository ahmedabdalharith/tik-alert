package apps.projectegy.tikalert.data.remote

import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.logging.Log
import io.ktor.client.call.*
import io.ktor.client.plugins.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.*
import io.ktor.client.statement.*
import io.ktor.http.*

class KtorApiService(apiClient: KtorApiClient) {

    companion object {
        private const val TAG = "📡 SERVICE"
    }

    val client = apiClient.client

    // ==================== Authentication Endpoints ====================

    suspend fun registerStreamer(request: StreamerRegisterRequest): Result<ApiResponse<StreamerAuthResponse>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_REGISTER, "Register Streamer") {
            client.post(BaseUrl.Endpoints.STREAMER_REGISTER) { setBody(request) }.body()
        }

    suspend fun loginStreamer(request: StreamerLoginRequest): Result<ApiResponse<StreamerAuthResponse>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_LOGIN, "Login Streamer") {
            client.post(BaseUrl.Endpoints.STREAMER_LOGIN) { setBody(request) }.body()
        }

    suspend fun verifyStreamerOtp(code: String): Result<ApiResponse<StreamerAuthResponse>> =
        safeApiCall(BaseUrl.Endpoints.VERIFY_OTP, "Verify OTP") {
            client.post(BaseUrl.Endpoints.VERIFY_OTP) { setBody(VerifyOtpRequest(code)) }.body()
        }

    suspend fun resendStreamerOtp(): Result<ApiResponse<Unit>> =
        safeApiCall(BaseUrl.Endpoints.RESEND_OTP, "Resend OTP") {
            client.post(BaseUrl.Endpoints.RESEND_OTP).body()
        }

    suspend fun forgotPassword(request: ForgotPasswordRequest): Result<ApiResponse<Unit>> =
        safeApiCall(BaseUrl.Endpoints.FORGOT_PASSWORD, "Forgot Password") {
            client.post(BaseUrl.Endpoints.FORGOT_PASSWORD) { setBody(request) }.body()
        }

    suspend fun resetPassword(request: ResetPasswordRequest): Result<ApiResponse<Unit>> =
        safeApiCall(BaseUrl.Endpoints.RESET_PASSWORD, "Reset Password") {
            client.post(BaseUrl.Endpoints.RESET_PASSWORD) { setBody(request) }.body()
        }

    suspend fun getStreamerKycStatus(streamerId: String): Result<ApiResponse<VerificationStatusDto>> =
        safeApiCall("/api/auth/streamer/kyc-status", "Get KYC Status") {
            client.get("/api/auth/streamer/kyc-status") { parameter("streamerId", streamerId) }.body()
        }

    suspend fun getStreamerAccessStatus(streamerId: String): Result<ApiResponse<AccessStatusDto>> =
        safeApiCall("/api/auth/streamer/access-status", "Get Access Status") {
            client.get("/api/auth/streamer/access-status") { parameter("streamerId", streamerId) }.body()
        }

    suspend fun registerSupporter(request: SupporterRegisterRequest): Result<ApiResponse<SupporterAuthResponse>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_REGISTER, "Register Supporter") {
            client.post(BaseUrl.Endpoints.SUPPORTER_REGISTER) { setBody(request) }.body()
        }

    suspend fun loginSupporter(request: SupporterLoginRequest): Result<ApiResponse<SupporterAuthResponse>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_LOGIN, "Login Supporter") {
            client.post(BaseUrl.Endpoints.SUPPORTER_LOGIN) { setBody(request) }.body()
        }

    suspend fun verifySupporterOtp(code: String): Result<ApiResponse<SupporterAuthResponse>> =
        safeApiCall("/api/auth/supporter/verify-otp", "Verify Supporter OTP") {
            client.post("/api/auth/supporter/verify-otp") { setBody(VerifyOtpRequest(code)) }.body()
        }

    suspend fun resendSupporterOtp(): Result<ApiResponse<Unit>> =
        safeApiCall("/api/auth/supporter/resend-otp", "Resend Supporter OTP") {
            client.post("/api/auth/supporter/resend-otp").body()
        }

    suspend fun changeSupporterPassword(request: ChangeSupporterPasswordRequest): Result<ApiResponse<Unit>> =
        safeApiCall("/api/auth/supporter/change-password", "Change Supporter Password") {
            client.post("/api/auth/supporter/change-password") { setBody(request) }.body()
        }

    // ==================== Streamer Profile Endpoints ====================

    suspend fun getStreamerProfile(): Result<ApiResponse<StreamerProfileDto>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_PROFILE, "Get Streamer Profile") {
            client.get(BaseUrl.Endpoints.STREAMER_PROFILE).body()
        }

    suspend fun getStreamerProfileByUsername(username: String): Result<ApiResponse<StreamerProfileDto>> =
        safeApiCall("/api/Streamer/profile/$username", "Get Streamer Profile By Username") {
            client.get("/api/Streamer/profile/$username").body()
        }

    suspend fun updateStreamerProfile(request: UpdateStreamerProfileRequest): Result<ApiResponse<StreamerProfileDto>> =
        safeApiCall(BaseUrl.Endpoints.UPDATE_STREAMER_PROFILE, "Update Streamer Profile") {
            client.put(BaseUrl.Endpoints.UPDATE_STREAMER_PROFILE) { setBody(request) }.body()
        }

    suspend fun changeStreamerPassword(request: ChangePasswordRequest): Result<ApiResponse<Unit>> =
        safeApiCall("/api/Streamer/change-password", "Change Streamer Password") {
            client.post("/api/Streamer/change-password") { setBody(request) }.body()
        }

    suspend fun getStreamerLast30DaysStats(): Result<StreamerLast30DaysStatsDto> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_DASHBOARD_30DAYS, "Get Last 30 Days Stats") {
            client.get(BaseUrl.Endpoints.STREAMER_DASHBOARD_30DAYS).body()
        }

    suspend fun getStreamerAchievements(): Result<ApiResponse<StreamerAchievementsDto>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_ACHIEVEMENTS, "Get Achievements") {
            client.get(BaseUrl.Endpoints.STREAMER_ACHIEVEMENTS).body()
        }

    // ==================== Streamer Wallet Endpoints ====================

    suspend fun getWalletTransactions(): Result<ApiResponse<List<WalletTransactionDto>>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_WALLET_TRANSACTIONS, "Get Wallet Transactions") {
            client.get(BaseUrl.Endpoints.STREAMER_WALLET_TRANSACTIONS).body()
        }

    suspend fun requestWithdrawal(request: WithdrawalRequestDto): Result<ApiResponse<WithdrawalDto>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_WITHDRAWAL, "Request Withdrawal") {
            client.post(BaseUrl.Endpoints.STREAMER_WITHDRAWAL) { setBody(request) }.body()
        }

    suspend fun getWithdrawals(): Result<ApiResponse<List<WithdrawalDto>>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_WITHDRAWALS, "Get Withdrawals") {
            client.get(BaseUrl.Endpoints.STREAMER_WITHDRAWALS).body()
        }

    suspend fun getLastWithdrawal(): Result<ApiResponse<WithdrawalDto>> =
        safeApiCall("/api/Streamer/LastWithdrawal", "Get Last Withdrawal") {
            client.get("/api/Streamer/LastWithdrawal").body()
        }

    suspend fun deleteWithdrawal(id: Int): Result<ApiResponse<Unit>> =
        safeApiCall("${BaseUrl.Endpoints.STREAMER_WITHDRAWAL}/$id", "Delete Withdrawal") {
            client.delete("${BaseUrl.Endpoints.STREAMER_WITHDRAWAL}/$id").body()
        }

    // ==================== Streamer Notifications ====================

    suspend fun getNotifications(): Result<ApiResponse<List<NotificationDto>>> =
        safeApiCall("/api/Streamer/notifications", "Get Notifications") {
            client.get("/api/Streamer/notifications").body()
        }

    suspend fun markNotificationAsRead(id: Long): Result<ApiResponse<Unit>> =
        safeApiCall("/api/Streamer/notifications/$id/read", "Mark Notification As Read") {
            client.post("/api/Streamer/notifications/$id/read").body()
        }

    // ==================== Video Endpoints ====================

    suspend fun getStreamerVideos(
        categoryId: Long? = null,
        sourceType: StreamerVideoSource? = null
    ): Result<ApiResponse<List<StreamerVideoDto>>> =
        safeApiCall(BaseUrl.Endpoints.STREAMER_VIDEOS, "Get Streamer Videos") {
            client.get(BaseUrl.Endpoints.STREAMER_VIDEOS) {
                categoryId?.let { parameter("categoryId", it) }
                sourceType?.let { parameter("sourceType", it.name) }
            }.body()
        }

    suspend fun uploadVideo(
        request: CreateVideoRequest,
        videoFile: ByteArray,
        onProgress: (Float) -> Unit = {}
    ): Result<ApiResponse<StreamerVideoDto>> =
        safeApiCall(BaseUrl.Endpoints.UPLOAD_VIDEO, "Upload Video") {
            client.post(BaseUrl.Endpoints.UPLOAD_VIDEO) {
                setBody(
                    MultiPartFormDataContent(
                        formData {
                            append("videoFile", videoFile, Headers.build {
                                append(HttpHeaders.ContentType, "video/mp4")
                                append(HttpHeaders.ContentDisposition, "filename=\"${request.name}.mp4\"")
                            })
                            append("name", request.name)
                            request.description?.let { append("description", it) }
                            request.categoryId?.let { append("categoryId", it.toString()) }
                            request.durationInSeconds?.let { append("durationInSeconds", it.toString()) }
                        }
                    )
                )
                onUpload { bytesSentTotal, contentLength ->
                    contentLength?.let {
                        if (it > 0) {
                            val progress = bytesSentTotal.toFloat() / it.toFloat()
                            onProgress(progress)
                            Log.d(TAG, "📤 Upload Progress: ${(progress * 100).toInt()}%")
                        }
                    }
                }
            }.body()
        }

    suspend fun updateVideo(id: Int, request: UpdateVideoRequest): Result<ApiResponse<StreamerVideoDto>> =
        safeApiCall("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id", "Update Video") {
            client.put("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id") { setBody(request) }.body()
        }

    suspend fun deleteVideo(id: Int): Result<ApiResponse<Unit>> =
        safeApiCall("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id", "Delete Video") {
            client.delete("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id").body()
        }

    suspend fun toggleVideoActive(id: Int): Result<ApiResponse<Unit>> =
        safeApiCall("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id/toggle-active", "Toggle Video Active") {
            client.post("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id/toggle-active").body()
        }

    suspend fun getStorageInfo(): Result<ApiResponse<StorageInfoDto>> =
        safeApiCall(BaseUrl.Endpoints.STORAGE_INFO, "Get Storage Info") {
            client.get(BaseUrl.Endpoints.STORAGE_INFO).body()
        }

    suspend fun getVideoPlayUrl(id: Int): Result<ApiResponse<String>> =
        safeApiCall("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id/play-url", "Get Video Play URL") {
            client.get("${BaseUrl.Endpoints.STREAMER_VIDEOS}/$id/play-url").body()
        }

    // ==================== Alert Endpoints ====================

    suspend fun getAlerts(
        alertType: AlertType? = null,
        isEnabled: Boolean? = null
    ): Result<ApiResponse<List<StreamerAlertDto>>> =
        safeApiCall(BaseUrl.Endpoints.ALERTS, "Get Alerts") {
            client.get(BaseUrl.Endpoints.ALERTS) {
                alertType?.let { parameter("alertType", it.name) }
                isEnabled?.let { parameter("isEnabled", it) }
            }.body()
        }

    suspend fun getAlertById(id: Long): Result<ApiResponse<StreamerAlertDto>> =
        safeApiCall("${BaseUrl.Endpoints.ALERTS}/$id", "Get Alert By ID") {
            client.get("${BaseUrl.Endpoints.ALERTS}/$id").body()
        }

    suspend fun createAlert(request: CreateAlertRequest): Result<ApiResponse<StreamerAlertDto>> =
        safeApiCall(BaseUrl.Endpoints.ALERTS, "Create Alert") {
            client.post(BaseUrl.Endpoints.ALERTS) { setBody(request) }.body()
        }

    suspend fun updateAlert(id: Long, request: UpdateAlertRequest): Result<ApiResponse<StreamerAlertDto>> =
        safeApiCall("${BaseUrl.Endpoints.ALERTS}/$id", "Update Alert") {
            client.put("${BaseUrl.Endpoints.ALERTS}/$id") { setBody(request) }.body()
        }

    suspend fun deleteAlert(id: Long): Result<ApiResponse<Unit>> =
        safeApiCall("${BaseUrl.Endpoints.ALERTS}/$id", "Delete Alert") {
            client.delete("${BaseUrl.Endpoints.ALERTS}/$id").body()
        }

    suspend fun toggleAlert(id: Long): Result<ApiResponse<StreamerAlertDto>> =
        safeApiCall("${BaseUrl.Endpoints.ALERTS}/$id/toggle", "Toggle Alert") {
            client.post("${BaseUrl.Endpoints.ALERTS}/$id/toggle").body()
        }

    suspend fun getAlertOptions(): Result<ApiResponse<AlertOptionsDto>> =
        safeApiCall(BaseUrl.Endpoints.ALERT_OPTIONS, "Get Alert Options") {
            client.get(BaseUrl.Endpoints.ALERT_OPTIONS).body()
        }

    suspend fun getAlertCategoriesWithVideos(): Result<ApiResponse<List<VideoCategoryDto>>> =
        safeApiCall(BaseUrl.Endpoints.ALERT_CATEGORIES, "Get Alert Categories") {
            client.get(BaseUrl.Endpoints.ALERT_CATEGORIES).body()
        }

    // ==================== Alert Events ====================

    suspend fun getAlertQueue(): Result<ApiResponse<AlertQueueDto>> =
        safeApiCall("/api/AlertEvent/queue", "Get Alert Queue") {
            client.get("/api/AlertEvent/queue").body()
        }

    suspend fun getNextAlert(): Result<ApiResponse<AlertEventDto?>> =
        safeApiCall("/api/AlertEvent/next", "Get Next Alert") {
            client.get("/api/AlertEvent/next").body()
        }

    suspend fun markAlertAsPlayed(id: Long): Result<ApiResponse<Unit>> =
        safeApiCall("/api/AlertEvent/$id/played", "Mark Alert As Played") {
            client.post("/api/AlertEvent/$id/played").body()
        }

    // ==================== Supporter Endpoints ====================

    suspend fun getSupporterProfile(): Result<ApiResponse<SupporterProfileDto>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_PROFILE, "Get Supporter Profile") {
            client.get(BaseUrl.Endpoints.SUPPORTER_PROFILE).body()
        }

    suspend fun updateSupporterProfile(request: UpdateSupporterProfileRequest): Result<ApiResponse<SupporterProfileDto>> =
        safeApiCall(BaseUrl.Endpoints.UPDATE_SUPPORTER_PROFILE, "Update Supporter Profile") {
            client.put(BaseUrl.Endpoints.UPDATE_SUPPORTER_PROFILE) { setBody(request) }.body()
        }

    suspend fun updateLeaderboardVisibility(request: UpdateLeaderboardVisibilityRequest): Result<ApiResponse<Unit>> =
        safeApiCall("/api/Supporter/leaderboard-visibility", "Update Leaderboard Visibility") {
            client.put("/api/Supporter/leaderboard-visibility") { setBody(request) }.body()
        }

    suspend fun getSupporterWalletBalance(): Result<ApiResponse<WalletBalanceDto>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_WALLET_BALANCE, "Get Wallet Balance") {
            client.get(BaseUrl.Endpoints.SUPPORTER_WALLET_BALANCE).body()
        }

    suspend fun getSupporterWalletTransactions(page: Int, pageSize: Int): Result<ApiResponse<WalletTransactionHistoryDto>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_WALLET_TRANSACTIONS, "Get Wallet Transactions") {
            client.get(BaseUrl.Endpoints.SUPPORTER_WALLET_TRANSACTIONS) {
                parameter("page", page)
                parameter("pageSize", pageSize)
            }.body()
        }

    suspend fun chargeSupporterWallet(request: ChargeWalletRequest): Result<ApiResponse<ChargeWalletResponse>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_WALLET_CHARGE, "Charge Wallet") {
            client.post(BaseUrl.Endpoints.SUPPORTER_WALLET_CHARGE) { setBody(request) }.body()
        }

    suspend fun supportStreamer(request: SupportFromWalletRequest): Result<ApiResponse<SupportResponse>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_SUPPORT, "Support Streamer") {
            client.post(BaseUrl.Endpoints.SUPPORTER_SUPPORT) { setBody(request) }.body()
        }

    suspend fun getSupportHistory(page: Int, pageSize: Int): Result<ApiResponse<SupportHistoryListDto>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_SUPPORTS, "Get Support History") {
            client.get(BaseUrl.Endpoints.SUPPORTER_SUPPORTS) {
                parameter("page", page)
                parameter("pageSize", pageSize)
            }.body()
        }

    suspend fun getSupporterStats(): Result<ApiResponse<SupporterStatsDto>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_STATS, "Get Supporter Stats") {
            client.get(BaseUrl.Endpoints.SUPPORTER_STATS).body()
        }

    suspend fun getFavoriteStreamers(limit: Int): Result<ApiResponse<List<FavoriteStreamerDto>>> =
        safeApiCall(BaseUrl.Endpoints.SUPPORTER_FAVORITE_STREAMERS, "Get Favorite Streamers") {
            client.get(BaseUrl.Endpoints.SUPPORTER_FAVORITE_STREAMERS) {
                parameter("limit", limit)
            }.body()
        }

    // ==================== Goals ====================

    suspend fun getGoals(): Result<ApiResponse<List<GoalDto>>> =
        safeApiCall(BaseUrl.Endpoints.GOALS, "Get Goals") {
            client.get(BaseUrl.Endpoints.GOALS).body()
        }

    suspend fun getGoalById(id: Long): Result<ApiResponse<GoalDto>> =
        safeApiCall("${BaseUrl.Endpoints.GOALS}/$id", "Get Goal By ID") {
            client.get("${BaseUrl.Endpoints.GOALS}/$id").body()
        }

    suspend fun createGoal(request: CreateGoalRequest): Result<ApiResponse<GoalDto>> =
        safeApiCall(BaseUrl.Endpoints.GOALS, "Create Goal") {
            client.post(BaseUrl.Endpoints.GOALS) { setBody(request) }.body()
        }

    suspend fun updateGoal(id: Long, request: UpdateGoalRequest): Result<ApiResponse<GoalDto>> =
        safeApiCall("${BaseUrl.Endpoints.GOALS}/$id", "Update Goal") {
            client.put("${BaseUrl.Endpoints.GOALS}/$id") { setBody(request) }.body()
        }

    suspend fun deleteGoal(id: Long): Result<ApiResponse<Unit>> =
        safeApiCall("${BaseUrl.Endpoints.GOALS}/$id", "Delete Goal") {
            client.delete("${BaseUrl.Endpoints.GOALS}/$id").body()
        }

    suspend fun getGoalConfig(): Result<ApiResponse<MonetaryGoalConfigDto>> =
        safeApiCall(BaseUrl.Endpoints.GOAL_CONFIG, "Get Goal Config") {
            client.get(BaseUrl.Endpoints.GOAL_CONFIG).body()
        }

    suspend fun saveGoalConfig(request: SaveMonetaryGoalConfigRequest): Result<ApiResponse<MonetaryGoalConfigDto>> =
        safeApiCall(BaseUrl.Endpoints.GOAL_CONFIG, "Save Goal Config") {
            client.post(BaseUrl.Endpoints.GOAL_CONFIG) { setBody(request) }.body()
        }

    suspend fun resetGoal(): Result<ApiResponse<Unit>> =
        safeApiCall(BaseUrl.Endpoints.RESET_GOAL, "Reset Goal") {
            client.post(BaseUrl.Endpoints.RESET_GOAL).body()
        }

    suspend fun cancelGoal(): Result<ApiResponse<Unit>> =
        safeApiCall("/api/Streamer/goal/cancel", "Cancel Goal") {
            client.post("/api/Streamer/goal/cancel").body()
        }

    suspend fun getGoalHistory(page: Int, pageSize: Int): Result<ApiResponse<PaginatedResponse<GoalDto>>> =
        safeApiCall(BaseUrl.Endpoints.GOAL_HISTORY, "Get Goal History") {
            client.get(BaseUrl.Endpoints.GOAL_HISTORY) {
                parameter("page", page)
                parameter("pageSize", pageSize)
            }.body()
        }

    suspend fun getGoalContributions(goalId: Long, page: Int, pageSize: Int): Result<ApiResponse<PaginatedResponse<GoalContributionDto>>> =
        safeApiCall("/api/StreamerGoal/$goalId/contributions", "Get Goal Contributions") {
            client.get("/api/StreamerGoal/$goalId/contributions") {
                parameter("page", page)
                parameter("pageSize", pageSize)
            }.body()
        }

    suspend fun getGoalStats(): Result<ApiResponse<GoalStatsDto>> =
        safeApiCall("/api/Streamer/goal/stats", "Get Goal Stats") {
            client.get("/api/Streamer/goal/stats").body()
        }

    suspend fun getGoalWidget(streamerId: String): Result<ApiResponse<GoalWidgetDto>> =
        safeApiCall("/api/public/goal-widget/$streamerId", "Get Goal Widget") {
            client.get("/api/public/goal-widget/$streamerId").body()
        }

    // ==================== Leaderboard Endpoints ====================

    suspend fun getTopSupporters(limit: Int): Result<ApiResponse<List<TopSupporterSimpleDto>>> =
        safeApiCall(BaseUrl.Endpoints.TOP_SUPPORTERS, "Get Top Supporters") {
            client.get(BaseUrl.Endpoints.TOP_SUPPORTERS) {
                parameter("limit", limit)
            }.body()
        }

    suspend fun getTopSupportersMonthly(year: Int, month: Int, limit: Int): Result<ApiResponse<List<TopSupporterSimpleDto>>> =
        safeApiCall(BaseUrl.Endpoints.TOP_SUPPORTERS_MONTHLY, "Get Top Supporters Monthly") {
            client.get(BaseUrl.Endpoints.TOP_SUPPORTERS_MONTHLY) {
                parameter("year", year)
                parameter("month", month)
                parameter("limit", limit)
            }.body()
        }

    suspend fun getTopStreamers(limit: Int): Result<ApiResponse<List<TopStreamerSimpleDto>>> =
        safeApiCall(BaseUrl.Endpoints.TOP_STREAMERS, "Get Top Streamers") {
            client.get(BaseUrl.Endpoints.TOP_STREAMERS) {
                parameter("limit", limit)
            }.body()
        }

    suspend fun getTopStreamersMonthly(year: Int, month: Int, limit: Int): Result<ApiResponse<List<TopStreamerSimpleDto>>> =
        safeApiCall(BaseUrl.Endpoints.TOP_STREAMERS_MONTHLY, "Get Top Streamers Monthly") {
            client.get(BaseUrl.Endpoints.TOP_STREAMERS_MONTHLY) {
                parameter("year", year)
                parameter("month", month)
                parameter("limit", limit)
            }.body()
        }

    suspend fun getLatestSupports(limit: Int): Result<ApiResponse<List<LatestSupportDto>>> =
        safeApiCall(BaseUrl.Endpoints.LATEST_SUPPORTS, "Get Latest Supports") {
            client.get(BaseUrl.Endpoints.LATEST_SUPPORTS) {
                parameter("limit", limit)
            }.body()
        }

    suspend fun getLatestSupportsByStreamerId(streamerId: String, limit: Int): Result<ApiResponse<List<LatestSupportDto>>> =
        safeApiCall("${BaseUrl.Endpoints.LATEST_SUPPORTS}/streamer/$streamerId", "Get Latest Supports By Streamer") {
            client.get("${BaseUrl.Endpoints.LATEST_SUPPORTS}/streamer/$streamerId") {
                parameter("limit", limit)
            }.body()
        }

    suspend fun getLatestSupportsByUsername(username: String, limit: Int): Result<ApiResponse<List<LatestSupportDto>>> =
        safeApiCall("${BaseUrl.Endpoints.LATEST_SUPPORTS}/username/$username", "Get Latest Supports By Username") {
            client.get("${BaseUrl.Endpoints.LATEST_SUPPORTS}/username/$username") {
                parameter("limit", limit)
            }.body()
        }

    // ==================== Last Supporter Settings ====================

    suspend fun getLastSupporterSettings(): Result<ApiResponse<LastSupporterSettingsDto>> =
        safeApiCall("/api/Streamer/last-supporter-settings", "Get Last Supporter Settings") {
            client.get("/api/Streamer/last-supporter-settings").body()
        }

    suspend fun getLastSupporterSettingsByUsername(username: String): Result<ApiResponse<LastSupporterSettingsDto>> =
        safeApiCall("/api/public/last-supporter-settings/$username", "Get Last Supporter Settings By Username") {
            client.get("/api/public/last-supporter-settings/$username").body()
        }

    suspend fun saveLastSupporterSettings(request: LastSupporterSettingsRequest): Result<ApiResponse<LastSupporterSettingsDto>> =
        safeApiCall("/api/Streamer/last-supporter-settings", "Save Last Supporter Settings") {
            client.post("/api/Streamer/last-supporter-settings") { setBody(request) }.body()
        }

    suspend fun updateLastSupporterSettings(request: LastSupporterSettingsRequest): Result<ApiResponse<LastSupporterSettingsDto>> =
        safeApiCall("/api/Streamer/last-supporter-settings", "Update Last Supporter Settings") {
            client.put("/api/Streamer/last-supporter-settings") { setBody(request) }.body()
        }

    suspend fun getLastSupporterWidget(username: String): Result<ApiResponse<LastSupporterWidgetDto>> =
        safeApiCall("/api/public/last-supporter-widget/$username", "Get Last Supporter Widget") {
            client.get("/api/public/last-supporter-widget/$username").body()
        }

    // ==================== Public APIs ====================

    suspend fun getFeaturedStreamers(limit: Int): Result<ApiResponse<List<Any>>> =
        safeApiCall(BaseUrl.Endpoints.FEATURED_STREAMERS, "Get Featured Streamers") {
            client.get(BaseUrl.Endpoints.FEATURED_STREAMERS) {
                parameter("limit", limit)
            }.body()
        }

    suspend fun searchStreamers(query: String, limit: Int): Result<ApiResponse<List<Any>>> =
        safeApiCall(BaseUrl.Endpoints.SEARCH_STREAMERS, "Search Streamers") {
            client.get(BaseUrl.Endpoints.SEARCH_STREAMERS) {
                parameter("query", query)
                parameter("limit", limit)
            }.body()
        }

    suspend fun getHomeVideos(): Result<ApiResponse<List<Any>>> =
        safeApiCall(BaseUrl.Endpoints.HOME_VIDEOS, "Get Home Videos") {
            client.get(BaseUrl.Endpoints.HOME_VIDEOS).body()
        }

    suspend fun getActiveAnnouncements(): Result<ApiResponse<List<AnnouncementDto>>> =
        safeApiCall(BaseUrl.Endpoints.ACTIVE_ANNOUNCEMENTS, "Get Active Announcements") {
            client.get(BaseUrl.Endpoints.ACTIVE_ANNOUNCEMENTS).body()
        }

    // ==================== Store ====================

    suspend fun getStoreCategories(userType: String?): Result<ApiResponse<List<StoreCategoryDto>>> =
        safeApiCall(BaseUrl.Endpoints.STORE_CATEGORIES, "Get Store Categories") {
            client.get(BaseUrl.Endpoints.STORE_CATEGORIES) {
                userType?.let { parameter("userType", it) }
            }.body()
        }

    suspend fun getStoreVideos(
        categoryId: Long?,
        searchTerm: String?,
        minPrice: Double?,
        maxPrice: Double?,
        page: Int,
        pageSize: Int
    ): Result<ApiResponse<PaginatedResponse<Any>>> =
        safeApiCall(BaseUrl.Endpoints.STORE_VIDEOS, "Get Store Videos") {
            client.get(BaseUrl.Endpoints.STORE_VIDEOS) {
                categoryId?.let { parameter("categoryId", it) }
                searchTerm?.let { parameter("searchTerm", it) }
                minPrice?.let { parameter("minPrice", it) }
                maxPrice?.let { parameter("maxPrice", it) }
                parameter("page", page)
                parameter("pageSize", pageSize)
            }.body()
        }

    suspend fun getStoreVideoById(id: Long): Result<ApiResponse<Any>> =
        safeApiCall("${BaseUrl.Endpoints.STORE_VIDEOS}/$id", "Get Store Video By ID") {
            client.get("${BaseUrl.Endpoints.STORE_VIDEOS}/$id").body()
        }

    suspend fun getCart(): Result<ApiResponse<Any>> =
        safeApiCall(BaseUrl.Endpoints.STORE_CART, "Get Cart") {
            client.get(BaseUrl.Endpoints.STORE_CART).body()
        }

// ==================== Helper Functions ====================

    /**
     * Safe API call wrapper with error handling and logging
     */
    suspend fun <T> safeApiCall(
        endpoint: String,
        operation: String,
        apiCall: suspend () -> T
    ): Result<T> {
        return try {
            Log.d(TAG, "╔═══════════════════════════════════════")
            Log.d(TAG, "║ 📤 REQUEST: $operation")
            Log.d(TAG, "║ Endpoint: $endpoint")
            Log.d(TAG, "╚═══════════════════════════════════════")

            val result = apiCall()

            Log.d(TAG, "✅ SUCCESS: $operation")
            Result.success(result)

        } catch (e: ClientRequestException) {
            // 4xx errors
            Log.e(TAG, "❌ CLIENT ERROR: $operation", e)
            Log.e(TAG, "Status: ${e.response.status.value}")
            Log.e(TAG, "Message: ${e.message}")

            handleClientException(e, operation)

        } catch (e: ServerResponseException) {
            // 5xx errors
            Log.e(TAG, "❌ SERVER ERROR: $operation", e)
            Log.e(TAG, "Status: ${e.response.status.value}")
            Log.e(TAG, "Message: ${e.message}")

            Result.failure(Exception("Server error: ${e.message}"))

        } catch (e: HttpRequestTimeoutException) {
            // Timeout
            Log.e(TAG, "⏱️ TIMEOUT: $operation", e)
            Result.failure(Exception("Request timeout. Please check your connection."))

        } catch (e: Exception) {
            // Other errors
            Log.e(TAG, "❌ ERROR: $operation", e)
            Result.failure(e)
        }
    }

    private suspend fun <T> handleClientException(
        exception: ClientRequestException,
        operation: String
    ): Result<T> {
        return when (exception.response.status) {
            HttpStatusCode.Unauthorized -> {
                Log.w(TAG, "🔒 Unauthorized - Token may be expired")
                Result.failure(Exception("Session expired. Please login again."))
            }
            HttpStatusCode.Forbidden -> {
                Result.failure(Exception("Access denied. You don't have permission."))
            }
            HttpStatusCode.NotFound -> {
                Result.failure(Exception("Resource not found."))
            }
            HttpStatusCode.BadRequest -> {
                try {
                    val errorBody = exception.response.bodyAsText()
                    Log.e(TAG, "Bad Request Body: $errorBody")
                    Result.failure(Exception("Invalid request: $errorBody"))
                } catch (e: Exception) {
                    Result.failure(Exception("Bad request"))
                }
            }
            else -> {
                Result.failure(Exception(exception.message))
            }
        }
    }
}