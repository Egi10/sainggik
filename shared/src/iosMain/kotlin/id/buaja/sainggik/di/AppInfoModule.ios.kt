package id.buaja.sainggik.di

import id.buaja.sainggik.core.utils.AppInfo
import id.buaja.sainggik.core.utils.IosAppInfo
import org.koin.dsl.module

actual val platformAppInfoModule = module {
    single<AppInfo> {
        IosAppInfo()
    }
}