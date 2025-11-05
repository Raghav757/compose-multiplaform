package login.data.repository

import coreNetwork.apiService.ApiService
import common.domain.model.ComDomLoginResponse
import data.mapper.toDomainGameDetails
import login.domain.model.LoginReq
import login.domain.repository.LoginRepository


class LoginRepositoryImpl(
    private val apiService: ApiService
) : LoginRepository {

    override suspend fun postLogin(loginReq: LoginReq): Result<ComDomLoginResponse> { // right
        val result = apiService.getLogin(loginReq)
        return if (result.isSuccess) {
            Result.success(result.getOrThrow().toDomainGameDetails())
        } else {
            Result.failure(result.exceptionOrNull()!!)
        }
    }
}