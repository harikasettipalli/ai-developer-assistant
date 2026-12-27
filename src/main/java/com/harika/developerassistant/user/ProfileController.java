package com.harika.developerassistant.user;

import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {

    private final UserRepository userRepository;

    public ProfileController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public Map<String, Object> getProfile(HttpSession session) {

        Object userId = session.getAttribute("userId");

        if (userId == null) {
            throw new RuntimeException("Please login first");
        }

        User user = userRepository.findById(
                Long.valueOf(userId.toString())
        ).orElseThrow(() -> new RuntimeException("User not found"));

        return Map.of(
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );
    }

    @PutMapping
    public Map<String, Object> updateProfile(
            @RequestBody Map<String, String> data,
            HttpSession session) {

        Object userId = session.getAttribute("userId");

        if (userId == null) {
            throw new RuntimeException("Please login first");
        }

        User user = userRepository.findById(
                Long.valueOf(userId.toString())
        ).orElseThrow(() -> new RuntimeException("User not found"));

        String name = data.getOrDefault("name", "").trim();
        String email = data.getOrDefault("email", "").trim()
                .toLowerCase();

        if (name.isEmpty() || email.isEmpty()) {
            throw new RuntimeException("Name and email are required");
        }

        User existingUser = userRepository.findByEmail(email)
                .orElse(null);

        if (existingUser != null
                && !existingUser.getId().equals(user.getId())) {
            throw new RuntimeException("Email already registered");
        }

        user.setName(name);
        user.setEmail(email);

        userRepository.save(user);

        return Map.of(
                "success", true,
                "message", "Profile updated successfully",
                "id", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );
    }
}