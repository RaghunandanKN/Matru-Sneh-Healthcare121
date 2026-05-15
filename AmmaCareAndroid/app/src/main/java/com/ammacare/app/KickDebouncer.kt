package com.ammacare.app

class KickDebouncer(private val minimumGapMillis: Long = 1_000L) {
    fun canRegister(lastKickMillis: Long, nowMillis: Long): Boolean {
        return lastKickMillis == 0L || nowMillis - lastKickMillis >= minimumGapMillis
    }
}
