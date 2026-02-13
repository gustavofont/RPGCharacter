package com.RPG.RPGCharacher.auth;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.RPG.RPGCharacher.auth.dto.AuthRequest;
import com.RPG.RPGCharacher.auth.dto.AuthResponse;
import com.RPG.RPGCharacher.user.dto.CreateUserDTO;
import com.RPG.RPGCharacher.user.dto.UserDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthServiceInterface authService;

    AuthController(AuthServiceInterface authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest authRequest) {
        return authService.login(authRequest);
    }

    @PostMapping("/signup")
    public UserDTO signup(@RequestBody @Valid CreateUserDTO user) {
        UserDTO userDTO = authService.signup(user);
        return userDTO;
    }
}
