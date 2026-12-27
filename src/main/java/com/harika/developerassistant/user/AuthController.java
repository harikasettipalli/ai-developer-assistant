package com.harika.developerassistant.user;

import java.util.Map;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;
    private final UserRepository repository;

    public AuthController(AuthService service, UserRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping("/register")
    public Map<String, String> register(@RequestBody User user) {
        return Map.of("message", service.register(user));
    }

    @PostMapping("/login")
    public Map<String, Object> login(
            @RequestBody Map<String, String> data,
            HttpSession session) {

        User user = service.login(
                data.getOrDefault("email", ""),
                data.getOrDefault("password", "")
        );

        if (user == null) {
            return Map.of(
                    "success", false,
                    "message", "Invalid email or password"
            );
        }

        session.setAttribute("userId", user.getId());

        return Map.of(
                "success", true,
                "message", "Login successful",
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );
    }

    @PostMapping("/logout")
    public Map<String, String> logout(HttpSession session) {
        session.invalidate();

        return Map.of("message", "Logged out successfully");
    }

    @GetMapping("/me")
    public Map<String, Object> currentUser(HttpSession session) {

        Object userId = session.getAttribute("userId");

        if (userId == null) {
            return Map.of("loggedIn", false);
        }

        User user = repository.findById(Long.valueOf(userId.toString()))
                .orElse(null);

        if (user == null) {
            session.invalidate();
            return Map.of("loggedIn", false);
        }

        return Map.of(
                "loggedIn", true,
                "userId", user.getId(),
                "name", user.getName(),
                "email", user.getEmail(),
                "role", user.getRole()
        );
    }
}