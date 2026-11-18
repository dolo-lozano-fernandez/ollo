package com.ollo.api.service;

import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
import org.springframework.security.core.Authentication;

public interface UserService {
    CreateUserResponseDto createUser(CreateUserRequestDto createUserRequestDto, String actorUsername);
}