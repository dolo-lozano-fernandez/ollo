package com.ollo.api.service;

import com.ollo.api.dto.LoginRequestDto;
import com.ollo.api.dto.LoginResponseDto;
import com.ollo.api.dto.UserResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto loginRequestDto);
    UserResponseDto getCurrentUser(String username);
}
