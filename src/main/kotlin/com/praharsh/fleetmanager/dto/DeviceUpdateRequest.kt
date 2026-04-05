package com.praharsh.fleetmanager.dto

import com.praharsh.fleetmanager.model.DeviceType

data class DeviceUpdateRequest(
    val name: String? = null,
    val ipAddress: String? = null,
    val type: DeviceType? = null,
    val firmwareVersion: String? = null
)
