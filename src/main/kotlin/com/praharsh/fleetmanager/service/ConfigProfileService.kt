package com.praharsh.fleetmanager.service

import com.fasterxml.jackson.databind.ObjectMapper
import com.praharsh.fleetmanager.dto.ConfigProfileCreateRequest
import com.praharsh.fleetmanager.dto.ConfigProfileResponse
import com.praharsh.fleetmanager.dto.ConfigProfileUpdateRequest
import com.praharsh.fleetmanager.exception.ConfigProfileNotFoundException
import com.praharsh.fleetmanager.model.ConfigProfile
import com.praharsh.fleetmanager.repository.ConfigProfileRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class ConfigProfileService(
    private val profileRepository: ConfigProfileRepository,
    private val objectMapper: ObjectMapper
) {
    fun create(request: ConfigProfileCreateRequest): ConfigProfileResponse {
        val profile = profileRepository.save(
            ConfigProfile(
                name = request.name,
                description = request.description,
                settingsJson = objectMapper.writeValueAsString(request.settings)
            )
        )
        return profile.toResponse()
    }

    fun list(): List<ConfigProfileResponse> = profileRepository.findAll().map { it.toResponse() }

    fun get(profileId: UUID): ConfigProfileResponse = findEntity(profileId).toResponse()

    @Transactional
    fun update(profileId: UUID, request: ConfigProfileUpdateRequest): ConfigProfileResponse {
        val profile = findEntity(profileId)
        request.name?.let { profile.name = it }
        request.description?.let { profile.description = it }
        request.settings?.let { profile.settingsJson = objectMapper.writeValueAsString(it) }
        return profile.toResponse()
    }

    fun findEntity(profileId: UUID): ConfigProfile {
        return profileRepository.findById(profileId)
            .orElseThrow { ConfigProfileNotFoundException(profileId.toString()) }
    }

    private fun ConfigProfile.toResponse(): ConfigProfileResponse = ConfigProfileResponse(
        id = id,
        name = name,
        description = description,
        settingsJson = settingsJson,
        createdAt = createdAt
    )
}
