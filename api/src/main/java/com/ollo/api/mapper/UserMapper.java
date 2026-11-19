package com.ollo.api.mapper;

import org.springframework.stereotype.Component;

import com.ollo.api.dto.UserResponseDto;
import com.ollo.api.model.AppUser;
/**
 * Convierte entidades {@code AppUser} en su DTO de salida, sin la contraseña.
 */
@Component 
public class UserMapper {

    /**
     * Transforma un usuario en su DTO de salida.
     *
     * @param user usuario a convertir.
     * @return DTO con el usuario, el nombre y el rol (sin la contraseña).
     */
    public UserResponseDto toResponseDto(AppUser user){
        return new UserResponseDto(user.getUserName(),user.getFullName(),user.getRole());
    }
}
