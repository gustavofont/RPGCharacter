package com.RPG.RPGCharacher.user;

import com.RPG.RPGCharacher.user.dto.*;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO createUser(CreateUserDTO userDTO) {
        if(userRepository.existsByEmail(userDTO.getEmail())) {
            throw new RuntimeException("User already exists");
        }

        UserEntity user = new UserEntity(userDTO.getName(), userDTO.getEmail(), userDTO.getPassword());
        userRepository.save(user);

        UserEntity savedUser = userRepository.save(user);

        return new UserDTO(savedUser.getId(), savedUser.getName(), savedUser.getEmail());
    }

    public List<UserDTO> getAll() {
        return userRepository.findAll().stream().map(user -> new UserDTO(user.getId(), user.getName(), user.getEmail())).toList();
    }
}
