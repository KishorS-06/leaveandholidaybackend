package com.example.leaveplanner.controller;

import com.example.leaveplanner.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody Map<String, String> body) {
        String message = authService.register(
                body.get("name"),
                body.get("password"),
                body.get("email"),
                body.get("role")
        );
        return Map.of("message", message);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> body) {
        return authService.login(body.get("name"), body.get("password"));
    }
}