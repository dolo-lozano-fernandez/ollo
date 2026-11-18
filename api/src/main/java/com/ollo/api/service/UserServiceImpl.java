package com.ollo.api.service;

import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
import com.ollo.api.exception.InvalidRequestException;
import com.ollo.api.model.AppUser;
import com.ollo.api.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService{
 private final AppUserRepository appUserRepository;
 private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public CreateUserResponseDto createUser(CreateUserRequestDto createUserRequestDto) {

        if(appUserRepository.findByUserName(createUserRequestDto.getUserName()).isPresent()){
            throw  new InvalidRequestException("Username already exists");
        }


      String passwordHash = passwordEncoder.encode(createUserRequestDto.getPassword());

        AppUser appUser = new AppUser(createUserRequestDto.getUserName(),passwordHash, createUserRequestDto.getFullName(),createUserRequestDto.getRole());

        AppUser savedUser=  appUserRepository.save(appUser);

        CreateUserResponseDto createUserResponseDto = new CreateUserResponseDto(savedUser.getUserName(),savedUser.getFullName(),savedUser.getRole());
        return createUserResponseDto;
    }
}
