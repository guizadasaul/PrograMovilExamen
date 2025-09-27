package com.calyrsoft.ucbp1.features.profileTest

import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhoneNumber
import org.junit.Assert.assertThrows
import org.junit.Test
import kotlin.test.assertEquals


class PhoneNumberTest {
    @Test
    fun `teléfono válido`() {
        val p = PhoneNumber.of("+1 (939) 555-7422")
        assertEquals("+1 (939) 555-7422", p.value)
    }

    @Test
    fun `teléfono inválido por pocos dígitos`() {
        assertThrows(IllegalArgumentException::class.java) {
            PhoneNumber.of("123-45")
        }
    }

    @Test
    fun `teléfono inválido por caracteres no permitidos`() {
        assertThrows(IllegalArgumentException::class.java) {
            PhoneNumber.of("abc-123-456")
        }
    }
}