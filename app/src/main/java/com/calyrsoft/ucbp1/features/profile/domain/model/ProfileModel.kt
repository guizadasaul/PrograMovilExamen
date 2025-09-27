package com.calyrsoft.ucbp1.features.profile.domain.model

import com.calyrsoft.ucbp1.features.profile.domain.model.value.Email
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PersonName
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhoneNumber
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhotoUrl
import com.calyrsoft.ucbp1.features.profile.domain.model.value.Summary


data class ProfileModel(
    val pathUrl: PhotoUrl,
    val name: PersonName,
    val email: Email,
    val cellphone: PhoneNumber,
    val summary: Summary
)