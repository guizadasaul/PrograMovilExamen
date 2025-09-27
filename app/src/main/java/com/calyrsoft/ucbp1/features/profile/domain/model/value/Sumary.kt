package com.calyrsoft.ucbp1.features.profile.domain.model.value

@JvmInline
value class Summary private constructor(val value: String) {
    companion object {
        fun of(raw: String): Summary {
            val text = raw.trim()
            require(text.length <= 240) { "El resumen no debe exceder 240 caracteres." }
            return Summary(text)
        }
    }
}
