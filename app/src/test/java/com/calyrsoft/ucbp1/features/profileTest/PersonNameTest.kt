package com.calyrsoft.ucbp1.features.profileTest

import com.calyrsoft.ucbp1.features.profile.domain.model.value.PersonName
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.test.assertEquals

class PersonNameTest {
    @Test
    fun `crea nombre válido`() {
        val name = PersonName.of("Lisa Simpson")
        assertEquals("Lisa Simpson", name.value)
    }

    @Test
    fun `falla si vacío`() {
        val ex = assertThrows(IllegalArgumentException::class.java) {
            PersonName.of("   ")
        }
        assertTrue(ex.message!!.contains("vacío"))
    }

    @Test
    fun `falla si supera 60 chars`() {
        val largo = "A".repeat(61)
        val ex = assertThrows(IllegalArgumentException::class.java) {
            PersonName.of(largo)
        }
        assertTrue(ex.message!!.contains("60"))
    }
}