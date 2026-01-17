package apps.projectegy.tikalert.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import apps.projectegy.tikalert.data.models.*
import apps.projectegy.tikalert.repository.StorageRepository
import apps.projectegy.tikalert.ui.state.UiState
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel for Storage Plans Browsing
 */
class StoragePlansViewModel(
    private val repository: StorageRepository
) : ViewModel() {

    private val _plansState = MutableStateFlow<UiState<List<StoragePlanDto>>>(UiState.Idle)
    val plansState: StateFlow<UiState<List<StoragePlanDto>>> = _plansState.asStateFlow()

    private val _storageInfoState = MutableStateFlow<UiState<StorageDto>>(UiState.Idle)
    val storageInfoState: StateFlow<UiState<StorageDto>> = _storageInfoState.asStateFlow()

    init {
        loadPlans()
        loadStorageInfo()
    }

    fun loadPlans() {
        viewModelScope.launch {
            _plansState.value = UiState.Loading

            repository.getStoragePlans().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _plansState.value = UiState.Success(response.data)
                    } else {
                        _plansState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load plans"
                        )
                    }
                },
                onFailure = { error ->
                    _plansState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun loadStorageInfo() {
        viewModelScope.launch {
            _storageInfoState.value = UiState.Loading

            repository.getMyStorage().fold(
                onSuccess = { response ->
                    if (response.isSuccess && response.data != null) {
                        _storageInfoState.value = UiState.Success(response.data)
                    } else {
                        _storageInfoState.value = UiState.Error(
                            response.errorMessages?.firstOrNull() ?: "Failed to load storage info"
                        )
                    }
                },
                onFailure = { error ->
                    _storageInfoState.value = UiState.Error(error.message ?: "Unknown error")
                }
            )
        }
    }

    fun checkCanUpload(fileSizeMB: Double): kotlinx.coroutines.Deferred<Boolean> {
        return viewModelScope.async {
            var canUpload = false
            repository.canUploadFile(fileSizeMB).fold(
                onSuccess = { response ->
                    canUpload = response.data?.canUpload ?: false
                },
                onFailure = { }
            )
            canUpload
        }
    }
}

/**
 * ViewModel for Storage Orders
 */
class StorageOrderViewModel(
    private val repository: StorageRepository
) : ViewModel() {

    private val _ordersState = MutableStateFlow<UiState<List<StorageOrderDto>>>(UiState.Idle)
    val ordersState: StateFlow<UiState<List<StorageOrderDto>>> = _ordersState.asStateFlow()

    private val _createOrderState = MutableStateFlow<UiState<StorageOrderDto>>(UiState.Idle)
    val createOrderState: StateFlow<UiState<StorageOrderDto>> = _createOrderState.asStateFlow()

    init {
        loadOrders()
    }

    fun loadOrders() {
        viewModelScope.launch {
            _ordersState.value = UiState.Loading

            repository.getStorageOrders().fold(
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

    fun createOrder(
        storagePlanId: Long,
        paymentMethodId: Int,
        couponCode: String? = null,
        phoneNumber: String? = null
    ) {
        viewModelScope.launch {
            _createOrderState.value = UiState.Loading

            val request = StorageOrderCreateDto(
                storagePlanId = storagePlanId,
                couponCode = couponCode,
                paymentMethodId = paymentMethodId,
                phoneNumber = phoneNumber
            )

            repository.createStorageOrder(request).fold(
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

    fun cancelOrder(orderId: Long) {
        viewModelScope.launch {
            repository.cancelStorageOrder(orderId).fold(
                onSuccess = {
                    loadOrders()
                },
                onFailure = { }
            )
        }
    }

    fun resetCreateOrderState() {
        _createOrderState.value = UiState.Idle
    }
}
