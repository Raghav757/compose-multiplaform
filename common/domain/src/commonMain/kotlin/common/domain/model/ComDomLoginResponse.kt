package common.domain.model

import kotlinx.serialization.SerialName


data class ComDomLoginResponse(
    @SerialName("username") val userName: String,
    @SerialName("userId") val userId: Int,
    @SerialName("statusCode") val statusCode: Int,
    @SerialName("status") val status: String,
    @SerialName("token") val token: String
)