package login.ui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import login.domain.model.LoginReq
import login.domain.useCases.LoginUseCase



class LoginViewModel(
    private val getLoginUseCase: LoginUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginScreenStates.LoginUiState())
    val uiState = _uiState.asStateFlow()

    fun login(loginReq: LoginReq) = getLoginUseCase.invoke(loginReq)
        .onStart {
            _uiState.update { LoginScreenStates.LoginUiState(isLoading = true) }
        }.onEach { result ->
            result.onSuccess { data ->
                _uiState.update { LoginScreenStates.LoginUiState(data = data) }
            }.onFailure { error ->
                _uiState.update { LoginScreenStates.LoginUiState(error = error.message.toString()) }
            }
        }.launchIn(viewModelScope)

}

object LoginScreenStates {

    data class LoginUiState(
        val isLoading: Boolean = false,
        val error: String = "",
        val data: Any? = null
    )

}
