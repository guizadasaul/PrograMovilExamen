package com.calyrsoft.ucbp1.features.profile.domain.model.value

import java.net.URI


@JvmInline
value class PhotoUrl private constructor(val value: String) {
    companion object {
        fun of(raw: String): PhotoUrl {
            require(raw.isNotBlank()) { "URL de foto no puede estar vacía." }
            try {
                val uri = URI(raw)
                require(uri.scheme == "http" || uri.scheme == "https") { "URL debe ser http/https." }
                require(!uri.host.isNullOrBlank()) { "URL inválida (host vacío)." }
            } catch (e: Exception) {
                throw IllegalArgumentException("URL inválida.")
            }
            return PhotoUrl(raw)
        }
    }
}