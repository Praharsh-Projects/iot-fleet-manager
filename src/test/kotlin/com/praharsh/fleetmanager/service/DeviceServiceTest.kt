package com.praharsh.fleetmanager.service

import com.praharsh.fleetmanager.dto.DeviceCreateRequest
import com.praharsh.fleetmanager.dto.DeviceStatusUpdateRequest
import com.praharsh.fleetmanager.exception.InvalidStateTransitionException
import com.praharsh.fleetmanager.model.Device
import com.praharsh.fleetmanager.model.DeviceStatus
import com.praharsh.fleetmanager.model.DeviceType
import com.praharsh.fleetmanager.repository.DeviceConfigAssignmentRepository
import com.praharsh.fleetmanager.repository.DeviceEventRepository
import com.praharsh.fleetmanager.repository.DeviceRepository
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.runs
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class DeviceServiceTest {

    private val deviceRepository = mockk<DeviceRepository>()
    private val assignmentRepository = mockk<DeviceConfigAssignmentRepository>()
    private val eventRepository = mockk<DeviceEventRepository>()
    private val eventService = mockk<DeviceEventService>()
    private val stateMachine = DeviceStatusStateMachine()

    private val service = DeviceService(
        deviceRepository,
        assignmentRepository,
        eventRepository,
        eventService,
        stateMachine
    )

    @Test
    fun `create rejects duplicate mac`() {
        every { deviceRepository.existsByMacAddress("AA:BB:CC:DD:EE:FF") } returns true

        assertThrows(IllegalArgumentException::class.java) {
            service.create(
                DeviceCreateRequest(
                    name = "sensor-1",
                    macAddress = "AA:BB:CC:DD:EE:FF",
                    type = DeviceType.SENSOR
                )
            )
        }
    }

    @Test
    fun `create stores device and emits event`() {
        val newDevice = Device(name = "sensor-1", macAddress = "AA:BB:CC:DD:EE:11", type = DeviceType.SENSOR)

        every { deviceRepository.existsByMacAddress(any()) } returns false
        every { deviceRepository.save(any()) } returns newDevice
        every { assignmentRepository.findByDeviceId(newDevice.id) } returns null
        every { eventService.record(any(), any(), any(), any()) } just runs

        val response = service.create(
            DeviceCreateRequest(
                name = "sensor-1",
                macAddress = "AA:BB:CC:DD:EE:11",
                type = DeviceType.SENSOR
            )
        )

        assertEquals(DeviceStatus.UNKNOWN, response.status)
        verify(exactly = 1) { eventService.record(any(), any(), any(), any()) }
    }

    @Test
    fun `update status enforces state transitions`() {
        val device = Device(
            name = "gateway-1",
            macAddress = "AA:BB:CC:DD:EE:22",
            type = DeviceType.GATEWAY,
            status = DeviceStatus.ONLINE
        )

        every { deviceRepository.findById(device.id) } returns java.util.Optional.of(device)

        assertThrows(InvalidStateTransitionException::class.java) {
            service.updateStatus(device.id, DeviceStatusUpdateRequest(status = DeviceStatus.UNKNOWN))
        }
    }
}
