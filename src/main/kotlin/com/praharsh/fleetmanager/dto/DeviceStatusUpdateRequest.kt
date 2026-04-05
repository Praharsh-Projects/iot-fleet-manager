package com.praharsh.fleetmanager.dto

import com.praharsh.fleetmanager.model.DeviceStatus
import java.time.Instant

data class DeviceStatusUpdateRequest(
    val status: DeviceStatus,
    val lastSeenAt: Instant? = Instant.now()
)
