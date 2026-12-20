package id.buaja.sainggik.di

import id.buaja.sainggik.core.preferences.AndroidAppPreferences
import id.buaja.sainggik.core.preferences.AppPreferences
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

actual val platformPreferencesModule: Module = module {
    singleOf(::AndroidAppPreferences) {
        bind<AppPreferences>()
    }
}
