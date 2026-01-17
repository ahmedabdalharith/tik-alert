package apps.projectegy.tikalert.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json

actual fun createPlatformHttpClient(): HttpClient {
    return HttpClient() {
        // Optional configuration
        install(ContentNegotiation) {
            json()
        }
    }
}
