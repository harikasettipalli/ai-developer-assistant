package com.harika.developerassistant.user;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserRepository userRepository;

    public AdminUserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Check whether the logged-in user is Admin
    private User getAdmin(HttpSession session) {

        Object userId = session.getAttribute("userId");

        if (userId == null) {
            return null;
        }

        User user = userRepository
                .findById(Long.valueOf(userId.toString()))
                .orElse(null);

        if (user == null || !"ADMIN".equals(user.getRole())) {
            return null;
        }

        return user;
    }

    // Safe user response (never expose password)
    private Map<String, Object> userDetails(User user) {

        Map<String, Object> details = new LinkedHashMap<>();

        details.put("id", user.getId());
        details.put("name", user.getName());
        details.put("email", user.getEmail());
        details.put("role", user.getRole());

        return details;
    }

    // 1. Get all registered users
    @GetMapping
    public ResponseEntity<?> getAllUsers(HttpSession session) {

        User admin = getAdmin(session);

        if (admin == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Admin access required."));
        }

        List<Map<String, Object>> users = new ArrayList<>();

        for (User user : userRepository.findAll()) {
            users.add(userDetails(user));
        }

        return ResponseEntity.ok(users);
    }

    // 2. Change a user's role
    @PatchMapping("/{id}/role")
    public ResponseEntity<?> updateUserRole(
            @PathVariable Long id,
            @RequestBody Map<String, String> data,
            HttpSession session) {

        User admin = getAdmin(session);

        if (admin == null) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Admin access required."));
        }

        // Prevent Admin from changing their own role
        if (admin.getId().equals(id)) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message",
                            "You cannot change your own role."));
        }

        User targetUser = userRepository.findById(id).orElse(null);

        if (targetUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "User not found."));
        }

        String newRole = data.getOrDefault("role", "")
                .trim().toUpperCase();

        if (!newRole.equals("ADMIN") && !newRole.equals("STUDENT")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message",
                            "Role must be ADMIN or STUDENT."));
        }

        // Prevent removal of the last Admin
        if ("ADMIN".equals(targetUser.getRole())
                && "STUDENT".equals(newRole)) {

            long adminCount = userRepository.findAll()
                    .stream()
                    .filter(user -> "ADMIN".equals(user.getRole()))
                    .count();

            if (adminCount <= 1) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message",
                                "At least one Admin must remain."));
            }
        }

        targetUser.setRole(newRole);
        userRepository.save(targetUser);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "User role updated successfully.",
                "user", userDetails(targetUser)
        ));
    }
}