package com.ammacare.app

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class KickDebouncerTest {
    private val debouncer = KickDebouncer()

    @Test
    fun firstTapCanRegister() {
        assertThat(debouncer.canRegister(lastKickMillis = 0L, nowMillis = 10L)).isTrue()
    }

    @Test
    fun tapInsideOneSecondIsIgnored() {
        assertThat(debouncer.canRegister(lastKickMillis = 1_000L, nowMillis = 1_700L)).isFalse()
    }

    @Test
    fun tapAtOneSecondCanRegister() {
        assertThat(debouncer.canRegister(lastKickMillis = 1_000L, nowMillis = 2_000L)).isTrue()
    }
}
