package com.example.pulsenow.ui.news

import java.time.Duration
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeParseException

fun formatRelativeTime(raw: String?): String? {
    if (raw.isNullOrBlank()) return null
    return try {
        val published = Instant.parse(raw).atZone(ZoneId.systemDefault())
        val now = Instant.now().atZone(ZoneId.systemDefault())
        val duration = Duration.between(published, now)
        when {
            duration.toMinutes() < 60 -> "${duration.toMinutes()} min"
            duration.toHours() < 48 -> "${duration.toHours()} horas"
            else -> "${duration.toDays()} días"
        }
    } catch (_: DateTimeParseException) {
        null
    }
}

