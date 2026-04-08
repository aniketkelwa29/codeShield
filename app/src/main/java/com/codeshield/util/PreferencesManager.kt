package com.codeshield.util

import android.content.Context
import android.content.SharedPreferences

/**
 * PreferencesManager - Manages app settings and preferences
 */
class PreferencesManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("CodeShield", Context.MODE_PRIVATE)

    // Protection Status
    var isProtectionEnabled: Boolean
        get() = sharedPreferences.getBoolean("protection_enabled", false)
        set(value) {
            sharedPreferences.edit().apply {
                putBoolean("protection_enabled", value)
                apply()
            }
        }

    // Alert Sound
    var isAlertSoundEnabled: Boolean
        get() = sharedPreferences.getBoolean("alert_sound_enabled", true)
        set(value) {
            sharedPreferences.edit().apply {
                putBoolean("alert_sound_enabled", value)
                apply()
            }
        }

    // Vibration Alert
    var isVibrationEnabled: Boolean
        get() = sharedPreferences.getBoolean("vibration_enabled", true)
        set(value) {
            sharedPreferences.edit().apply {
                putBoolean("vibration_enabled", value)
                apply()
            }
        }

    // Transcription Enabled
    var isTranscriptionEnabled: Boolean
        get() = sharedPreferences.getBoolean("transcription_enabled", true)
        set(value) {
            sharedPreferences.edit().apply {
                putBoolean("transcription_enabled", value)
                apply()
            }
        }

    // Last Alert Time (to avoid multiple alerts in quick succession)
    var lastAlertTime: Long
        get() = sharedPreferences.getLong("last_alert_time", 0)
        set(value) {
            sharedPreferences.edit().apply {
                putLong("last_alert_time", value)
                apply()
            }
        }

    // Font Size Preference (for accessibility)
    var fontSizeMultiplier: Float
        get() = sharedPreferences.getFloat("font_size_multiplier", 1.0f)
        set(value) {
            sharedPreferences.edit().apply {
                putFloat("font_size_multiplier", value)
                apply()
            }
        }

    fun clearAllPreferences() {
        sharedPreferences.edit().apply {
            clear()
            apply()
        }
    }
}
