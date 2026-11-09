package com.ollo.api.dto;

import java.time.Instant;


/**
 * Cuerpo estándar de las respuestas de error de la API. Agrupa el tipo de
 * error, el mensaje, el código HTTP y el momento en el que se generó.
 */
public class ErrorResponseDto {

    private final Instant timestamp;
    private final int status;
    private final String error;
    private final String message;

    public ErrorResponseDto(String error, String message, int status, Instant timestamp) {
        this.error = error;
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

}
