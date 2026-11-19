package com.ollo.api.exception;
/**
 * Excepción para peticiones no válidas por una regla de negocio.
 *
 * El {@code @RestControllerAdvice} la traduce a una respuesta 400 con el
 * mensaje de la excepción (por ejemplo, unos límites de alarma fuera de orden
 * o un rango de fechas inválido).
 */
public class InvalidRequestException extends RuntimeException{
    /**
     * @param message descripción del motivo por el que la petición no es válida.
     */
    public InvalidRequestException(String message){
        super(message);
    }

}
