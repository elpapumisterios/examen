package com.calyrsoft.ucbp1.features.profile.domain.model

import org.junit.Test
import org.junit.Assert.*

class ProfileModelTest {

    @Test
    fun `name should not be blank`() {
        try {
            val name = Name("")
            fail("Debe lanzar excepción si el nombre está vacío")
        } catch (e: IllegalArgumentException) {
            assertEquals("El nombre no puede estar vacío", e.message)
        }
    }

    @Test
    fun `email should contain @`() {
        try {
            val email = Email("correo-sin-arroba.com")
            fail("Debe lanzar excepción si el email no tiene @")
        } catch (e: IllegalArgumentException) {
            assertEquals("Email inválido", e.message)
        }
    }

    @Test
    fun `age should not be negative`() {
        try {
            val age = Age(-1)
            fail("Debe lanzar excepción si la edad es negativa")
        } catch (e: IllegalArgumentException) {
            assertEquals("La edad no puede ser negativa", e.message)
        }
    }

    @Test
    fun `profile model can be created`() {
        val profile = ProfileModel(
            pathUrl = "https://example.com/avatar.png",
            name = "Juan",
            email = "juan@example.com",
            cellphone = "123456789",
            summary = "Resumen de prueba"
        )
        assertEquals("Juan", profile.name)
        assertEquals("juan@example.com", profile.email)
    }
}
