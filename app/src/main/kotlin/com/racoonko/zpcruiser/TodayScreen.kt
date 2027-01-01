package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.data.BeachZones
import com.racoonko.zpcruiser.data.DailyCatalog
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun TodayScreen(
    vulgarMode: Boolean,
    huntingToday: Boolean,
    onToggleHunting: () -> Unit,
    onOpenJournal: () -> Unit,
) {
    val today = remember { LocalDate.now() }
    val reason = remember(today) { DailyCatalog.reasonForDate(today) }
    val zone = remember(reason.zoneId) { BeachZones.byId(reason.zoneId) }
    val dateLabel = remember(today) {
        today.format(DateTimeFormatter.ofPattern("EEEE d. MMMM", Locale.forLanguageTag("sk")))
    }
    val copy = if (vulgarMode) reason.vulgar else reason.standard

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text("Dnešný dôvod ísť na Zlaté Piesky", style = MaterialTheme.typography.headlineMedium)
        Text(dateLabel.replaceFirstChar { it.titlecase(Locale.forLanguageTag("sk")) }, style = MaterialTheme.typography.titleMedium)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(copy, style = MaterialTheme.typography.bodyLarge)
                Text("Tip na zónu: ${zone.name}", style = MaterialTheme.typography.titleSmall)
                Text(zone.safetyNote, style = MaterialTheme.typography.bodyMedium)
            }
        }
        Button(onClick = onToggleHunting, modifier = Modifier.fillMaxWidth()) {
            Text(
                when {
                    huntingToday && vulgarMode -> "Dnes lovím — zrušiť"
                    huntingToday -> "Dnes idem — zrušiť"
                    vulgarMode -> "Idem loviť kurce!"
                    else -> "Idem na pláž"
                },
            )
        }
        if (huntingToday) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Dnešný plán je zapnutý.", style = MaterialTheme.typography.titleMedium)
                    Text("Súhlas, kondóm a cesta späť. Keď sa vrátiš, zapíš si deň do súkromného denníka.")
                    OutlinedButton(onClick = onOpenJournal, modifier = Modifier.fillMaxWidth()) {
                        Text("Otvoriť denník")
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            "Aplikácia ostáva na tomto telefóne. Denník sa nikam neodosiela.",
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
