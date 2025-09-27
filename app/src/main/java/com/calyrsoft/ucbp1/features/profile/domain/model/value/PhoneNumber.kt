package com.calyrsoft.ucbp1.features.profile.domain.model.value

@JvmInline
value class PhoneNumber private constructor(val value: String) {
    companion object {
        // Permite +, espacios, guiones, paréntesis. Longitud 7–20 (sólo dígitos contados).
        private val VISIBLE_PATTERN = Regex("^[+()\\d\\s-]{7,25}$")
        fun of(raw: String): PhoneNumber {
            require(VISIBLE_PATTERN.matches(raw)) { "Teléfono inválido." }
            val digits = raw.filter { it.isDigit() }
            require(digits.length in 7..20) { "Teléfono inválido (cantidad de dígitos)." }
            return PhoneNumber(raw)
        }
    }
}
