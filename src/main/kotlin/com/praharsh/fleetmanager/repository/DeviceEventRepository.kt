package com.praharsh.fleetmanager.repository

import com.praharsh.fleetmanager.model.DeviceEvent
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface DeviceEventRepository : JpaRepository<DeviceEvent, UUID> {
    fun findByDeviceIdOrderByOccurredAtDesc(deviceId: UUID): List<DeviceEvent>
}
