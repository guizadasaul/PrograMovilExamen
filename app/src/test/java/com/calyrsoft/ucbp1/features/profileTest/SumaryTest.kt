package com.calyrsoft.ucbp1.features.profileTest

import com.calyrsoft.ucbp1.features.profile.domain.model.value.Summary
import org.junit.Assert.assertThrows
import org.junit.Test
import kotlin.test.assertEquals


class SummaryTest {
    @Test
    fun `summary válido y recorta`() {
        val s = Summary.of("  Hola Springfield  ")
        assertEquals("Hola Springfield", s.value)
    }

    @Test
    fun `rechaza si excede 240 chars`() {
        val largo = "x".repeat(241)
        assertThrows(IllegalArgumentException::class.java) {
            Summary.of(largo)
        }
    }
}