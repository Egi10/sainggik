package id.buaja.sainggik.di

import id.buaja.sainggik.core.utils.AndroidAppInfo
import id.buaja.sainggik.core.utils.AppInfo
import org.koin.dsl.module

actual val platformAppInfoModule = module {
    single<AppInfo> {
        AndroidAppInfo(
            context = get()
        )
    }
}