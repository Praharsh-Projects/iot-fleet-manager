package com.praharsh.fleetmanager.repository

import com.praharsh.fleetmanager.model.ConfigProfile
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ConfigProfileRepository : JpaRepository<ConfigProfile, UUID>
