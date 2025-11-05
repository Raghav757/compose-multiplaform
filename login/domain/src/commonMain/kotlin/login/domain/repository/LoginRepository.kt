package login.domain.repository

import common.domain.model.ComDomLoginResponse
import login.domain.model.LoginReq


interface LoginRepository {

    suspend fun postLogin(loginReq: LoginReq): Result<ComDomLoginResponse> //right
}