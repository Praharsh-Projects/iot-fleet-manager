package com.praharsh.fleetmanager.repository

import com.praharsh.fleetmanager.model.DeviceConfigAssignment
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface DeviceConfigAssignmentRepository : JpaRepository<DeviceConfigAssignment, UUID> {
    fun findByDeviceId(deviceId: UUID): DeviceConfigAssignment?
    fun deleteByDeviceId(deviceId: UUID): Long
}
