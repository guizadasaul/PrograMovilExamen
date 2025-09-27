package com.calyrsoft.ucbp1.features.profile.domain.model.value

@JvmInline
value class PersonName private constructor(val value: String) {
    companion object {
        fun of(raw: String): PersonName {
            require(raw.isNotBlank()) { "El nombre no puede estar vacío." }
            require(raw.length <= 60) { "El nombre no debe exceder 60 caracteres." }
            return PersonName(raw.trim())
        }
    }
}
