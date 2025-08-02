package com.example.leaveplanner.controller;

import com.example.leaveplanner.model.User;
import com.example.leaveplanner.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/profile")
    public User getProfile(@RequestParam String name) {
        return userService.getProfile(name);
    }

    @PostMapping("/change-password")
    public Map<String, String> changePassword(@RequestBody Map<String, String> body) {
        return Map.of("message", userService.changePassword(
                body.get("name"),
                body.get("oldPassword"),
                body.get("newPassword")
        ));
    }
}
