package com.praharsh.fleetmanager.service

import com.praharsh.fleetmanager.model.Device
import com.praharsh.fleetmanager.model.DeviceEvent
import com.praharsh.fleetmanager.model.EventType
import com.praharsh.fleetmanager.repository.DeviceEventRepository
import org.springframework.stereotype.Service

@Service
class DeviceEventService(
    private val eventRepository: DeviceEventRepository
) {
    fun record(device: Device, type: EventType, previous: String?, current: String?) {
        eventRepository.save(
            DeviceEvent(
                device = device,
                eventType = type,
                previousValue = previous,
                newValue = current
            )
        )
    }
}
