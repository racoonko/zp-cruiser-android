package com.racoonko.zpcruiser.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class DailyCatalogTest {
    @Test
    fun sameDateAlwaysReturnsSameReason() {
        val date = LocalDate.of(2027, 1, 1)
        assertEquals(
            DailyCatalog.forDate(date, vulgar = false),
            DailyCatalog.forDate(date, vulgar = false),
        )
    }

    @Test
    fun vulgarModeChangesCopy() {
        val date = LocalDate.of(2027, 1, 2)
        assertNotEquals(
            DailyCatalog.forDate(date, vulgar = false),
            DailyCatalog.forDate(date, vulgar = true),
        )
    }

    @Test
    fun catalogCoversEveryZoneUsedByReasons() {
        val zoneIds = BeachZones.all.map { it.id }.toSet()
        DailyCatalog.reasons.forEach { reason ->
            assertTrue(reason.zoneId in zoneIds)
        }
    }
}
