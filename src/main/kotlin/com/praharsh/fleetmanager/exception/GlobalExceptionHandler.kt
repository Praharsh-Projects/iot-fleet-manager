package com.praharsh.fleetmanager.exception

import com.praharsh.fleetmanager.dto.ApiError
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(DeviceNotFoundException::class, ConfigProfileNotFoundException::class)
    fun handleNotFound(ex: RuntimeException): ResponseEntity<ApiError> {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiError(message = ex.message ?: "Not found", code = "NOT_FOUND"))
    }

    @ExceptionHandler(InvalidStateTransitionException::class, IllegalArgumentException::class)
    fun handleBadRequest(ex: RuntimeException): ResponseEntity<ApiError> {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(ApiError(message = ex.message ?: "Bad request", code = "BAD_REQUEST"))
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ApiError> {
        val message = ex.bindingResult.fieldErrors.firstOrNull()?.defaultMessage ?: "Validation error"
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
            .body(ApiError(message = message, code = "VALIDATION_ERROR"))
    }
}
