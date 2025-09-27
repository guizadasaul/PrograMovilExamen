package com.calyrsoft.ucbp1.features.profileTest

import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhotoUrl
import org.junit.Assert.assertThrows
import org.junit.Test
import kotlin.test.assertEquals


class PhotoUrlTest {
    @Test
    fun `url válida https`() {
        val u = PhotoUrl.of("https://example.com/pic.jpg")
        assertEquals("https://example.com/pic.jpg", u.value)
    }

    @Test
    fun `rechaza sin esquema https-http`() {
        assertThrows(IllegalArgumentException::class.java) {
            PhotoUrl.of("ftp://server/file.png")
        }
    }

    @Test
    fun `rechaza url inválida`() {
        assertThrows(IllegalArgumentException::class.java) {
            PhotoUrl.of("https://")
        }
    }
}