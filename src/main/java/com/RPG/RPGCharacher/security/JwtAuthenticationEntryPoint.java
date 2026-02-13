package com.RPG.RPGCharacher.security;

import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException {
        String message = "Unauthorized";

        if (authException instanceof InsufficientAuthenticationException) {
            message = "Invalid Token";
        }

        else if (authException instanceof BadCredentialsException) {
            message = "Invalid credentials";
        }

        else if (authException instanceof UsernameNotFoundException) {
            message = "User not found";
        }

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");

        response.getWriter().write("""
            {
              "error": "UNAUTHORIZED",
              "message": "%s",
              "path": "%s"
            }
        """.formatted(message, request.getRequestURI()));
    }
}
