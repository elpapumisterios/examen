package com.calyrsoft.ucbp1.features.profile.domain.model

@JvmInline
value class Name(val value: String) {
    init {
        require(value.isNotBlank()) { "El nombre no puede estar vacío" }
    }
}

@JvmInline
value class Email(val value: String) {
    init {
        require(value.contains("@")) { "Email inválido" }
    }
}

@JvmInline
value class Cellphone(val value: String) {
    init {
        require(value.isNotBlank()) { "El teléfono no puede estar vacío" }
    }
}

@JvmInline
value class Summary(val value: String) {
    init {
        require(value.isNotBlank()) { "El resumen no puede estar vacío" }
    }
}
