package com.praharsh.fleetmanager.exception

class DeviceNotFoundException(deviceId: String) : RuntimeException("Device not found: $deviceId")
