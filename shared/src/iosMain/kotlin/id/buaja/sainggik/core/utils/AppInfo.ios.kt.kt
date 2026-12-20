package id.buaja.sainggik.core.utils

import platform.Foundation.NSBundle

class IosAppInfo : AppInfo {
    private val bundle = NSBundle.mainBundle

    override val versionName: String =
        bundle.objectForInfoDictionaryKey("CFBundleShortVersionString") as? String ?: "unknown"

    override val buildNumber: Long =
        (bundle.objectForInfoDictionaryKey("CFBundleVersion") as? String)?.toLongOrNull() ?: 0L

    override val appId: String = bundle.bundleIdentifier ?: "unknown"
}