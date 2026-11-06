package com.ollo.api.repository;

import java.util.Optional;

import com.ollo.api.model.AppUser;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser,Integer> {
 Optional<AppUser> findByUserName(String username);

}
