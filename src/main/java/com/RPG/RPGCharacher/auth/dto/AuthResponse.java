package com.RPG.RPGCharacher.auth.dto;

public record AuthResponse(String token) {
    String getToken() {
        return this.token;
    }
}
