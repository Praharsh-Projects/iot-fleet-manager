package com.praharsh.fleetmanager.service

import com.praharsh.fleetmanager.exception.InvalidStateTransitionException
import com.praharsh.fleetmanager.model.DeviceStatus
import org.junit.jupiter.api.Assertions.assertDoesNotThrow
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

class DeviceStatusStateMachineTest {

    private val stateMachine = DeviceStatusStateMachine()

    @Test
    fun `allows unknown to online`() {
        assertDoesNotThrow {
            stateMachine.validate(DeviceStatus.UNKNOWN, DeviceStatus.ONLINE)
        }
    }

    @Test
    fun `allows online to unreachable`() {
        assertDoesNotThrow {
            stateMachine.validate(DeviceStatus.ONLINE, DeviceStatus.UNREACHABLE)
        }
    }

    @Test
    fun `rejects online to unknown`() {
        assertThrows(InvalidStateTransitionException::class.java) {
            stateMachine.validate(DeviceStatus.ONLINE, DeviceStatus.UNKNOWN)
        }
    }
}
