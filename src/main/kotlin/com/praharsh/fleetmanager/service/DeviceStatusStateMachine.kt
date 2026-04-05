package com.praharsh.fleetmanager.service

import com.praharsh.fleetmanager.exception.InvalidStateTransitionException
import com.praharsh.fleetmanager.model.DeviceStatus
import org.springframework.stereotype.Component

@Component
class DeviceStatusStateMachine {
    private val allowedTransitions: Map<DeviceStatus, Set<DeviceStatus>> = mapOf(
        DeviceStatus.UNKNOWN to setOf(DeviceStatus.ONLINE, DeviceStatus.OFFLINE, DeviceStatus.UNREACHABLE),
        DeviceStatus.ONLINE to setOf(DeviceStatus.OFFLINE, DeviceStatus.UNREACHABLE),
        DeviceStatus.OFFLINE to setOf(DeviceStatus.ONLINE, DeviceStatus.UNREACHABLE),
        DeviceStatus.UNREACHABLE to setOf(DeviceStatus.ONLINE, DeviceStatus.OFFLINE)
    )

    fun validate(current: DeviceStatus, target: DeviceStatus) {
        if (current == target) {
            return
        }

        val allowed = allowedTransitions[current].orEmpty()
        if (target !in allowed) {
            throw InvalidStateTransitionException("Invalid transition from $current to $target")
        }
    }
}
