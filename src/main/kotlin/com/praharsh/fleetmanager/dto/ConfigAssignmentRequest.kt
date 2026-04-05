package com.praharsh.fleetmanager.dto

import java.util.UUID

data class ConfigAssignmentRequest(
    val profileId: UUID,
    val assignedBy: String? = null
)
