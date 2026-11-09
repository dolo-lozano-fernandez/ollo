package com.ollo.api.mapper;

import org.springframework.stereotype.Component;

import com.ollo.api.dto.UserResponseDto;
import com.ollo.api.model.AppUser;

@Component 
public class UserMapper {
    public UserResponseDto toResponseDto(AppUser user){
        return new UserResponseDto(user.getUserName(),user.getFullName(),user.getRole());
    }
}
