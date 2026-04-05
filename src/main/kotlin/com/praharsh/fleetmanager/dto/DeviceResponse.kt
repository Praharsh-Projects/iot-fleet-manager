package com.praharsh.fleetmanager.dto

import com.praharsh.fleetmanager.model.DeviceStatus
import com.praharsh.fleetmanager.model.DeviceType
import java.time.Instant
import java.util.UUID

data class DeviceResponse(
    val id: UUID,
    val name: String,
    val macAddress: String,
    val ipAddress: String?,
    val type: DeviceType,
    val status: DeviceStatus,
    val firmwareVersion: String?,
    val registeredAt: Instant,
    val lastSeenAt: Instant?,
    val configProfileId: UUID?
)
