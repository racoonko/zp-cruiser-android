package com.racoonko.zpcruiser.data

import android.content.Context
import java.time.LocalDate

class AppPreferences(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    var ageConfirmed: Boolean
        get() = prefs.getBoolean(KEY_AGE, false)
        set(value) {
            prefs.edit().putBoolean(KEY_AGE, value).apply()
        }

    var vulgarMode: Boolean
        get() = prefs.getBoolean(KEY_VULGAR, false)
        set(value) {
            prefs.edit().putBoolean(KEY_VULGAR, value).apply()
        }

    var reminderEnabled: Boolean
        get() = prefs.getBoolean(KEY_REMINDER, false)
        set(value) {
            prefs.edit().putBoolean(KEY_REMINDER, value).apply()
        }

    fun isHuntingToday(today: LocalDate = LocalDate.now()): Boolean {
        return prefs.getString(KEY_HUNTING_DATE, null) == today.toString()
    }

    fun setHuntingToday(hunting: Boolean, today: LocalDate = LocalDate.now()) {
        prefs.edit().apply {
            if (hunting) putString(KEY_HUNTING_DATE, today.toString()) else remove(KEY_HUNTING_DATE)
        }.apply()
    }

    companion object {
        private const val PREFS = "zp_cruiser_prefs"
        private const val KEY_AGE = "age_confirmed"
        private const val KEY_VULGAR = "vulgar_mode"
        private const val KEY_REMINDER = "reminder_enabled"
        private const val KEY_HUNTING_DATE = "hunting_date"
    }
}
