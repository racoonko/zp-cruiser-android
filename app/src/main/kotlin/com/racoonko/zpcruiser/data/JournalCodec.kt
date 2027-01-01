package com.racoonko.zpcruiser.data

object JournalCodec {
    fun encode(entries: List<JournalEntry>): String {
        return entries.joinToString(separator = "\n") { entry ->
            listOf(
                entry.id,
                entry.createdAtEpochMs.toString(),
                entry.zoneId,
                entry.rating.toString(),
                escape(entry.notes),
            ).joinToString("|")
        }
    }

    fun decode(raw: String): List<JournalEntry> {
        if (raw.isBlank()) return emptyList()
        return raw.lineSequence()
            .filter { it.isNotBlank() }
            .mapNotNull { line ->
                val parts = line.split("|", limit = 5)
                if (parts.size < 5) return@mapNotNull null
                val rating = parts[3].toIntOrNull() ?: return@mapNotNull null
                JournalEntry(
                    id = parts[0],
                    createdAtEpochMs = parts[1].toLongOrNull() ?: return@mapNotNull null,
                    zoneId = parts[2],
                    rating = rating.coerceIn(1, 5),
                    notes = unescape(parts[4]),
                )
            }
            .toList()
    }

    private fun escape(value: String): String {
        return value
            .replace("\\", "\\\\")
            .replace("\n", "\\n")
            .replace("|", "\\p")
    }

    private fun unescape(value: String): String {
        val out = StringBuilder()
        var i = 0
        while (i < value.length) {
            val c = value[i]
            if (c == '\\' && i + 1 < value.length) {
                when (value[i + 1]) {
                    '\\' -> out.append('\\')
                    'n' -> out.append('\n')
                    'p' -> out.append('|')
                    else -> out.append(value[i + 1])
                }
                i += 2
            } else {
                out.append(c)
                i += 1
            }
        }
        return out.toString()
    }
}
