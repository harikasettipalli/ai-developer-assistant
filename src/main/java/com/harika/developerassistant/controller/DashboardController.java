package com.harika.developerassistant.controller;

import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.harika.developerassistant.service.QuestionService;
import com.harika.developerassistant.service.QuizService;
import com.harika.developerassistant.user.User;
import com.harika.developerassistant.user.UserRepository;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final QuestionService questionService;
    private final QuizService quizService;
    private final UserRepository userRepository;

    public DashboardController(
            QuestionService questionService,
            QuizService quizService,
            UserRepository userRepository) {

        this.questionService = questionService;
        this.quizService = quizService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public ResponseEntity<?> getDashboard(HttpSession session) {

        Object sessionUserId = session.getAttribute("userId");

        if (sessionUserId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        Long userId = Long.valueOf(sessionUserId.toString());

        User user = userRepository.findById(userId).orElse(null);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login again."));
        }

        return ResponseEntity.ok(Map.of(
                "totalQuestions",
                questionService.countQuestions(),

                "bookmarkedQuestions",
                questionService.countBookmarks(userId),

                "totalQuizAttempts",
                quizService.countAttempts(userId),

                "averageQuizPercentage",
                Math.round(quizService.getAveragePercentage(userId) * 100.0)
                        / 100.0,

                "bestQuizPercentage",
                Math.round(quizService.getBestPercentage(userId) * 100.0)
                        / 100.0
        ));
    }
}