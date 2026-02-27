package com.RPG.RPGCharacher.user;

import com.RPG.RPGCharacher.exception.ResourceNotFoundException;
import com.RPG.RPGCharacher.user.dto.*;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService  implements UserServiceInterface{
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDTO findUserById(Long id) {
        UserEntity user = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found"));
        return new UserDTO(user.getId(), user.getName(), user.getEmail());
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(user -> new UserDTO(user.getId(), user.getName(), user.getEmail())).toList();
    }
}
