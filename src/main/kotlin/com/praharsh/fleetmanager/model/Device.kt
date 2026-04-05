package com.praharsh.fleetmanager.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "devices")
data class Device(
    @Id
    val id: UUID = UUID.randomUUID(),

    @Column(nullable = false, length = 100)
    var name: String,

    @Column(name = "mac_address", nullable = false, unique = true, length = 17)
    var macAddress: String,

    @Column(name = "ip_address", length = 45)
    var ipAddress: String? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var type: DeviceType,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var status: DeviceStatus = DeviceStatus.UNKNOWN,

    @Column(name = "firmware_version", length = 50)
    var firmwareVersion: String? = null,

    @Column(name = "registered_at", nullable = false)
    val registeredAt: Instant = Instant.now(),

    @Column(name = "last_seen_at")
    var lastSeenAt: Instant? = null
)
