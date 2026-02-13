package com.RPG.RPGCharacher.user;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.RPG.RPGCharacher.user.dto.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.CREATED)
    public UserDTO getUserById(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }
}
