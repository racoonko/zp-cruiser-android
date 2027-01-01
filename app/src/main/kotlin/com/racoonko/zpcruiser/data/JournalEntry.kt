package com.racoonko.zpcruiser.data

data class JournalEntry(
    val id: String,
    val createdAtEpochMs: Long,
    val zoneId: String,
    val notes: String,
    val rating: Int,
)
