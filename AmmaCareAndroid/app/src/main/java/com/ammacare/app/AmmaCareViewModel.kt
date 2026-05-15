package com.ammacare.app

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class AmmaCareViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AmmaCareRepository(application)
    private val debouncer = KickDebouncer()

    private val _state = MutableStateFlow(repository.load())
    val state: StateFlow<AppState> = _state

    fun registerKick(nowMillis: Long = System.currentTimeMillis()): Boolean {
        val current = _state.value
        if (!debouncer.canRegister(current.lastKickMillis, nowMillis)) return false

        val next = current.copy(
            kickEvents = current.kickEvents + AmmaCareRepository.newKickEvent(nowMillis),
            lastKickMillis = nowMillis
        )
        persist(next)
        return true
    }

    fun resetToday() {
        val next = _state.value.copy(
            kickEvents = _state.value.kickEvents.filterNot { it.timestampMillis.isToday() },
            lastKickMillis = 0L
        )
        persist(next)
    }

    fun updateLanguage(language: Language) {
        persist(_state.value.copy(profile = _state.value.profile.copy(language = language)))
    }

    fun updateProfile(profile: Profile) {
        persist(_state.value.copy(profile = profile))
    }

    fun reportDangerSigns(signs: List<String>) {
        if (signs.isEmpty()) return
        val next = _state.value.copy(
            dangerReports = _state.value.dangerReports + AmmaCareRepository.newDangerReport(
                signs = signs,
                nowMillis = System.currentTimeMillis()
            )
        )
        persist(next)
    }

    fun acknowledgeActiveAlert() {
        val activeId = _state.value.activeAlert?.id ?: return
        val next = _state.value.copy(
            dangerReports = _state.value.dangerReports.map {
                if (it.id == activeId) it.copy(acknowledged = true) else it
            }
        )
        persist(next)
    }

    private fun persist(next: AppState) {
        _state.update { next }
        repository.save(next)
    }
}
