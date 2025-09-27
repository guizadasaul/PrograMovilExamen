package com.calyrsoft.ucbp1.features.profile.data.repository

import com.calyrsoft.ucbp1.features.profile.domain.model.ProfileModel
import com.calyrsoft.ucbp1.features.profile.domain.model.value.Email
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PersonName
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhoneNumber
import com.calyrsoft.ucbp1.features.profile.domain.model.value.PhotoUrl
import com.calyrsoft.ucbp1.features.profile.domain.model.value.Summary
import com.calyrsoft.ucbp1.features.profile.domain.repository.IProfileRepository

class ProfileRepository: IProfileRepository {
    override fun fetchData(): Result<ProfileModel> {
        return Result.success(
            ProfileModel(
                name = PersonName.of("Homero J. Simpson"),
                email = Email.of("homero.simpson@springfieldmail.com"),
                cellphone = PhoneNumber.of("+1 (939) 555-7422"),
                pathUrl = PhotoUrl.of("https://www.viaempresa.cat/uploads/s1/43/99/69/homer.jpg"),
                summary = Summary.of("Ciudadano de Springfield y dedicado inspector de seguridad en la Planta Nuclear.")
            )
        )
    }
}