package com.ollo.api.service;

import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
import com.ollo.api.exception.InvalidRequestException;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.EventType;
import com.ollo.api.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
 private final AppUserRepository appUserRepository;
 private final PasswordEncoder passwordEncoder;
private final EventLogService eventLogService;

    public UserServiceImpl(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder, EventLogService eventLogService) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.eventLogService = eventLogService;
    }

    @Override
    public CreateUserResponseDto createUser(CreateUserRequestDto createUserRequestDto, String actorUsername) {

        if (appUserRepository.findByUserName(createUserRequestDto.getUserName()).isPresent()) {
            throw new InvalidRequestException("Username already exists");
        }

        String passwordHash = passwordEncoder.encode(createUserRequestDto.getPassword());

        AppUser appUser = new AppUser(createUserRequestDto.getUserName(), passwordHash,
                createUserRequestDto.getFullName(), createUserRequestDto.getRole());

        AppUser savedUser = appUserRepository.save(appUser);

        AppUser creator = appUserRepository.findByUserName(actorUsername).orElse(null);
        eventLogService.log(EventType.USER_CREATED,
                "Creó el usuario " + savedUser.getUserName() + " (" + savedUser.getRole() + ")",
                creator, null);

        return new CreateUserResponseDto(savedUser.getUserName(), savedUser.getFullName(), savedUser.getRole());
    }
}
