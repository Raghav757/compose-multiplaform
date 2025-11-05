package coreNetwork.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    @SerialName("username") val userName: String,
    @SerialName("userId") val userId: Int,
    @SerialName("statusCode") val statusCode: Int,
    @SerialName("status") val status: String,
    @SerialName("token") val token: String
)