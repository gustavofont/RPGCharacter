package com.RPG.RPGCharacher.auth.dto;

public record AuthRequest(String email, String password) {
    public String getEmail() {
        return this.email;
    }

    public String getPassword() {
        return this.password;
    }
}

