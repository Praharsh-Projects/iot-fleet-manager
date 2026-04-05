package com.praharsh.fleetmanager.dto

import com.praharsh.fleetmanager.model.DeviceType
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern

data class DeviceCreateRequest(
    @field:NotBlank
    val name: String,

    @field:NotBlank
    @field:Pattern(regexp = "^[0-9A-Fa-f]{2}(:[0-9A-Fa-f]{2}){5}$", message = "MAC address must follow AA:BB:CC:DD:EE:FF")
    val macAddress: String,

    val ipAddress: String? = null,
    val type: DeviceType,
    val firmwareVersion: String? = null
)
