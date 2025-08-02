package com.example.leaveplanner.service;

import com.example.leaveplanner.model.User;
import com.example.leaveplanner.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User getProfile(String name) {
        return userRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public String changePassword(String name, String oldPassword, String newPassword) {
        User user = userRepository.findByName(name)
                .orElseThrow(() -> new RuntimeException("User not found"));
        if (!user.getPassword().equals(oldPassword)) {
            throw new RuntimeException("Old password incorrect");
        }
        user.setPassword(newPassword); // TODO: hash in production
        userRepository.save(user);
        return "Password changed successfully";
    }
}