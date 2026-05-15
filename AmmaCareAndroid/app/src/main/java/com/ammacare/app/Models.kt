package com.ammacare.app

import java.time.LocalDate
import java.time.format.DateTimeFormatter

enum class Language {
    EN, KN
}

enum class Screen {
    DASHBOARD, KICK_COUNTER, NUTRITION, ALERTS_HISTORY, SETTINGS
}

data class KickEvent(
    val id: String,
    val timestampMillis: Long,
    val syncStatus: String = "pending"
)

data class DangerReport(
    val id: String,
    val signs: List<String>,
    val reportedAtMillis: Long,
    val acknowledged: Boolean
)

data class Profile(
    val name: String = "",
    val language: Language = Language.EN,
    val expectedDueDate: LocalDate? = null,
    val emergencyContactName: String = "",
    val emergencyContactPhone: String = ""
)

data class LocalFood(
    val id: String,
    val nameEn: String,
    val nameKn: String,
    val categoryEn: String,
    val categoryKn: String,
    val descriptionEn: String,
    val descriptionKn: String
)

data class AppState(
    val profile: Profile = Profile(),
    val kickEvents: List<KickEvent> = emptyList(),
    val dangerReports: List<DangerReport> = emptyList(),
    val lastKickMillis: Long = 0L
) {
    val todayCount: Int = kickEvents.count { it.timestampMillis.isToday() }
    val activeAlert: DangerReport? = dangerReports.lastOrNull { !it.acknowledged }
}

fun Long.isToday(): Boolean {
    val eventDate = java.time.Instant.ofEpochMilli(this)
        .atZone(java.time.ZoneId.systemDefault())
        .toLocalDate()
    return eventDate == LocalDate.now()
}

fun LocalDate.toStorageString(): String = format(DateTimeFormatter.ISO_LOCAL_DATE)

fun String.toLocalDateOrNull(): LocalDate? = runCatching {
    if (isBlank()) null else LocalDate.parse(this, DateTimeFormatter.ISO_LOCAL_DATE)
}.getOrNull()
