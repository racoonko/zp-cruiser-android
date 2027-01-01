package com.racoonko.zpcruiser.data

import org.junit.Assert.assertEquals
import org.junit.Test

class JournalCodecTest {
    @Test
    fun roundTripKeepsNotesWithSeparators() {
        val entries = listOf(
            JournalEntry(
                id = "a1",
                createdAtEpochMs = 1_700_000_000_000,
                zoneId = "beach",
                notes = "Pokoj | vietor\na voda",
                rating = 4,
            ),
        )

        val decoded = JournalCodec.decode(JournalCodec.encode(entries))
        assertEquals(entries, decoded)
    }

    @Test
    fun blankInputIsEmpty() {
        assertEquals(emptyList<JournalEntry>(), JournalCodec.decode("  "))
    }
}
