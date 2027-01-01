package com.racoonko.zpcruiser.data

import android.content.Context
import java.io.File
import java.util.UUID

class JournalRepository(context: Context) {
    private val file = File(context.applicationContext.filesDir, "journal.txt")

    @Synchronized
    fun load(): List<JournalEntry> {
        if (!file.exists()) return emptyList()
        return JournalCodec.decode(file.readText()).sortedByDescending { it.createdAtEpochMs }
    }

    @Synchronized
    fun add(zoneId: String, notes: String, rating: Int, now: Long = System.currentTimeMillis()): JournalEntry {
        val entry = JournalEntry(
            id = UUID.randomUUID().toString(),
            createdAtEpochMs = now,
            zoneId = zoneId,
            notes = notes.trim(),
            rating = rating.coerceIn(1, 5),
        )
        val updated = listOf(entry) + load()
        file.writeText(JournalCodec.encode(updated))
        return entry
    }

    @Synchronized
    fun delete(id: String) {
        val updated = load().filterNot { it.id == id }
        file.writeText(JournalCodec.encode(updated))
    }

    @Synchronized
    fun clear() {
        if (file.exists()) file.delete()
    }
}
