package com.praharsh.fleetmanager.exception

class ConfigProfileNotFoundException(profileId: String) : RuntimeException("Config profile not found: $profileId")
