package com.calyrsoft.ucbp1.features.profile.domain.model.value

@JvmInline
value class Email private constructor(val value: String) {
    companion object {
        private val REGEX = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        fun of(raw: String): Email {
            require(REGEX.matches(raw)) { "Email inválido." }
            return Email(raw)
        }
    }
}
