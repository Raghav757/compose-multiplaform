package login.ui.di

import login.ui.login.LoginViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun getLoginUiModule() = module {
    viewModel { LoginViewModel(getLoginUseCase = get()) }

}