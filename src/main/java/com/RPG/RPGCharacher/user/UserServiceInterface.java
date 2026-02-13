package com.RPG.RPGCharacher.user;

import java.util.List;

import com.RPG.RPGCharacher.user.dto.UserDTO;

public interface UserServiceInterface {
    UserDTO findUserById(Long id);

    List<UserDTO> getAllUsers();
}
