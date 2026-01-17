package apps.projectegy.tikalert.repository

import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.data.remote.KtorApiService
import apps.projectegy.tikalert.data.remote.*

/**
 * Repository for Promotion-related operations
 */
class PromotionRepository(private val apiService: KtorApiService) {
    
    // Guest OTP
    suspend fun sendGuestOtp(request: SendGuestOtpRequest) =
        apiService.sendGuestOtp(request)
    
    suspend fun verifyGuestOtp(request: VerifyGuestOtpRequest) =
        apiService.verifyGuestOtp(request)
    
    suspend fun resendGuestOtp(request: SendGuestOtpRequest) =
        apiService.resendGuestOtp(request)
    
    // Settings & Info
    suspend fun getPromotionSettings() =
        apiService.getPromotionSettings()
    
    suspend fun getLiveStreamers() =
        apiService.getLiveStreamers()
    
    // Coupon
    suspend fun validatePromotion(request: ValidatePromotionCouponRequest) =
        apiService.validatePromotionCoupon(request)
    
    // Promotion Requests (Guest/Supporter)
    suspend fun createPromotionRequest(request: CreatePromotionRequestDto) =
        apiService.createPromotionRequest(request)
    
    suspend fun getPromotionRequestById(id: Long) =
        apiService.getPromotionRequestById(id)
    
    suspend fun getMyPromotionRequests() =
        apiService.getMyPromotionRequests()
    
    suspend fun cancelPromotionRequest(id: Long) =
        apiService.cancelPromotionRequest(id)
    
    // Payment
    suspend fun payWithWallet(id: Long) =
        apiService.payPromotionWithWallet(id)
    
    suspend fun payWithFawaterak(id: Long) =
        apiService.payPromotionWithFawaterak(id)
    
    // Streamer Management
    suspend fun getPendingPromotions() =
        apiService.getPendingPromotions()
    
    suspend fun getStreamerPromotionRequests() =
        apiService.getStreamerPromotionRequests()
    
    suspend fun approvePromotionRequest(id: Long, request: ApprovePromotionRequestDto) =
        apiService.approvePromotionRequest(id, request)
    
    suspend fun rejectPromotionRequest(id: Long, request: RejectPromotionRequestDto) =
        apiService.rejectPromotionRequest(id, request)
    
    suspend fun getActivePromotion() =
        apiService.getActivePromotion()
    
    suspend fun getNextPromotion() =
        apiService.getNextPromotion()
    
    suspend fun markPromotionAsDisplayed(id: Long) =
        apiService.markPromotionAsDisplayed(id)
    
    suspend fun getPromotionStatistics() =
        apiService.getPromotionStatistics()
}
