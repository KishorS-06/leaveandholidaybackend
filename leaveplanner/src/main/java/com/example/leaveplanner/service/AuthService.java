package com.example.leaveplanner.service;

import com.example.leaveplanner.model.User;
import com.example.leaveplanner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public String register(String name, String password, String email, String role) {
        if (userRepository.findByName(name).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setName(name);
        user.setPassword(password);
        user.setEmail(email);
        user.setRole(role != null ? role : "Employee");
        user.setJoined(LocalDate.now());
        userRepository.save(user);

        return "User registered successfully";
    }

    public Map<String, Object> login(String name, String password) {
        if (name == null || password == null) {
            throw new RuntimeException("Missing credentials");
        }

        User user = userRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        Map<String, Object> result = new HashMap<>();
        result.put("name", user.getName());
        result.put("email", user.getEmail());
        result.put("role", user.getRole());
        result.put("joined", user.getJoined());
        return result;
    }
}