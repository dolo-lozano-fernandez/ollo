package com.ollo.api.exception;

import com.ollo.api.dto.ErrorResponseDto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

import org.springframework.security.core.AuthenticationException;


/**
 * Manejador global de excepciones de la API. Traduce las excepciones
 * conocidas a respuestas HTTP con el cuerpo {@link ErrorResponseDto},
 * para que el frontend reciba siempre el mismo formato de error.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {


        /**
     * Captura {@link ResourceNotFoundException} y la convierte en una
     * respuesta HTTP 404 con el formato estándar de error de la API.
     *
     * @param ex excepción lanzada por un servicio.
     * @return HTTP 404 con un {@link ErrorResponseDto} con los detalles.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleResourceNotFound(ResourceNotFoundException ex) {
        ErrorResponseDto error = new ErrorResponseDto("Not Found", ex.getMessage(), HttpStatus.NOT_FOUND.value(), Instant.now());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AuthenticationException.class)
     public ResponseEntity<ErrorResponseDto> handleAuthentication(AuthenticationException ex) {
        ErrorResponseDto error = new ErrorResponseDto("Unauthorized", "Invalid username or password", HttpStatus.UNAUTHORIZED.value(), Instant.now());
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }
}