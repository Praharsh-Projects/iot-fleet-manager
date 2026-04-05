package com.praharsh.fleetmanager.graphql

import com.praharsh.fleetmanager.dto.ConfigAssignmentRequest
import com.praharsh.fleetmanager.dto.ConfigProfileResponse
import com.praharsh.fleetmanager.dto.DeviceEventResponse
import com.praharsh.fleetmanager.dto.DeviceResponse
import com.praharsh.fleetmanager.dto.DeviceStatusUpdateRequest
import com.praharsh.fleetmanager.model.DeviceStatus
import com.praharsh.fleetmanager.model.DeviceType
import com.praharsh.fleetmanager.service.ConfigProfileService
import com.praharsh.fleetmanager.service.DeviceConfigService
import com.praharsh.fleetmanager.service.DeviceService
import org.springframework.graphql.data.method.annotation.Argument
import org.springframework.graphql.data.method.annotation.MutationMapping
import org.springframework.graphql.data.method.annotation.QueryMapping
import org.springframework.stereotype.Controller
import java.util.UUID

@Controller
class DeviceGraphqlController(
    private val deviceService: DeviceService,
    private val profileService: ConfigProfileService,
    private val configService: DeviceConfigService
) {

    @QueryMapping
    fun devices(
        @Argument type: DeviceType?,
        @Argument status: DeviceStatus?
    ): List<DeviceResponse> = deviceService.list(type, status)

    @QueryMapping
    fun device(@Argument id: String): DeviceResponse? {
        val deviceId = UUID.fromString(id)
        return runCatching { deviceService.get(deviceId) }.getOrNull()
    }

    @QueryMapping
    fun profiles(): List<ConfigProfileResponse> = profileService.list()

    @QueryMapping
    fun profile(@Argument id: String): ConfigProfileResponse? {
        val profileId = UUID.fromString(id)
        return runCatching { profileService.get(profileId) }.getOrNull()
    }

    @QueryMapping
    fun deviceEvents(@Argument deviceId: String): List<DeviceEventResponse> {
        return deviceService.events(UUID.fromString(deviceId))
    }

    @MutationMapping
    fun updateDeviceStatus(@Argument id: String, @Argument status: DeviceStatus): DeviceResponse {
        return deviceService.updateStatus(UUID.fromString(id), DeviceStatusUpdateRequest(status = status))
    }

    @MutationMapping
    fun assignConfigProfile(
        @Argument deviceId: String,
        @Argument profileId: String,
        @Argument assignedBy: String?
    ): DeviceResponse {
        return configService.assign(
            UUID.fromString(deviceId),
            ConfigAssignmentRequest(profileId = UUID.fromString(profileId), assignedBy = assignedBy)
        )
    }
}
