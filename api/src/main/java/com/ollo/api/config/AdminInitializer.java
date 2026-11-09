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

@Component
public class AdminInitializer {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final String adminUsername;
    private final String adminPassword;
    private static final Logger log = LoggerFactory.getLogger(AdminInitializer.class);

    public AdminInitializer(@Value("${ollo.admin.password}") String adminPassword, @Value("${ollo.admin.username}") String adminUsername, AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.adminPassword = adminPassword;
        this.adminUsername = adminUsername;
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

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
