package com.praharsh.fleetmanager.dto

data class ConfigProfileUpdateRequest(
    val name: String? = null,
    val description: String? = null,
    val settings: Map<String, Any>? = null
)
