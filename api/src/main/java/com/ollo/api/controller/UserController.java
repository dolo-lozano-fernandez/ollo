package com.ollo.api.controller;


import com.ollo.api.dto.CreateUserRequestDto;
import com.ollo.api.dto.CreateUserResponseDto;
import com.ollo.api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping()
    public ResponseEntity<CreateUserResponseDto> post(
            @Valid @RequestBody CreateUserRequestDto createUserRequestDto,
            Authentication authentication) {

        CreateUserResponseDto createUserResponseDto =
                userService.createUser(createUserRequestDto, authentication.getName());

        return ResponseEntity.status(201).body(createUserResponseDto);
    }
}
