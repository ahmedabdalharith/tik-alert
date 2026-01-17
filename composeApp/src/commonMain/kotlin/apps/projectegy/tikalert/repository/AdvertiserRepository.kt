package apps.projectegy.tikalert.repository

import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.data.remote.KtorApiService
import apps.projectegy.tikalert.data.remote.getAdvertiserCategories
import apps.projectegy.tikalert.data.remote.getAdvertiserDashboard
import apps.projectegy.tikalert.data.remote.getAdvertiserProfile
import apps.projectegy.tikalert.data.remote.getAdvertiserVideoById
import apps.projectegy.tikalert.data.remote.getAdvertiserVideos
import apps.projectegy.tikalert.data.remote.getAdvertiserWalletTransactions
import apps.projectegy.tikalert.data.remote.getAdvertiserWithdrawals
import apps.projectegy.tikalert.data.remote.loginAdvertiser
import apps.projectegy.tikalert.data.remote.registerAdvertiser
import apps.projectegy.tikalert.data.remote.requestAdvertiserWithdrawal
import apps.projectegy.tikalert.data.remote.updateAdvertiserProfile

/**
 * Repository for Advertiser-related operations
 */
class AdvertiserRepository(private val apiService: KtorApiService) {
    
    // Auth
    suspend fun register(request: AdvertiserRegisterRequest) =
        apiService.registerAdvertiser(request)
    
    suspend fun login(request: AdvertiserLoginRequest) =
        apiService.loginAdvertiser(request)
    
    // Profile
    suspend fun getProfile() =
        apiService.getAdvertiserProfile()
    
    suspend fun updateProfile(request: UpdateAdvertiserProfileRequest) =
        apiService.updateAdvertiserProfile(request)
    
    // Dashboard
    suspend fun getDashboard() =
        apiService.getAdvertiserDashboard()
    
    // Videos
    suspend fun getVideos(
        categoryId: Long? = null,
        isApproved: Boolean? = null,
        search: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) = apiService.getAdvertiserVideos(categoryId, isApproved, search, page, pageSize)
    
    suspend fun getVideoById(id: Long) =
        apiService.getAdvertiserVideoById(id)
    
    // Wallet
    suspend fun getWalletTransactions(
        type: AdvertiserWalletTransactionType? = null,
        fromDate: String? = null,
        toDate: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) = apiService.getAdvertiserWalletTransactions(type, fromDate, toDate, page, pageSize)
    
    // Withdrawals
    suspend fun requestWithdrawal(request: AdvertiserWithdrawalRequestDto) =
        apiService.requestAdvertiserWithdrawal(request)
    
    suspend fun getWithdrawals(
        status: WithdrawalStatus? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) = apiService.getAdvertiserWithdrawals(status, page, pageSize)
    
    // Categories
    suspend fun getCategories() =
        apiService.getAdvertiserCategories()
}
