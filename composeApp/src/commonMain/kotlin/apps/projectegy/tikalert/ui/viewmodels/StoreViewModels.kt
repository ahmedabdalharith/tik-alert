package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.repository.StoreRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for Store Catalog
 */
class StoreCatalogViewModel(
    private val repository: StoreRepository
) : ViewModel() {

    private val _categoriesState = MutableStateFlow<UiState<List<StoreCategoryDto>>>(UiState.Idle)
    val categoriesState: StateFlow<UiState<List<StoreCategoryDto>>> = _categoriesState.asStateFlow()

    private val _videosState = MutableStateFlow<UiState<StoreVideosResponse>>(UiState.Idle)
    val videosState: StateFlow<UiState<StoreVideosResponse>> = _videosState.asStateFlow()

    private val _selectedCategory = MutableStateFlow<Long?>(null)
    val selectedCategory: StateFlow<Long?> = _selectedCategory.asStateFlow()

    init {
        loadCategories()
        loadVideos()
    }

    fun loadCategories(userType: String? = null) {
        viewModelScope.launch {
            _categoriesState.value = UiState.Loading

            repository.getCategories(userType).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _categoriesState.value = UiState.Success(response.data)
                    } else {
                        _categoriesState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load categories"
                        )
                    }
                },
                onFailure = { error ->
                    _categoriesState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun loadVideos(
        categoryId: Long? = null,
        searchTerm: String? = null,
        minPrice: Double? = null,
        maxPrice: Double? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) {
        viewModelScope.launch {
            _videosState.value = UiState.Loading

            val filter = StoreVideoFilterRequest(
                categoryId = categoryId,
                searchTerm = searchTerm,
                minPrice = minPrice,
                maxPrice = maxPrice,
                page = page,
                pageSize = pageSize
            )

            repository.getVideos(filter).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _videosState.value = UiState.Success(response.data)
                    } else {
                        _videosState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load videos"
                        )
                    }
                },
                onFailure = { error ->
                    _videosState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun selectCategory(categoryId: Long?) {
        _selectedCategory.value = categoryId
        loadVideos(categoryId = categoryId)
    }

    fun searchVideos(query: String) {
        loadVideos(searchTerm = query, categoryId = _selectedCategory.value)
    }
}

/**
 * ViewModel for Shopping Cart
 */
class StoreCartViewModel(
    private val repository: StoreRepository
) : ViewModel() {

    private val _cartState = MutableStateFlow<UiState<CartDto>>(UiState.Idle)
    val cartState: StateFlow<UiState<CartDto>> = _cartState.asStateFlow()

    private val _addToCartState = MutableStateFlow<UiState<CartDto>>(UiState.Idle)
    val addToCartState: StateFlow<UiState<CartDto>> = _addToCartState.asStateFlow()

    init {
        loadCart()
    }

    fun loadCart() {
        viewModelScope.launch {
            _cartState.value = UiState.Loading

            repository.getCart().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _cartState.value = UiState.Success(response.data)
                    } else {
                        _cartState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load cart"
                        )
                    }
                },
                onFailure = { error ->
                    _cartState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun addToCart(videoId: Long, giftMessage: String? = null) {
        viewModelScope.launch {
            _addToCartState.value = UiState.Loading

            val request = AddToCartRequest(videoId = videoId, giftMessage = giftMessage)

            repository.addToCart(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _addToCartState.value = UiState.Success(response.data)
                        _cartState.value = UiState.Success(response.data)
                    } else {
                        _addToCartState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to add to cart"
                        )
                    }
                },
                onFailure = { error ->
                    _addToCartState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun removeCartItem(itemId: Long) {
        viewModelScope.launch {
            repository.removeCartItem(itemId).fold(
                onSuccess = {
                    loadCart()
                },
                onFailure = { error ->
                    _cartState.value = UiState.Error(error.message ?: "Failed to remove item")
                }
            )
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            repository.clearCart().fold(
                onSuccess = {
                    loadCart()
                },
                onFailure = { error ->
                    _cartState.value = UiState.Error(error.message ?: "Failed to clear cart")
                }
            )
        }
    }

    fun setTargetStreamer(streamerId: String) {
        viewModelScope.launch {
            val request = SetTargetStreamerRequest(streamerId = streamerId)

            repository.setTargetStreamer(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _cartState.value = UiState.Success(response.data)
                    }
                },
                onFailure = { error ->
                    _cartState.value = UiState.Error(error.message ?: "Failed to set target")
                }
            )
        }
    }

    fun applyCoupon(couponCode: String) {
        viewModelScope.launch {
            val request = ApplyCouponToCartRequest(couponCode = couponCode)

            repository.applyCouponToCart(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _cartState.value = UiState.Success(response.data)
                    } else {
                        _cartState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Invalid coupon"
                        )
                    }
                },
                onFailure = { error ->
                    _cartState.value = UiState.Error(error.message ?: "Failed to apply coupon")
                }
            )
        }
    }

    fun removeCoupon() {
        viewModelScope.launch {
            repository.removeCouponFromCart().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _cartState.value = UiState.Success(response.data)
                    }
                },
                onFailure = { }
            )
        }
    }
}

/**
 * ViewModel for Store Orders
 */
class StoreOrderViewModel(
    private val repository: StoreRepository
) : ViewModel() {

    private val _ordersState = MutableStateFlow<UiState<StoreOrdersResponse>>(UiState.Idle)
    val ordersState: StateFlow<UiState<StoreOrdersResponse>> = _ordersState.asStateFlow()

    private val _createOrderState = MutableStateFlow<UiState<StoreOrderDto>>(UiState.Idle)
    val createOrderState: StateFlow<UiState<StoreOrderDto>> = _createOrderState.asStateFlow()

    fun loadOrders(
        status: OrderStatus? = null,
        fromDate: String? = null,
        toDate: String? = null,
        page: Int = 1,
        pageSize: Int = 20
    ) {
        viewModelScope.launch {
            _ordersState.value = UiState.Loading

            repository.getOrders(status, fromDate, toDate, page, pageSize).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _ordersState.value = UiState.Success(response.data)
                    } else {
                        _ordersState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load orders"
                        )
                    }
                },
                onFailure = { error ->
                    _ordersState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun createOrder(paymentMethodId: Int, phoneNumber: String? = null) {
        viewModelScope.launch {
            _createOrderState.value = UiState.Loading

            val request = CreateStoreOrderRequest(
                paymentMethodId = paymentMethodId,
                phoneNumber = phoneNumber
            )

            repository.createOrder(request).fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _createOrderState.value = UiState.Success(response.data)
                    } else {
                        _createOrderState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Order creation failed"
                        )
                    }
                },
                onFailure = { error ->
                    _createOrderState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun resetCreateOrderState() {
        _createOrderState.value = UiState.Idle
    }
}

/**
 * ViewModel for Owned Videos
 */
class OwnedVideosViewModel(
    private val repository: StoreRepository
) : ViewModel() {

    private val _ownedVideosState = MutableStateFlow<UiState<List<OwnedVideoDto>>>(UiState.Idle)
    val ownedVideosState: StateFlow<UiState<List<OwnedVideoDto>>> = _ownedVideosState.asStateFlow()

    private val _giftAlertsState = MutableStateFlow<UiState<GiftAlertQueueResponse>>(UiState.Idle)
    val giftAlertsState: StateFlow<UiState<GiftAlertQueueResponse>> = _giftAlertsState.asStateFlow()

    init {
        loadOwnedVideos()
    }

    fun loadOwnedVideos() {
        viewModelScope.launch {
            _ownedVideosState.value = UiState.Loading

            repository.getOwnedVideos().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _ownedVideosState.value = UiState.Success(response.data)
                    } else {
                        _ownedVideosState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load videos"
                        )
                    }
                },
                onFailure = { error ->
                    _ownedVideosState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun loadGiftAlertQueue() {
        viewModelScope.launch {
            _giftAlertsState.value = UiState.Loading

            repository.getGiftAlertQueue().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _giftAlertsState.value = UiState.Success(response.data)
                    } else {
                        _giftAlertsState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load alerts"
                        )
                    }
                },
                onFailure = { error ->
                    _giftAlertsState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun toggleVideoActive(id: Long) {
        viewModelScope.launch {
            repository.toggleOwnedVideoActive(id).fold(
                onSuccess = {
                    loadOwnedVideos()
                },
                onFailure = { }
            )
        }
    }

    fun markGiftAlertAsPlayed(id: Long) {
        viewModelScope.launch {
            repository.markGiftAlertAsPlayed(id).fold(
                onSuccess = {
                    loadGiftAlertQueue()
                },
                onFailure = { }
            )
        }
    }
}
