package com.praharsh.fleetmanager.repository

import com.praharsh.fleetmanager.model.Device
import com.praharsh.fleetmanager.model.DeviceStatus
import com.praharsh.fleetmanager.model.DeviceType
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface DeviceRepository : JpaRepository<Device, UUID> {
    fun findByType(type: DeviceType): List<Device>
    fun findByStatus(status: DeviceStatus): List<Device>
    fun findByTypeAndStatus(type: DeviceType, status: DeviceStatus): List<Device>
    fun existsByMacAddress(macAddress: String): Boolean
}
