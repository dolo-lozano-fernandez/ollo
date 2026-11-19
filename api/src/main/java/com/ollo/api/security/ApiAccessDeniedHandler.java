package com.ollo.api.security;

import com.ollo.api.dto.ErrorResponseDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.Instant;
/**
 * Devuelve un 403 con el formato de error común de la API.
 *
 * Spring Security corta los accesos sin permiso (por rol) antes de llegar al
 * {@code @RestControllerAdvice}, así que este handler escribe él mismo la
 * respuesta 403 como {@link ErrorResponseDto}, para que todos los errores
 * salgan con el mismo formato JSON.
 */
@Component
public class ApiAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper;

    public ApiAccessDeniedHandler(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }
    /**
     * Escribe la respuesta 403 en formato JSON cuando un usuario autenticado
     * intenta una acción para la que no tiene permiso.
     *
     * @param request               petición que provocó el acceso denegado.
     * @param response              respuesta donde se escribe el error 403.
     * @param accessDeniedException excepción de acceso denegado de Spring Security.
     * @throws IOException si falla la escritura de la respuesta.
     */
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException, ServletException {

        response.setStatus(HttpStatus.FORBIDDEN.value());
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ErrorResponseDto error = new ErrorResponseDto(
                "Forbidden",
                "You do not have permission to perform this action",
                HttpStatus.FORBIDDEN.value(),
                Instant.now());

        response.getWriter().write(objectMapper.writeValueAsString(error));

    }
}
