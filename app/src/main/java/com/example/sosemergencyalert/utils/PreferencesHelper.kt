package com.example.sosemergencyalert.utils

import android.content.Context
import android.content.SharedPreferences

class PreferencesHelper(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("sos_emergency_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_AUTO_LOCATION = "auto_location"
        private const val KEY_SOUND_ALERT = "sound_alert"
        private const val KEY_VIBRATION = "vibration"
        private const val KEY_COUNTDOWN_DURATION = "countdown_duration"
    }

    var isAutoLocationEnabled: Boolean
        get() = sharedPreferences.getBoolean(KEY_AUTO_LOCATION, true)
        set(value) = sharedPreferences.edit().putBoolean(KEY_AUTO_LOCATION, value).apply()

    var isSoundAlertEnabled: Boolean
        get() = sharedPreferences.getBoolean(KEY_SOUND_ALERT, true)
        set(value) = sharedPreferences.edit().putBoolean(KEY_SOUND_ALERT, value).apply()

    var isVibrationEnabled: Boolean
        get() = sharedPreferences.getBoolean(KEY_VIBRATION, true)
        set(value) = sharedPreferences.edit().putBoolean(KEY_VIBRATION, value).apply()

    var countdownDuration: Int
        get() = sharedPreferences.getInt(KEY_COUNTDOWN_DURATION, 5)
        set(value) = sharedPreferences.edit().putInt(KEY_COUNTDOWN_DURATION, value).apply()
}