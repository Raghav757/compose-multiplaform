package login.domain.di

import login.domain.useCases.LoginUseCase
import org.koin.dsl.module

fun getLoginDomainModule() = module{
    factory { LoginUseCase(loginRepository = get()) }
}