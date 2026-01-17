package apps.projectegy.tikalert.data.remote

import apps.projectegy.tikalert.data.settings.SettingsManager
import apps.projectegy.tikalert.logging.Log
import apps.projectegy.tikalert.utils.Constants
import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.client.plugins.observer.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json

class KtorApiClient(private val settingsManager: SettingsManager) {

    companion object {
        private const val TAG = "🌐 API"
        private const val MAX_LOG_LENGTH = 3500
    }

    val client = HttpClient{
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
                prettyPrint = true
                coerceInputValues = true
                encodeDefaults = true
                explicitNulls = false
            })
        }

        // ==================== Logging ====================
        install(Logging) {
            logger = object : Logger {
                override fun log(message: String) {
                    // Chunk large messages to avoid logcat limits
                    if (message.length > MAX_LOG_LENGTH) {
                        message.chunked(MAX_LOG_LENGTH).forEachIndexed { index, chunk ->
                            Log.v(TAG, "📄 Part ${index + 1}: $chunk")
                        }
                    } else {
                        Log.v(TAG, message)
                    }
                }
            }
            level = LogLevel.ALL

            // Filter sensitive data from logs
            sanitizeHeader { header ->
                header == HttpHeaders.Authorization
            }
        }

        // ==================== Response Observer ====================
        install(ResponseObserver) {
            onResponse { response ->
                Log.i(TAG, "╔═══════════════════════════════════════")
                Log.i(TAG, "║ 🔥 RESPONSE RECEIVED")
                Log.i(TAG, "║ Status: ${response.status.value} ${response.status.description}")
                Log.i(TAG, "║ Time: ${response.responseTime.timestamp}")
                Log.i(TAG, "╚═══════════════════════════════════════")
            }
        }

        // ==================== Timeout Configuration ====================
        install(HttpTimeout) {
            requestTimeoutMillis = Constants.Network.REQUEST_TIMEOUT_MILLIS
            connectTimeoutMillis = Constants.Network.CONNECT_TIMEOUT_SECONDS * 1000
            socketTimeoutMillis = Constants.Network.READ_TIMEOUT_SECONDS * 1000
        }

        // ==================== Default Request Configuration ====================
        install(DefaultRequest) {
            // Base URL
            url(BaseUrl.BASE_URL)

            // Default headers
            headers {
                // Authorization header with token
                val token = settingsManager.token.value
                if (!token.isNullOrEmpty()) {
                    append(HttpHeaders.Authorization, "Bearer $token")
                    Log.v(TAG, "🔑 Token added to request")
                }

                // Content-Type and Accept headers
                append(HttpHeaders.ContentType, ContentType.Application.Json.toString())
                append(HttpHeaders.Accept, ContentType.Application.Json.toString())

                // Accept-Language
                val language = settingsManager.language.value
                append(HttpHeaders.AcceptLanguage, language)

                // User type header (streamer or supporter)
                val userType = settingsManager.userType.value
                if (!userType.isNullOrEmpty()) {
                    append("X-User-Type", userType)
                    Log.v(TAG, "👤 User-Type: $userType")
                }
            }
        }

        // ==================== Redirect Handling ====================
        followRedirects = true

        // ==================== Retry Configuration ====================
        install(HttpRequestRetry) {
            retryOnServerErrors(maxRetries = 3)
            exponentialDelay()

            // Retry conditions
            retryIf { _, response ->
                response.status.value in listOf(
                    HttpStatusCode.RequestTimeout.value,
                    HttpStatusCode.TooManyRequests.value,
                    HttpStatusCode.ServiceUnavailable.value,
                    HttpStatusCode.GatewayTimeout.value
                )
            }

            // Log retry attempts
            modifyRequest { request ->
                Log.w(TAG, "⚠️ Retrying request: ${request.url}")
            }
        }
    }

    /**
     * Clean up resources when done
     */
    fun close() {
        client.close()
    }
}