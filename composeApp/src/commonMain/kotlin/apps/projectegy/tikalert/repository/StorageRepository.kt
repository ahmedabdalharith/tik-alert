package apps.projectegy.tikalert.repository

import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.data.remote.*

/**
 * Repository for Storage Plans and Orders
 */
class StorageRepository(private val apiService: KtorApiService) {
    
    // Storage Plans
    suspend fun getStoragePlans() =
        apiService.getStoragePlans()
    
    suspend fun getStoragePlanById(id: Long) =
        apiService.getStoragePlanById(id)
    
    // Storage Info
    suspend fun getMyStorage() =
        apiService.getMyStorage()
    
    suspend fun canUploadFile(fileSizeMB: Double) =
        apiService.canUploadFile(fileSizeMB)
    
    suspend fun getMyActivePlans() =
        apiService.getMyActivePlans()
    
    // Orders
    suspend fun createStorageOrder(request: StorageOrderCreateDto) =
        apiService.createStorageOrder(request)
    
    suspend fun getStorageOrders() =
        apiService.getStorageOrders()
    
    suspend fun getStorageOrderById(id: Long) =
        apiService.getStorageOrderById(id)
    
    suspend fun cancelStorageOrder(id: Long) =
        apiService.cancelStorageOrder(id)
    
    // Coupon
    suspend fun validateStorageCoupon(request: ApplyStorageCouponRequest) =
        apiService.validateStorageCoupon(request)
}
