package com.RPG.RPGCharacher.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.RPG.RPGCharacher.utils.Response;

@RestController
public class WelcomeController {
    
    @GetMapping("/welcome")
    public Response welcome() {
        return Response.success(200, "Welcome to the RPG Characher Builder!", null);
    }
}
