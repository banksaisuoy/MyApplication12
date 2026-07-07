package com.example.myapplication.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SettingsRepository(private val context: Context) {

    private val sharedPreferences: SharedPreferences by lazy {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    suspend fun saveDarkModeEnabled(enabled: Boolean) {
        withContext(Dispatchers.IO) {
            sharedPreferences.edit().putBoolean(KEY_DARK_MODE, enabled).commit()
        }
    }

    suspend fun isDarkModeEnabled(): Boolean {
        return withContext(Dispatchers.IO) {
            sharedPreferences.getBoolean(KEY_DARK_MODE, false)
        }
    }

    fun isDarkModeEnabledSync(): Boolean {
        return sharedPreferences.getBoolean(KEY_DARK_MODE, false)
    }

    suspend fun saveNotificationsEnabled(enabled: Boolean) {
        withContext(Dispatchers.IO) {
            sharedPreferences.edit().putBoolean(KEY_NOTIFICATIONS, enabled).commit()
        }
    }

    suspend fun isNotificationsEnabled(): Boolean {
        return withContext(Dispatchers.IO) {
            sharedPreferences.getBoolean(KEY_NOTIFICATIONS, true)
        }
    }

    fun isNotificationsEnabledSync(): Boolean {
        return sharedPreferences.getBoolean(KEY_NOTIFICATIONS, true)
    }

    companion object {
        private const val PREFS_NAME = "app_settings"
        private const val KEY_DARK_MODE = "dark_mode"
        private const val KEY_NOTIFICATIONS = "notifications"
    }
}
