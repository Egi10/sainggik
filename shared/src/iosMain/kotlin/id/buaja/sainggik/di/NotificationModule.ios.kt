package id.buaja.sainggik.di

import id.buaja.sainggik.core.notification.DailyReminderScheduler
import id.buaja.sainggik.core.notification.IosDailyReminderScheduler
import org.koin.dsl.module

actual val platformNotificationModule = module {
    single<DailyReminderScheduler> {
        IosDailyReminderScheduler()
    }
}
