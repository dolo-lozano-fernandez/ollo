package com.ollo.api.security;


import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ollo.api.model.AppUser;
import com.ollo.api.repository.AppUserRepository;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final AppUserRepository appUserRepository;

    public AppUserDetailsService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = appUserRepository.findByUserName(username).orElse(null);

        if (appUser == null) {
            throw new UsernameNotFoundException("User not found " + username);
        }

        return User.withUsername(appUser.getUserName()).password(appUser.getPasswordHash()).roles(appUser.getRole().name()).disabled(!appUser.isActive()).build();
        
    }

}
