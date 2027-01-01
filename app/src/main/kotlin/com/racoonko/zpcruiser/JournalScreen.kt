package com.racoonko.zpcruiser

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.racoonko.zpcruiser.data.BeachZones
import com.racoonko.zpcruiser.data.JournalEntry
import com.racoonko.zpcruiser.data.JournalRepository
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun JournalScreen(journal: JournalRepository, revision: Int = 0) {
    var entries by remember(revision) { mutableStateOf(journal.load()) }
    var zoneId by remember { mutableStateOf(BeachZones.all.first().id) }
    var notes by remember { mutableStateOf("") }
    var rating by remember { mutableFloatStateOf(3f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Súkromný denník", style = MaterialTheme.typography.headlineMedium)
        Text("Zápisky ostávajú len v tomto telefóne. Nič sa nesynchronizuje.")

        Text("Zóna", style = MaterialTheme.typography.titleMedium)
        BeachZones.all.chunked(2).forEach { rowZones ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                rowZones.forEach { zone ->
                    FilterChip(
                        selected = zoneId == zone.id,
                        onClick = { zoneId = zone.id },
                        label = { Text(zone.name) },
                    )
                }
            }
        }

        Text("Nálada dňa: ${rating.toInt()} / 5")
        Slider(
            value = rating,
            onValueChange = { rating = it },
            valueRange = 1f..5f,
            steps = 3,
        )
        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Poznámka") },
            minLines = 3,
        )
        Button(
            onClick = {
                journal.add(zoneId = zoneId, notes = notes, rating = rating.toInt())
                entries = journal.load()
                notes = ""
                rating = 3f
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = notes.isNotBlank(),
        ) {
            Text("Uložiť zápis")
        }

        if (entries.isEmpty()) {
            Text("Zatiaľ tu nič nie je. Po návrate z pláže si zapíš, ako to šlo.")
        } else {
            entries.forEach { entry ->
                JournalCard(
                    entry = entry,
                    onDelete = {
                        journal.delete(entry.id)
                        entries = journal.load()
                    },
                )
            }
        }
    }
}

@Composable
private fun JournalCard(entry: JournalEntry, onDelete: () -> Unit) {
    val zoneName = BeachZones.all.firstOrNull { it.id == entry.zoneId }?.name ?: entry.zoneId
    val stamp = Instant.ofEpochMilli(entry.createdAtEpochMs)
        .atZone(ZoneId.systemDefault())
        .format(DateTimeFormatter.ofPattern("d.M.yyyy HH:mm"))

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("$zoneName · ${entry.rating}/5", style = MaterialTheme.typography.titleMedium)
            Text(stamp, style = MaterialTheme.typography.bodySmall)
            if (entry.notes.isNotBlank()) {
                Text(entry.notes)
            }
            OutlinedButton(onClick = onDelete) {
                Text("Zmazať")
            }
        }
    }
}
