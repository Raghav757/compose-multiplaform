package login.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class LoginReq(
    val password: String,
    val username: String
)