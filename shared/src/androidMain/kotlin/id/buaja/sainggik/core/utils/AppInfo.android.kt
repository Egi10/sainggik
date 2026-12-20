package id.buaja.sainggik.core.utils

import android.content.Context
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.pm.PackageInfoCompat

class AndroidAppInfo(
    context: Context
) : AppInfo {
    private val packageInfo = context.packageManager.getPackageInfoCompat(context.packageName)

    override val versionName: String = packageInfo.versionName ?: "unknown"
    override val buildNumber: Long = PackageInfoCompat.getLongVersionCode(packageInfo)
    override val appId: String = context.packageName
}

private fun PackageManager.getPackageInfoCompat(
    packageName: String
): PackageInfo = if (Build.VERSION.SDK_INT >= 33) {
    getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
} else {
    @Suppress("DEPRECATION")
    getPackageInfo(packageName, 0)
}