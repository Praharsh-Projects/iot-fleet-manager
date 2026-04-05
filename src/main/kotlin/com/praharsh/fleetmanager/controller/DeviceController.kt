package com.praharsh.fleetmanager.controller

import com.praharsh.fleetmanager.dto.DeviceCreateRequest
import com.praharsh.fleetmanager.dto.DeviceEventResponse
import com.praharsh.fleetmanager.dto.DeviceResponse
import com.praharsh.fleetmanager.dto.DeviceStatusUpdateRequest
import com.praharsh.fleetmanager.dto.DeviceUpdateRequest
import com.praharsh.fleetmanager.model.DeviceStatus
import com.praharsh.fleetmanager.model.DeviceType
import com.praharsh.fleetmanager.service.DeviceService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/v1/devices")
class DeviceController(
    private val deviceService: DeviceService
) {

    @PostMapping
    fun create(@Valid @RequestBody request: DeviceCreateRequest): ResponseEntity<DeviceResponse> {
        val created = deviceService.create(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(created)
    }

    @GetMapping
    fun list(
        @RequestParam(required = false) type: DeviceType?,
        @RequestParam(required = false) status: DeviceStatus?
    ): List<DeviceResponse> = deviceService.list(type, status)

    @GetMapping("/{id}")
    fun get(@PathVariable id: UUID): DeviceResponse = deviceService.get(id)

    @PutMapping("/{id}")
    fun update(@PathVariable id: UUID, @RequestBody request: DeviceUpdateRequest): DeviceResponse {
        return deviceService.update(id, request)
    }

    @PatchMapping("/{id}/status")
    fun updateStatus(@PathVariable id: UUID, @RequestBody request: DeviceStatusUpdateRequest): DeviceResponse {
        return deviceService.updateStatus(id, request)
    }

    @GetMapping("/{id}/events")
    fun events(@PathVariable id: UUID): List<DeviceEventResponse> = deviceService.events(id)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable id: UUID) {
        deviceService.delete(id)
    }
}
