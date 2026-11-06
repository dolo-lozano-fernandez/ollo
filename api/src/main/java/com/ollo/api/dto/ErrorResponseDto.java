package com.ollo.api.dto;

import java.time.LocalDateTime;

/**
 * Cuerpo estándar de las respuestas de error de la API. Agrupa el
 * tipo de error, el mensaje, el código HTTP y el momento en el que
 * se generó.
 */
public class ErrorResponseDto {

   private  LocalDateTime timestamp;
   private  int status;
   private  String error;
   private  String message;

    public ErrorResponseDto(String error, String message, int status, LocalDateTime timestamp) {
        this.error = error;
        this.message = message;
        this.status = status;
        this.timestamp = timestamp;
    }

    public LocalDateTime getTimestamp() {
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
