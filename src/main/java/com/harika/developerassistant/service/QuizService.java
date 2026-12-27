package com.harika.developerassistant.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.harika.developerassistant.entity.QuizAttempt;
import com.harika.developerassistant.repository.QuizAttemptRepository;

@Service
public class QuizService {

    private final QuizAttemptRepository repository;

    public QuizService(QuizAttemptRepository repository) {
        this.repository = repository;
    }

    // Save attempt for a particular user
    public QuizAttempt saveAttempt(
            String topic,
            int score,
            int totalQuestions,
            Long userId) {

        QuizAttempt attempt =
                new QuizAttempt(topic, score, totalQuestions, userId);

        return repository.save(attempt);
    }

    // Get only the logged-in user's history
    public List<QuizAttempt> getAllAttempts(Long userId) {
        return repository.findByUserIdOrderByAttemptedAtDesc(userId);
    }

    // Count only the logged-in user's attempts
    public long countAttempts(Long userId) {
        return repository.countByUserId(userId);
    }

    // Calculate only the logged-in user's average
    public double getAveragePercentage(Long userId) {

        List<QuizAttempt> attempts = repository.findByUserId(userId);

        if (attempts.isEmpty()) {
            return 0;
        }

        return attempts.stream()
                .filter(a -> a.getTotalQuestions() > 0)
                .mapToDouble(a ->
                        (a.getScore() * 100.0) / a.getTotalQuestions())
                .average()
                .orElse(0);
    }

    // Calculate only the logged-in user's best score
    public double getBestPercentage(Long userId) {

        return repository.findByUserId(userId).stream()
                .filter(a -> a.getTotalQuestions() > 0)
                .mapToDouble(a ->
                        (a.getScore() * 100.0) / a.getTotalQuestions())
                .max()
                .orElse(0);
    }
}