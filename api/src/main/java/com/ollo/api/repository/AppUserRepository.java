package com.ollo.api.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ollo.api.model.AppUser;

/** Repositorio JPA de {@link AppUser}. */
@Repository
public interface AppUserRepository extends JpaRepository<AppUser,Integer> {

        /**
     * Busca un usuario por su nombre de inicio de sesión.
     *
     * @param username nombre de inicio de sesión.
     * @return el usuario o vacío si no existe.
     */
 Optional<AppUser> findByUserName(String username);


}
