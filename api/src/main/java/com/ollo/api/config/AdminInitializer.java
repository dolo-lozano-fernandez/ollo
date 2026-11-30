package com.ollo.api.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.ollo.api.model.AppUser;
import com.ollo.api.model.UserRole;

import com.ollo.api.repository.AppUserRepository;

/**
 * Garantiza que exista el usuario administrador configurado para OLLO.
 * Permite disponer de un primer acceso en una instalación nueva,
 * desde el que gestionar el resto de usuarios.
 */
@Component
public class AdminInitializer {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final String adminUsername;
    private final String adminPassword;
    private static final Logger log = LoggerFactory.getLogger(AdminInitializer.class);
    /**
     * Crea el inicializador con las credenciales configuradas y las dependencias necesarias.
     *
     * @param adminPassword contraseña inicial del administrador, obtenida de la configuración
     * @param adminUsername nombre de usuario del administrador, obtenido de la configuración
     * @param appUserRepository repositorio para consultar y guardar usuarios
     * @param passwordEncoder codificador que genera el hash de la contraseña
     */
    public AdminInitializer(@Value("${ollo.admin.password}") String adminPassword, @Value("${ollo.admin.username}") String adminUsername, AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.adminPassword = adminPassword;
        this.adminUsername = adminUsername;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }
    /**
     * Crea el usuario administrador si todavía no existe.
     * Se ejecuta cuando la aplicación está lista, al recibir el evento
     * {@link ApplicationReadyEvent}.
     *
     * <p>El usuario nuevo se guarda con el rol {@link UserRole#ADMIN} y con el hash
     * de su contraseña, nunca con la contraseña en texto plano.
     *
     * <p>La comprobación se hace solo por nombre de usuario. Si ya existe, no se
     * modifica su contraseña, su rol ni ningún otro dato.
     */
    @EventListener(ApplicationReadyEvent.class)
    public void createAdminIfMissing() {

        if (appUserRepository.findByUserName(adminUsername).isPresent()) {
            log.info("Admin user '{}' already exists", adminUsername);
            return;
        }

        String passwordHash = passwordEncoder.encode(adminPassword);
        AppUser admin = new AppUser(adminUsername, passwordHash, "Administrador", UserRole.ADMIN);

        appUserRepository.save(admin);
        log.info("Admin user '{}' created", adminUsername);
    }
}
