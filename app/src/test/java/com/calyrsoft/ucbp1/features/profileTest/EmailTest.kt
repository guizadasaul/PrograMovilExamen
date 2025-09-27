package com.calyrsoft.ucbp1.features.profileTest

import com.calyrsoft.ucbp1.features.profile.domain.model.value.Email
import org.junit.Assert.assertThrows
import org.junit.Test
import kotlin.test.assertEquals

class EmailTest {
    @Test
    fun `email válido`() {
        val email = Email.of("lisa@springfield.edu")
        assertEquals("lisa@springfield.edu", email.value)
    }

    @Test
    fun `email inválido`() {
        assertThrows(IllegalArgumentException::class.java) {
            Email.of("lisa@@springfield")
        }
    }
}
