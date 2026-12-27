package id.buaja.sainggik.core.notification

import platform.Foundation.NSDateComponents
import platform.UserNotifications.UNCalendarNotificationTrigger
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNNotificationSound
import platform.UserNotifications.UNUserNotificationCenter

class IosDailyReminderScheduler : DailyReminderScheduler {

    override fun scheduleDailyReminder(
        hour: Int,
        minute: Int,
    ) {
        val center = UNUserNotificationCenter.currentNotificationCenter()
        center.removePendingNotificationRequestsWithIdentifiers(listOf(REQUEST_ID))

        val content = UNMutableNotificationContent().apply {
            setTitle("Waktunya catat keuangan hari ini")
            setBody("Yuk luangkan 1 menit untuk mencatat pemasukan atau pengeluaranmu.")
            setSound(UNNotificationSound.defaultSound())
        }

        val dateComponents = NSDateComponents().apply {
            setHour(hour.toLong())
            setMinute(minute.toLong())
        }

        val trigger = UNCalendarNotificationTrigger.triggerWithDateMatchingComponents(
            dateComponents = dateComponents,
            repeats = true,
        )

        val request = UNNotificationRequest.requestWithIdentifier(
            identifier = REQUEST_ID,
            content = content,
            trigger = trigger,
        )

        center.addNotificationRequest(request = request, withCompletionHandler = null)
    }

    override fun cancelDailyReminder() {
        UNUserNotificationCenter.currentNotificationCenter()
            .removePendingNotificationRequestsWithIdentifiers(listOf(REQUEST_ID))
    }

    private companion object {
        const val REQUEST_ID = "sainggik_daily_reminder"
    }
}
