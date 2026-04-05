package com.praharsh.fleetmanager.service

import com.praharsh.fleetmanager.dto.ConfigAssignmentRequest
import com.praharsh.fleetmanager.dto.DeviceResponse
import com.praharsh.fleetmanager.model.DeviceConfigAssignment
import com.praharsh.fleetmanager.model.EventType
import com.praharsh.fleetmanager.repository.DeviceConfigAssignmentRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class DeviceConfigService(
    private val deviceService: DeviceService,
    private val profileService: ConfigProfileService,
    private val assignmentRepository: DeviceConfigAssignmentRepository,
    private val eventService: DeviceEventService
) {
    @Transactional
    fun assign(deviceId: UUID, request: ConfigAssignmentRequest): DeviceResponse {
        val device = deviceService.findEntity(deviceId)
        val profile = profileService.findEntity(request.profileId)
        val existing = assignmentRepository.findByDeviceId(deviceId)

        existing?.let {
            assignmentRepository.delete(it)
        }

        assignmentRepository.save(
            DeviceConfigAssignment(
                device = device,
                profile = profile,
                assignedBy = request.assignedBy
            )
        )

        eventService.record(device, EventType.CONFIG_UPDATED, existing?.profile?.id?.toString(), profile.id.toString())
        return deviceService.get(deviceId)
    }

    fun get(deviceId: UUID): UUID? {
        deviceService.findEntity(deviceId)
        return assignmentRepository.findByDeviceId(deviceId)?.profile?.id
    }

    @Transactional
    fun remove(deviceId: UUID) {
        val device = deviceService.findEntity(deviceId)
        val existing = assignmentRepository.findByDeviceId(deviceId)
        existing?.let {
            assignmentRepository.delete(it)
            eventService.record(device, EventType.CONFIG_UPDATED, it.profile.id.toString(), null)
        }
    }
}
