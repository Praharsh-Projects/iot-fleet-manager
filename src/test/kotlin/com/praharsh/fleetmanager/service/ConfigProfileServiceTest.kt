package com.praharsh.fleetmanager.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.praharsh.fleetmanager.dto.ConfigProfileCreateRequest
import com.praharsh.fleetmanager.model.ConfigProfile
import com.praharsh.fleetmanager.repository.ConfigProfileRepository
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class ConfigProfileServiceTest {

    private val repository = mockk<ConfigProfileRepository>()
    private val objectMapper = ObjectMapper()
    private val service = ConfigProfileService(repository, objectMapper)

    @Test
    fun `creates profile with serialized settings`() {
        every { repository.save(any()) } answers { firstArg<ConfigProfile>() }

        val response = service.create(
            ConfigProfileCreateRequest(
                name = "edge-profile",
                settings = mapOf("sampleRate" to "10s", "threshold" to 5)
            )
        )

        assertEquals("edge-profile", response.name)
        assertEquals(true, response.settingsJson.contains("sampleRate"))
    }
}
