package com.harika.developerassistant.controller;

import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.harika.developerassistant.entity.Question;
import com.harika.developerassistant.service.QuestionService;
import com.harika.developerassistant.user.User;
import com.harika.developerassistant.user.UserRepository;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    private final QuestionService service;
    private final UserRepository userRepository;

    public QuestionController(
            QuestionService service,
            UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    private User getLoggedInUser(HttpSession session) {

        Object userId = session.getAttribute("userId");

        if (userId == null) {
            return null;
        }

        return userRepository.findById(
                Long.valueOf(userId.toString())
        ).orElse(null);
    }

    private boolean isAdmin(HttpSession session) {

        User user = getLoggedInUser(session);

        return user != null
                && "ADMIN".equalsIgnoreCase(user.getRole());
    }

    @PostMapping
    public ResponseEntity<?> addQuestion(
            @RequestBody Question question,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message",
                            "Only Admin can add questions."));
        }

        return ResponseEntity.ok(service.saveQuestion(question));
    }

    @GetMapping
    public ResponseEntity<?> getQuestions(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String topic,
            HttpSession session) {

        User user = getLoggedInUser(session);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        List<Question> questions =
                service.searchQuestions(search, topic, user.getId());

        return ResponseEntity.ok(questions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getQuestion(
            @PathVariable Long id,
            HttpSession session) {

        User user = getLoggedInUser(session);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        Question question = service.getAllQuestions(user.getId())
                .stream()
                .filter(q -> q.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (question == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(question);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateQuestion(
            @PathVariable Long id,
            @RequestBody Question question,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message",
                            "Only Admin can update questions."));
        }

        Question updated = service.updateQuestion(id, question);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteQuestion(
            @PathVariable Long id,
            HttpSession session) {

        if (!isAdmin(session)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message",
                            "Only Admin can delete questions."));
        }

        service.deleteQuestion(id);

        return ResponseEntity.ok(
                Map.of("message", "Question deleted successfully!")
        );
    }

    @PatchMapping("/{id}/bookmark")
    public ResponseEntity<?> toggleBookmark(
            @PathVariable Long id,
            HttpSession session) {

        User user = getLoggedInUser(session);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        Question question =
                service.toggleBookmark(id, user.getId());

        if (question == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(question);
    }
}