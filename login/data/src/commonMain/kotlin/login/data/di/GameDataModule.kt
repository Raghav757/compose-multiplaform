package login.data.di


import login.data.repository.LoginRepositoryImpl
import login.domain.repository.LoginRepository
import org.koin.dsl.module

fun getLoginDataModule() = module {
    factory<LoginRepository> { LoginRepositoryImpl(apiService = get()) }
}