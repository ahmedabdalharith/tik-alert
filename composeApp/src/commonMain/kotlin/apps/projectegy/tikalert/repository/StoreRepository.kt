package apps.projectegy.tikalert.repository

import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.data.remote.*

/**
 * Repository for Store-related operations
 */
class StoreRepository(private val apiService: KtorApiService) {
    
    // Categories
    suspend fun getCategories(userType: String? = null) =
        apiService.getStoreCategories(userType)
    
    // Videos/Products
    suspend fun getVideos(filter: StoreVideoFilterRequest) =
        apiService.getStoreVideos(filter)
    
    suspend fun getVideoById(id: Long) =
        apiService.getStoreVideoById(id)
    
    suspend fun getVideoPlayUrl(id: Long) =
        apiService.getStoreVideoPlayUrl(id)
    
    // Cart
    suspend fun getCart() =
        apiService.getCartProduct()
    
    suspend fun addToCart(request: AddToCartRequest) =
        apiService.addToCart(request)
    
    suspend fun removeCartItem(itemId: Long) =
        apiService.removeCartItem(itemId)
    
    suspend fun clearCart() =
        apiService.clearCart()
    
    suspend fun setTargetStreamer(request: SetTargetStreamerRequest) =
        apiService.setCartTargetStreamer(request)
    
    suspend fun updateCartItemMessage(itemId: Long, request: UpdateGiftMessageRequest) =
        apiService.updateCartItemMessage(itemId, request)
    
    // Coupons
    suspend fun validateCoupon(request: ValidateCouponRequest) =
        apiService.validateStoreCoupon(request)
    
    suspend fun applyCouponToCart(request: ApplyCouponToCartRequest) =
        apiService.applyCouponToCart(request)
    
    suspend fun removeCouponFromCart() =
        apiService.removeCouponFromCart()
    
    // Orders
    suspend fun createOrder(request: CreateStoreOrderRequest) =
        apiService.createStoreOrder(request)
    
    suspend fun getOrders(
        status: OrderStatus? = null,
        fromDate: String? = null,
        toDate: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) = apiService.getStoreOrders(status, fromDate, toDate, page, pageSize)
    
    suspend fun getOrderById(id: Long) =
        apiService.getStoreOrderById(id)
    
    // Owned Videos
    suspend fun getOwnedVideos() =
        apiService.getOwnedVideos()
    
    suspend fun getUnplayedGiftAlerts() =
        apiService.getUnplayedGiftAlerts()
    
    suspend fun getOwnedVideoPlayUrl(id: Long) =
        apiService.getOwnedVideoPlayUrl(id)
    
    suspend fun toggleOwnedVideoActive(id: Long) =
        apiService.toggleOwnedVideoActive(id)
    
    // Gift Alerts
    suspend fun getGiftAlertQueue() =
        apiService.getGiftAlertQueue()
    
    suspend fun getNextGiftAlert() =
        apiService.getNextGiftAlert()
    
    suspend fun markGiftAlertAsPlayed(id: Long) =
        apiService.markGiftAlertAsPlayed(id)
    
    suspend fun updateGiftAlertStatus(id: Long, request: UpdateAlertStatusRequest) =
        apiService.updateGiftAlertStatus(id, request)
}
