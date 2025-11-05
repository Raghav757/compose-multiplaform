import coreNetwork.di.getCoreNetworkModule
import login.data.di.getLoginDataModule
import login.domain.di.getLoginDomainModule
import login.ui.di.getLoginUiModule
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin

fun initKoin(koinApplication: ((KoinApplication) -> Unit)? = null) {
    startKoin {
        koinApplication?.invoke(this)
        modules(
            getCoreNetworkModule(),
            getLoginDataModule(),
            getLoginDomainModule(),
            getLoginUiModule()
        )
    }
}

