package com.harika.developerassistant.user;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository repository;

    private final BCryptPasswordEncoder encoder =
            new BCryptPasswordEncoder();

    public AuthService(UserRepository repository) {
        this.repository = repository;
    }

    public String register(User user) {

        if (user.getName() == null || user.getName().isBlank()
                || user.getEmail() == null || user.getEmail().isBlank()
                || user.getPassword() == null
                || user.getPassword().length() < 8) {

            return "Enter valid details. Password must contain at least 8 characters.";
        }

        String email = user.getEmail().trim().toLowerCase();

        if (repository.existsByEmail(email)) {
            return "Email already registered";
        }

        user.setEmail(email);

        // Every public registration receives STUDENT role.
        // Never accept ADMIN from the registration request.
        user.setRole("STUDENT");

        // Encrypt password before saving.
        user.setPassword(encoder.encode(user.getPassword()));

        repository.save(user);

        return "Registration successful";
    }

    public User login(String email, String password) {

        if (email == null || password == null) {
            return null;
        }

        User user = repository.findByEmail(
                email.trim().toLowerCase()
        ).orElse(null);

        if (user != null &&
                encoder.matches(password, user.getPassword())) {

            return user;
        }

        return null;
    }
}