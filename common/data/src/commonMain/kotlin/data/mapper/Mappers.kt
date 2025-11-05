package data.mapper

import coreNetwork.model.LoginResponse


fun LoginResponse.toDomainGameDetails(): common.domain.model.ComDomLoginResponse {
    return common.domain.model.ComDomLoginResponse(
        token = this.token,
        userName = this.userName,
        userId = this.userId,
        statusCode = this.statusCode,
        status = this.status

    )
}
