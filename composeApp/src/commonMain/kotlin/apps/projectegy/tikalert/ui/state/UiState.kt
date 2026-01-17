package apps.projectegy.tikalert.ui.state

import apps.projectegy.tikalert.data.models.ErrorCode

/**
 * Generic sealed class to represent UI states across the application
 */
sealed class UiState<out T> {
    /**
     * Initial state before any operation
     */
    data object Idle : UiState<Nothing>()

    /**
     * Loading state during async operations
     */
    data object Loading : UiState<Nothing>()

    /**
     * Success state with data
     */
    data class Success<T>(val data: T) : UiState<T>()

    /**
     * Error state with error information
     */
    data class Error(
        val message: String,
        val errorCode: ErrorCode? = null,
        val throwable: Throwable? = null
    ) : UiState<Nothing>()

    /**
     * Check if current state is loading
     */
    fun isLoading(): Boolean = this is Loading

    /**
     * Check if current state is success
     */
    fun isSuccess(): Boolean = this is Success

    /**
     * Check if current state is error
     */
    fun isError(): Boolean = this is Error

    /**
     * Get data if state is success, null otherwise
     */
    fun getDataOrNull(): T? = if (this is Success) data else null

    /**
     * Get error message if state is error, null otherwise
     */
    fun getErrorOrNull(): String? = if (this is Error) message else null
}

/**
 * Extension function to handle UiState in a more functional way
 */
inline fun <T> UiState<T>.onSuccess(action: (T) -> Unit): UiState<T> {
    if (this is UiState.Success) action(data)
    return this
}

inline fun <T> UiState<T>.onError(action: (String, ErrorCode?) -> Unit): UiState<T> {
    if (this is UiState.Error) action(message, errorCode)
    return this
}

inline fun <T> UiState<T>.onLoading(action: () -> Unit): UiState<T> {
    if (this is UiState.Loading) action()
    return this
}