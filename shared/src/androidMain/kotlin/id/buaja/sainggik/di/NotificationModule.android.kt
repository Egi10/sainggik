package id.buaja.sainggik.di

import id.buaja.sainggik.core.notification.AndroidDailyReminderScheduler
import id.buaja.sainggik.core.notification.DailyReminderScheduler
import org.koin.dsl.module

actual val platformNotificationModule = module {
    single<DailyReminderScheduler> {
        AndroidDailyReminderScheduler(
            context = get(),
        )
    }
}
