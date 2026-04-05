package com.praharsh.fleetmanager.dto

import com.praharsh.fleetmanager.model.EventType
import java.time.Instant
import java.util.UUID

data class DeviceEventResponse(
    val id: UUID,
    val eventType: EventType,
    val previousValue: String?,
    val newValue: String?,
    val occurredAt: Instant
)
