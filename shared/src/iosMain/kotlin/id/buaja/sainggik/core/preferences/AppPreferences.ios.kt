package id.buaja.sainggik.core.preferences

import platform.Foundation.NSBundle
import platform.Foundation.NSNumber
import platform.Foundation.NSUserDefaults
import platform.Foundation.numberWithLongLong

class IosAppPreferences : AppPreferences {

    private val userDefaults: NSUserDefaults = NSUserDefaults.standardUserDefaults

    override fun getBoolean(key: String, defaultValue: Boolean): Boolean {
        return if (userDefaults.objectForKey(key) != null) {
            userDefaults.boolForKey(key)
        } else {
            defaultValue
        }
    }

    override fun putBoolean(key: String, value: Boolean) {
        userDefaults.setBool(value, forKey = key)
    }

    override fun getString(key: String, defaultValue: String): String {
        return userDefaults.stringForKey(key) ?: defaultValue
    }

    override fun putString(key: String, value: String) {
        userDefaults.setObject(value, forKey = key)
    }

    override fun getInt(key: String, defaultValue: Int): Int {
        return if (userDefaults.objectForKey(key) != null) {
            userDefaults.integerForKey(key).toInt()
        } else {
            defaultValue
        }
    }

    override fun putInt(key: String, value: Int) {
        userDefaults.setInteger(value.toLong(), forKey = key)
    }

    override fun getLong(key: String, defaultValue: Long): Long {
        return (userDefaults.objectForKey(key) as? NSNumber)?.longLongValue ?: defaultValue
    }

    override fun putLong(key: String, value: Long) {
        userDefaults.setObject(NSNumber.numberWithLongLong(value), forKey = key)
    }

    override fun remove(key: String) {
        userDefaults.removeObjectForKey(key)
    }

    override fun clear() {
        NSBundle.mainBundle.bundleIdentifier?.let { bundleId ->
            userDefaults.removePersistentDomainForName(bundleId)
        }
    }
}
