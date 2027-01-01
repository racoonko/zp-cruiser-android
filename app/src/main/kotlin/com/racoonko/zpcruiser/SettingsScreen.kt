package com.racoonko.zpcruiser

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.reminders.ReminderScheduler

@Composable
fun SettingsScreen(
    vulgarMode: Boolean,
    reminderEnabled: Boolean,
    onVulgarModeChange: (Boolean) -> Unit,
    onReminderEnabledChange: (Boolean) -> Unit,
    onClearJournal: () -> Unit,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val notificationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        onReminderEnabledChange(granted)
        ReminderScheduler.setEnabled(context, granted)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Nastavenia", style = MaterialTheme.typography.headlineMedium)

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(Modifier.weight(1f)) {
                Text("Odvážny / vulgárny režim", style = MaterialTheme.typography.titleMedium)
                Text("Prepne denné texty do explicitnej reči.")
            }
            Switch(checked = vulgarMode, onCheckedChange = onVulgarModeChange)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(Modifier.weight(1f)) {
                Text("Denná pripomienka", style = MaterialTheme.typography.titleMedium)
                Text("Raz za deň ťa appka pozve otvoriť dnešný dôvod.")
            }
            Switch(
                checked = reminderEnabled,
                onCheckedChange = { enabled ->
                    if (enabled && Build.VERSION.SDK_INT >= 33) {
                        notificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        onReminderEnabledChange(enabled)
                        ReminderScheduler.setEnabled(context, enabled)
                    }
                },
            )
        }

        OutlinedButton(
            onClick = onClearJournal,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text("Vymazať denník")
        }

        Text(
            "Verzia 1.0.0 · údaje ostávajú v telefóne · 21+",
            style = MaterialTheme.typography.bodySmall,
        )

        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Späť")
        }
    }
}
