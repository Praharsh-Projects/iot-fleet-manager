package com.praharsh.fleetmanager.service

import com.praharsh.fleetmanager.dto.DeviceCreateRequest
import com.praharsh.fleetmanager.dto.DeviceEventResponse
import com.praharsh.fleetmanager.dto.DeviceResponse
import com.praharsh.fleetmanager.dto.DeviceStatusUpdateRequest
import com.praharsh.fleetmanager.dto.DeviceUpdateRequest
import com.praharsh.fleetmanager.exception.DeviceNotFoundException
import com.praharsh.fleetmanager.model.Device
import com.praharsh.fleetmanager.model.DeviceStatus
import com.praharsh.fleetmanager.model.DeviceType
import com.praharsh.fleetmanager.model.EventType
import com.praharsh.fleetmanager.repository.DeviceConfigAssignmentRepository
import com.praharsh.fleetmanager.repository.DeviceEventRepository
import com.praharsh.fleetmanager.repository.DeviceRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class DeviceService(
    private val deviceRepository: DeviceRepository,
    private val assignmentRepository: DeviceConfigAssignmentRepository,
    private val eventRepository: DeviceEventRepository,
    private val eventService: DeviceEventService,
    private val stateMachine: DeviceStatusStateMachine
) {
    fun create(request: DeviceCreateRequest): DeviceResponse {
        if (deviceRepository.existsByMacAddress(request.macAddress)) {
            throw IllegalArgumentException("Device with MAC ${request.macAddress} already exists")
        }

        val device = deviceRepository.save(
            Device(
                name = request.name,
                macAddress = request.macAddress,
                ipAddress = request.ipAddress,
                type = request.type,
                firmwareVersion = request.firmwareVersion,
                status = DeviceStatus.UNKNOWN
            )
        )

        eventService.record(device, EventType.STATUS_CHANGE, null, device.status.name)
        return device.toResponse()
    }

    fun list(type: DeviceType?, status: DeviceStatus?): List<DeviceResponse> {
        val devices = when {
            type != null && status != null -> deviceRepository.findByTypeAndStatus(type, status)
            type != null -> deviceRepository.findByType(type)
            status != null -> deviceRepository.findByStatus(status)
            else -> deviceRepository.findAll()
        }

        return devices.map { it.toResponse() }
    }

    fun get(deviceId: UUID): DeviceResponse = findEntity(deviceId).toResponse()

    @Transactional
    fun update(deviceId: UUID, request: DeviceUpdateRequest): DeviceResponse {
        val device = findEntity(deviceId)
        request.name?.let { device.name = it }
        request.ipAddress?.let { device.ipAddress = it }
        request.type?.let { device.type = it }

        request.firmwareVersion?.let {
            val previous = device.firmwareVersion
            device.firmwareVersion = it
            if (previous != it) {
                eventService.record(device, EventType.FIRMWARE_UPDATED, previous, it)
            }
        }

        return device.toResponse()
    }

    @Transactional
    fun updateStatus(deviceId: UUID, request: DeviceStatusUpdateRequest): DeviceResponse {
        val device = findEntity(deviceId)
        stateMachine.validate(device.status, request.status)

        val previous = device.status
        device.status = request.status
        device.lastSeenAt = request.lastSeenAt

        eventService.record(device, EventType.STATUS_CHANGE, previous.name, request.status.name)
        return device.toResponse()
    }

    fun delete(deviceId: UUID) {
        val device = findEntity(deviceId)
        deviceRepository.delete(device)
    }

    fun events(deviceId: UUID): List<DeviceEventResponse> {
        if (!deviceRepository.existsById(deviceId)) {
            throw DeviceNotFoundException(deviceId.toString())
        }

        return eventRepository.findByDeviceIdOrderByOccurredAtDesc(deviceId)
            .map {
                DeviceEventResponse(
                    id = it.id,
                    eventType = it.eventType,
                    previousValue = it.previousValue,
                    newValue = it.newValue,
                    occurredAt = it.occurredAt
                )
            }
    }

    fun findEntity(deviceId: UUID): Device {
        return deviceRepository.findById(deviceId)
            .orElseThrow { DeviceNotFoundException(deviceId.toString()) }
    }

    private fun Device.toResponse(): DeviceResponse = DeviceResponse(
        id = id,
        name = name,
        macAddress = macAddress,
        ipAddress = ipAddress,
        type = type,
        status = status,
        firmwareVersion = firmwareVersion,
        registeredAt = registeredAt,
        lastSeenAt = lastSeenAt,
        configProfileId = assignmentRepository.findByDeviceId(id)?.profile?.id
    )
}
