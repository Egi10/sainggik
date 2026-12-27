package id.buaja.sainggik.core.notification

interface DailyReminderScheduler {
    fun scheduleDailyReminder(
        hour: Int = DEFAULT_HOUR,
        minute: Int = DEFAULT_MINUTE,
    )

    fun cancelDailyReminder()

    companion object {
        const val DEFAULT_HOUR = 20
        const val DEFAULT_MINUTE = 0
    }
}
