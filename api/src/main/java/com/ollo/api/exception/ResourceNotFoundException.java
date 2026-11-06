package com.ollo.api.exception;


/**
 * Excepción lanzada cuando no se encuentra un recurso (dispositivo,
 * sensor, usuario, alarma…) que la operación necesita. La captura el
 * {@link GlobalExceptionHandler} y se traduce a una respuesta HTTP 404.
 */
public class ResourceNotFoundException extends RuntimeException{
   public ResourceNotFoundException(String message){
    super(message);
   }

    
}
