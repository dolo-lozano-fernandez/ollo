package com.ollo.api.service;

import com.ollo.api.model.EventType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.ollo.api.dto.LoginRequestDto;
import com.ollo.api.dto.LoginResponseDto;
import com.ollo.api.dto.UserResponseDto;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.mapper.UserMapper;
import com.ollo.api.model.AppUser;
import com.ollo.api.repository.AppUserRepository;
import com.ollo.api.security.TokenService;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final AppUserRepository appUserRepository;
    private final UserMapper userMapper;
    private final EventLogService eventLogService;


    public AuthServiceImpl(AuthenticationManager authenticationManager, TokenService tokenService, AppUserRepository appUserRepository, UserMapper userMapper, EventLogService eventLogService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
        this.appUserRepository = appUserRepository;
        this.userMapper = userMapper;
        this.eventLogService = eventLogService;
    }

    @Override
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authRequest = UsernamePasswordAuthenticationToken
                .unauthenticated(loginRequestDto.getUsername(), loginRequestDto.getPassword());

        Authentication authentication = authenticationManager.authenticate(authRequest);


        AppUser user = appUserRepository.findByUserName(authentication.getName()).orElseThrow();

        eventLogService.log(EventType.USER_LOGIN, "Inicio de sesion", user,null);

        String token = tokenService.generateToken(authentication);

        return new LoginResponseDto(token);
    }


    @Override
    public UserResponseDto getCurrentUser(String username) {

        AppUser user = appUserRepository.findByUserName(username).orElse(null);

        if (user == null) {
            throw new ResourceNotFoundException("User not found " + username);

        }

        return userMapper.toResponseDto(user);
    }
}
