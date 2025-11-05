package login.domain.useCases


import common.domain.model.ComDomLoginResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import login.domain.model.LoginReq
import login.domain.repository.LoginRepository

class LoginUseCase(private val loginRepository: LoginRepository) {
    operator fun invoke(loginReq :LoginReq) = flow<Result<ComDomLoginResponse>> {
        emit(loginRepository.postLogin(loginReq))
    }.catch { error ->
        emit(Result.failure(error))
    }.flowOn(Dispatchers.IO)

}