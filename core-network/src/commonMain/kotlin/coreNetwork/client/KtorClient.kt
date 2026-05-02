package coreNetwork.client

import io.ktor.client.HttpClient
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.accept
import io.ktor.http.ContentType
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object KtorClient {

    fun getInstance(): HttpClient = HttpClient {


        install(ContentNegotiation) {
            json(json = Json {
                ignoreUnknownKeys = true  // ✅ ignore unexpected fields
                isLenient = true          // (optional) allows flexible JSON
            })
        }


        install(DefaultRequest) {
            /*url {
                host = "localhost:8080/user/api"
                protocol = URLProtocol.HTTPS
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
            }*/

            url {
                protocol = URLProtocol.HTTP // ✅ Use HTTP, not HTTPS
                host = "192.168.1.33" // run this in terminal ifconfig | grep inet
                port = 8080
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
            }
        }

        install(HttpTimeout) {
            socketTimeoutMillis = 3000
            connectTimeoutMillis = 3000
            requestTimeoutMillis = 3000
        }

    }

}