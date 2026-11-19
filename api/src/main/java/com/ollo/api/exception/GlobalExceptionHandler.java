package com.ollo.api.exception;

import com.ollo.api.dto.ErrorResponseDto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.stream.Collectors;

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
    /**
     * Convierte un fallo de autenticación en una respuesta 401.
     *
     * @param ex excepción de autenticación lanzada por Spring Security.
     * @return respuesta 401 con un mensaje genérico de credenciales inválidas.
     */
    @ExceptionHandler(AuthenticationException.class)
     public ResponseEntity<ErrorResponseDto> handleAuthentication(AuthenticationException ex) {
        ErrorResponseDto error = new ErrorResponseDto("Unauthorized", "Invalid username or password", HttpStatus.UNAUTHORIZED.value(), Instant.now());
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }
    /**
     * Convierte un error de validación de la petición en una respuesta 400.
     *
     * @param ex excepción de validación con los campos que incumplen las restricciones.
     * @return respuesta 400 con la lista de campos inválidos.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidtionError(MethodArgumentNotValidException ex){
        String fields = ex.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getField).distinct()
                .collect(Collectors.joining(", "));

        ErrorResponseDto error = new ErrorResponseDto(
                "Bad Request",
                "Invalid fields: " + fields,
                HttpStatus.BAD_REQUEST.value(),
                Instant.now());

        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * Convierte una petición no válida (regla de negocio) en una respuesta 400.
     *
     * @param ex excepción con el mensaje que explica por qué la petición no es válida.
     * @return respuesta 400 con ese mensaje.
     */
    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ErrorResponseDto> handleInvalidRequest(InvalidRequestException ex){
        ErrorResponseDto error = new ErrorResponseDto("Bad Request", ex.getMessage(), HttpStatus.BAD_REQUEST.value(), Instant.now());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

}