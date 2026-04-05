package com.praharsh.fleetmanager.dto

import java.time.Instant
import java.util.UUID

data class ConfigProfileResponse(
    val id: UUID,
    val name: String,
    val description: String?,
    val settingsJson: String,
    val createdAt: Instant
)
