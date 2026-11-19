package com.ollo.api.security;


import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ollo.api.model.AppUser;
import com.ollo.api.repository.AppUserRepository;
/**
 * Carga los usuarios de la base de datos para Spring Security.
 *
 * Spring Security usa esta clase durante el login para obtener el usuario,
 * su contraseña cifrada y su rol a partir del nombre de usuario.
 */
@Service
public class AppUserDetailsService implements UserDetailsService {

    private final AppUserRepository appUserRepository;

    public AppUserDetailsService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }
    /**
     * Busca un usuario por su nombre y lo adapta al modelo de Spring Security.
     *
     * @param username nombre del usuario a cargar.
     * @return los datos del usuario (contraseña cifrada, rol y si está activo) para Spring Security.
     * @throws UsernameNotFoundException si no existe ningún usuario con ese nombre.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = appUserRepository.findByUserName(username).orElse(null);

        if (appUser == null) {
            throw new UsernameNotFoundException("User not found " + username);
        }

        return User.withUsername(appUser.getUserName()).password(appUser.getPasswordHash()).roles(appUser.getRole().name()).disabled(!appUser.isActive()).build();
        
    }

}
