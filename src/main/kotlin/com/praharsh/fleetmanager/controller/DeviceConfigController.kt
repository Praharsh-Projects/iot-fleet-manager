package com.praharsh.fleetmanager.controller

import com.praharsh.fleetmanager.dto.ConfigAssignmentRequest
import com.praharsh.fleetmanager.dto.DeviceResponse
import com.praharsh.fleetmanager.service.DeviceConfigService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/devices/{deviceId}/config")
class DeviceConfigController(
    private val deviceConfigService: DeviceConfigService
) {

    @PostMapping
    fun assign(@PathVariable deviceId: UUID, @RequestBody request: ConfigAssignmentRequest): DeviceResponse {
        return deviceConfigService.assign(deviceId, request)
    }

    @GetMapping
    fun get(@PathVariable deviceId: UUID): Map<String, UUID?> {
        return mapOf("profileId" to deviceConfigService.get(deviceId))
    }

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun remove(@PathVariable deviceId: UUID) {
        deviceConfigService.remove(deviceId)
    }
}
