package com.RPG.RPGCharacher.auth;

import com.RPG.RPGCharacher.auth.dto.AuthRequest;
import com.RPG.RPGCharacher.auth.dto.AuthResponse;
import com.RPG.RPGCharacher.user.dto.CreateUserDTO;
import com.RPG.RPGCharacher.user.dto.UserDTO;

public interface AuthServiceInterface {
    AuthResponse login(AuthRequest authRequest);

    UserDTO signup(CreateUserDTO user);
}
