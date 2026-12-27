package id.buaja.sainggik.core.notification

import android.Manifest
import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import id.buaja.sainggik.core.preferences.AppPreferences
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class DailyReminderReceiver : BroadcastReceiver(), KoinComponent {
    private val appPreferences: AppPreferences by inject()

    override fun onReceive(
        context: Context,
        intent: Intent,
    ) {
        val scheduler = AndroidDailyReminderScheduler(context = context)
        val hour = intent.getIntExtra(
            AndroidDailyReminderScheduler.EXTRA_HOUR,
            DailyReminderScheduler.DEFAULT_HOUR,
        )
        val minute = intent.getIntExtra(
            AndroidDailyReminderScheduler.EXTRA_MINUTE,
            DailyReminderScheduler.DEFAULT_MINUTE,
        )

        if (intent.action == Intent.ACTION_BOOT_COMPLETED) {
            val pendingResult = goAsync()
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val isEnabled = appPreferences.getBoolean(
                        key = KEY_DAILY_REMINDER_ENABLED,
                        defaultValue = false,
                    )
                    if (isEnabled) {
                        scheduler.scheduleDailyReminder(
                            hour = hour,
                            minute = minute,
                        )
                    }
                } finally {
                    pendingResult.finish()
                }
            }
            return
        }

        showNotification(context = context)
        scheduler.scheduleDailyReminder(
            hour = hour,
            minute = minute,
        )
    }

    private fun showNotification(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val hasPermission = context.checkSelfPermission(
                Manifest.permission.POST_NOTIFICATIONS,
            ) == PackageManager.PERMISSION_GRANTED
            if (!hasPermission) return
        }

        AndroidDailyReminderScheduler.ensureNotificationChannel(context = context)

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            ?: return
        val launchIntent = context.packageManager.getLaunchIntentForPackage(context.packageName)
            ?.apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
        val contentIntent = launchIntent?.let {
            PendingIntent.getActivity(
                context,
                0,
                it,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
        }

        val iconResId = context.applicationInfo.icon
        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(context, AndroidDailyReminderScheduler.CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(context)
        }

        val notification = builder
            .setSmallIcon(iconResId)
            .setContentTitle("Waktunya catat keuangan hari ini")
            .setContentText("Yuk luangkan 1 menit untuk mencatat pemasukan atau pengeluaranmu.")
            .setAutoCancel(true)
            .apply {
                if (contentIntent != null) {
                    setContentIntent(contentIntent)
                }
            }
            .build()

        manager.notify(
            AndroidDailyReminderScheduler.NOTIFICATION_ID,
            notification,
        )
    }

    private companion object {
        const val KEY_DAILY_REMINDER_ENABLED = "daily_reminder_enabled"
    }
}
