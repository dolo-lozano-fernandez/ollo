package com.ollo.api.dto;

import java.time.LocalDateTime;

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
