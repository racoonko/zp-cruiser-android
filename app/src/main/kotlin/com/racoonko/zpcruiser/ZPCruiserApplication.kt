package com.racoonko.zpcruiser

import android.app.Application
import com.racoonko.zpcruiser.data.AppPreferences
import com.racoonko.zpcruiser.reminders.ReminderScheduler

class ZPCruiserApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        val prefs = AppPreferences(this)
        if (prefs.ageConfirmed && prefs.reminderEnabled) {
            ReminderScheduler.setEnabled(this, true)
        }
    }
}
