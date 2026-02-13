package com.RPG.RPGCharacher.auth;

import com.RPG.RPGCharacher.auth.dto.*;
import com.RPG.RPGCharacher.security.JWTService;
import com.RPG.RPGCharacher.user.UserEntity;
import com.RPG.RPGCharacher.user.UserRepository;
import com.RPG.RPGCharacher.user.dto.CreateUserDTO;
import com.RPG.RPGCharacher.user.dto.UserDTO;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements AuthServiceInterface {
    private final AuthenticationManager authenticationManager;
    private final JWTService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    AuthService(AuthenticationManager authenticationManager, JWTService jwtService, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse login(AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
        );
        String token = jwtService.generateToken((UserDetails) authentication.getPrincipal());
        return new AuthResponse(token);
    }

    public UserDTO signup(CreateUserDTO user) {
        if(userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("User already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        UserEntity userEntity = new UserEntity(user.getName(), user.getEmail(), user.getPassword());
        userRepository.save(userEntity);

        return new UserDTO(userEntity.getId(), userEntity.getName(), userEntity.getEmail());
    }
}
