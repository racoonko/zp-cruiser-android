package com.racoonko.zpcruiser.reminders

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.racoonko.zpcruiser.data.AppPreferences

class BootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        if (intent?.action != Intent.ACTION_BOOT_COMPLETED) return
        val prefs = AppPreferences(context)
        if (prefs.ageConfirmed && prefs.reminderEnabled) {
            ReminderScheduler.setEnabled(context, true)
        }
    }
}
