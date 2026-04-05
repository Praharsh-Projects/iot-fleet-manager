package com.praharsh.fleetmanager.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant
import java.util.UUID

@Entity
@Table(name = "config_profiles")
data class ConfigProfile(
    @Id
    val id: UUID = UUID.randomUUID(),

    @Column(nullable = false, length = 100)
    var name: String,

    @Column(columnDefinition = "TEXT")
    var description: String? = null,

    @Column(name = "settings_json", nullable = false, columnDefinition = "TEXT")
    var settingsJson: String = "{}",

    @Column(name = "created_at", nullable = false)
    val createdAt: Instant = Instant.now()
)
