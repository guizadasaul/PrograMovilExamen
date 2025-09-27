package com.calyrsoft.ucbp1.features.profileTest

import com.calyrsoft.ucbp1.features.profile.domain.model.ProfileModel
import com.calyrsoft.ucbp1.features.profile.domain.model.value.Email
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PersonName
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhoneNumber
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhotoUrl
import com.calyrsoft.ucbp1.features.profile.domain.model.value.Summary
import org.junit.Test
import kotlin.test.assertEquals

class ProfileModelTest {

    @Test
    fun `crea profile con VOs válidos`() {
        val profile = ProfileModel(
            pathUrl = PhotoUrl.of("https://example.com/homer.jpg"),
            name = PersonName.of("Homero J. Simpson"),
            email = Email.of("homero.simpson@springfieldmail.com"),
            cellphone = PhoneNumber.of("+1 (939) 555-7422"),
            summary = Summary.of("Inspector de seguridad nuclear.")
        )

        assertEquals("Homero J. Simpson", profile.name.value)
        assertEquals("https://example.com/homer.jpg", profile.pathUrl.value)
    }
}