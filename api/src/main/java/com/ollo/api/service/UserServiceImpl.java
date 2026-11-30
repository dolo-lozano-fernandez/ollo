package com.ollo.api.service;

import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
import com.ollo.api.dto.UserResponseDto;
import com.ollo.api.exception.InvalidRequestException;
import com.ollo.api.exception.ResourceNotFoundException;
import com.ollo.api.mapper.UserMapper;
import com.ollo.api.model.AppUser;
import com.ollo.api.model.EventType;
import com.ollo.api.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class UserServiceImpl implements UserService{
 private final AppUserRepository appUserRepository;
 private final PasswordEncoder passwordEncoder;
private final EventLogService eventLogService;
    private final UserMapper userMapper;

    public UserServiceImpl(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder, EventLogService eventLogService, UserMapper userMapper) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.eventLogService = eventLogService;
        this.userMapper = userMapper;
    }
    @Transactional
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


    @Transactional
    @Override
    public UserResponseDto deactivateUser(String user, String admin) {
        AppUser userToDeactivate= appUserRepository.findByUserName(user).orElse(null);
        AppUser userAdmin= appUserRepository.findByUserName(admin).orElse(null);

        if(userToDeactivate == null){
            throw new ResourceNotFoundException("User not found: " + user);
        }
        if(userAdmin == null){
            throw new ResourceNotFoundException("Authenticated user not found");
        }

        if(Objects.equals(userToDeactivate.getId(), userAdmin.getId())){
            throw new InvalidRequestException("You cannot deactivate your own account");
        }

        if(!userToDeactivate.isActive()){
            throw new InvalidRequestException("User is already deactivated: "+userToDeactivate.getUserName());
        }


        userToDeactivate.setActive(false);

        appUserRepository.save(userToDeactivate);

        eventLogService.log(EventType.USER_DEACTIVATED,
                "Desactivó " + userToDeactivate.getUserName() + " (" + userToDeactivate.getRole() + ")",
                userAdmin, null);


        return userMapper.toResponseDto(userToDeactivate);

    }
}
