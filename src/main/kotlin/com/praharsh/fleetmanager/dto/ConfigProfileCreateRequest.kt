package com.praharsh.fleetmanager.dto

import jakarta.validation.constraints.NotBlank

data class ConfigProfileCreateRequest(
    @field:NotBlank
    val name: String,
    val description: String? = null,
    val settings: Map<String, Any> = emptyMap()
)
