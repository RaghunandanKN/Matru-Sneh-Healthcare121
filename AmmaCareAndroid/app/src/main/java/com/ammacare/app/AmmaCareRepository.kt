package com.ammacare.app

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class AmmaCareRepository(context: Context) {
    private val prefs: SharedPreferences = runCatching {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        EncryptedSharedPreferences.create(
            context,
            "ammacare_secure",
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }.getOrElse {
        context.getSharedPreferences("ammacare_secure", Context.MODE_PRIVATE)
    }

    fun load(): AppState {
        val language = runCatching {
            Language.valueOf(prefs.getString("language", Language.EN.name) ?: Language.EN.name)
        }.getOrDefault(Language.EN)

        val profile = Profile(
            name = prefs.getString("name", "") ?: "",
            language = language,
            expectedDueDate = (prefs.getString("expectedDueDate", "") ?: "").toLocalDateOrNull(),
            emergencyContactName = prefs.getString("emergencyContactName", "") ?: "",
            emergencyContactPhone = prefs.getString("emergencyContactPhone", "") ?: ""
        )

        return AppState(
            profile = profile,
            kickEvents = parseKickEvents(prefs.getString("kickEvents", "[]") ?: "[]"),
            dangerReports = parseDangerReports(prefs.getString("dangerReports", "[]") ?: "[]"),
            lastKickMillis = prefs.getLong("lastKickMillis", 0L)
        )
    }

    fun save(state: AppState) {
        prefs.edit()
            .putString("name", state.profile.name)
            .putString("language", state.profile.language.name)
            .putString("expectedDueDate", state.profile.expectedDueDate?.toStorageString().orEmpty())
            .putString("emergencyContactName", state.profile.emergencyContactName)
            .putString("emergencyContactPhone", state.profile.emergencyContactPhone)
            .putString("kickEvents", encodeKickEvents(state.kickEvents))
            .putString("dangerReports", encodeDangerReports(state.dangerReports))
            .putLong("lastKickMillis", state.lastKickMillis)
            .apply()
    }

    private fun parseKickEvents(raw: String): List<KickEvent> = runCatching {
        val array = JSONArray(raw)
        List(array.length()) { index ->
            val item = array.getJSONObject(index)
            KickEvent(
                id = item.getString("id"),
                timestampMillis = item.getLong("timestampMillis"),
                syncStatus = item.optString("syncStatus", "pending")
            )
        }
    }.getOrDefault(emptyList())

    private fun encodeKickEvents(events: List<KickEvent>): String {
        val array = JSONArray()
        events.forEach { event ->
            array.put(JSONObject().apply {
                put("id", event.id)
                put("timestampMillis", event.timestampMillis)
                put("syncStatus", event.syncStatus)
            })
        }
        return array.toString()
    }

    private fun parseDangerReports(raw: String): List<DangerReport> = runCatching {
        val array = JSONArray(raw)
        List(array.length()) { index ->
            val item = array.getJSONObject(index)
            val signsArray = item.getJSONArray("signs")
            DangerReport(
                id = item.getString("id"),
                signs = List(signsArray.length()) { signsArray.getString(it) },
                reportedAtMillis = item.getLong("reportedAtMillis"),
                acknowledged = item.getBoolean("acknowledged")
            )
        }
    }.getOrDefault(emptyList())

    private fun encodeDangerReports(reports: List<DangerReport>): String {
        val array = JSONArray()
        reports.forEach { report ->
            array.put(JSONObject().apply {
                put("id", report.id)
                put("signs", JSONArray(report.signs))
                put("reportedAtMillis", report.reportedAtMillis)
                put("acknowledged", report.acknowledged)
            })
        }
        return array.toString()
    }

    companion object {
        fun newKickEvent(nowMillis: Long): KickEvent = KickEvent(
            id = UUID.randomUUID().toString(),
            timestampMillis = nowMillis
        )

        fun newDangerReport(signs: List<String>, nowMillis: Long): DangerReport = DangerReport(
            id = UUID.randomUUID().toString(),
            signs = signs,
            reportedAtMillis = nowMillis,
            acknowledged = false
        )
    }
}
