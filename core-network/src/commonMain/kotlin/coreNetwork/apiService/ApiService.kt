package coreNetwork.apiService

import coreNetwork.model.LoginResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.accept
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import login.domain.model.LoginReq

class ApiService(
    val httpClient: HttpClient
) {

    suspend fun getLogin(loginReq: LoginReq): Result<LoginResponse> {
        return try {
            val response = httpClient.post("/user/api/auth/login") {
                contentType(ContentType.Application.Json)
                accept(ContentType.Application.Json)
                setBody(loginReq)
            }

            // Print status and headers
            println("Status: ${response.status}")
            println("Headers: ${response.headers}")

            // Print raw JSON body
            val rawBody = response.bodyAsText()
            println("Raw JSON: $rawBody")
            println("Raw JSON: ${response.call}")

            // Then deserialize manually
            val loginResponse = kotlinx.serialization.json.Json.decodeFromString<LoginResponse>(rawBody)
            Result.success(loginResponse)

        } catch (e: Exception) {
            println("Error: ${e.message}")
            Result.failure(e)
        }
    }

}