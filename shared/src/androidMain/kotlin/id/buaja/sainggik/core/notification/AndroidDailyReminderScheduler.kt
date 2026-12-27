package id.buaja.sainggik.core.notification

import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import java.util.Calendar

class AndroidDailyReminderScheduler(
    private val context: Context,
) : DailyReminderScheduler {

    override fun scheduleDailyReminder(
        hour: Int,
        minute: Int,
    ) {
        ensureNotificationChannel(context = context)

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val pendingIntent = buildReminderPendingIntent(
            context = context,
            hour = hour,
            minute = minute,
        )

        val triggerTimeMillis = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, hour)
            set(Calendar.MINUTE, minute)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (timeInMillis <= System.currentTimeMillis()) {
                add(Calendar.DAY_OF_YEAR, 1)
            }
        }.timeInMillis

        alarmManager.setAndAllowWhileIdle(
            AlarmManager.RTC_WAKEUP,
            triggerTimeMillis,
            pendingIntent,
        )
    }

    override fun cancelDailyReminder() {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val pendingIntent = buildReminderPendingIntent(
            context = context,
            hour = DailyReminderScheduler.DEFAULT_HOUR,
            minute = DailyReminderScheduler.DEFAULT_MINUTE,
        )
        alarmManager.cancel(pendingIntent)
        pendingIntent.cancel()
    }

    internal companion object {
        const val CHANNEL_ID = "daily_reminder_channel"
        const val CHANNEL_NAME = "Pengingat Catat Harian"
        const val NOTIFICATION_ID = 2001
        const val EXTRA_HOUR = "extra_hour"
        const val EXTRA_MINUTE = "extra_minute"
        private const val REQUEST_CODE = 2001

        fun ensureNotificationChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
                    ?: return
                if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                    val channel = NotificationChannel(
                        CHANNEL_ID,
                        CHANNEL_NAME,
                        NotificationManager.IMPORTANCE_DEFAULT,
                    ).apply {
                        description = "Pengingat harian untuk mencatat pemasukan dan pengeluaran."
                    }
                    manager.createNotificationChannel(channel)
                }
            }
        }

        private fun buildReminderPendingIntent(
            context: Context,
            hour: Int,
            minute: Int,
        ): PendingIntent {
            val intent = Intent(context, DailyReminderReceiver::class.java).apply {
                putExtra(EXTRA_HOUR, hour)
                putExtra(EXTRA_MINUTE, minute)
            }
            return PendingIntent.getBroadcast(
                context,
                REQUEST_CODE,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
        }
    }
}
