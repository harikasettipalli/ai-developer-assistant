package com.harika.developerassistant.quiz;

import java.util.*;
import java.util.stream.Collectors;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.harika.developerassistant.service.QuizService;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizQuestionRepository repository;
    private final QuizService quizService;

    public QuizController(
            QuizQuestionRepository repository,
            QuizService quizService) {

        this.repository = repository;
        this.quizService = quizService;
    }

    @GetMapping("/start")
    public Object startQuiz(
            @RequestParam String topic,
            @RequestParam(defaultValue = "Easy") String difficulty,
            @RequestParam(defaultValue = "5") int count) {

        if (!List.of("Easy", "Medium", "Hard")
                .contains(difficulty)) {
            return Map.of("message", "Invalid difficulty");
        }

        if (count < 1 || count > 50) {
            return Map.of(
                    "message",
                    "Question count must be between 1 and 50"
            );
        }

        List<QuizQuestion> questions =
                repository.findByTopicIgnoreCaseAndDifficultyIgnoreCase(
                        topic, difficulty);

        Collections.shuffle(questions);

        List<Map<String, Object>> result = questions.stream()
                .limit(count)
                .map(q -> {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("id", q.getId());
                    item.put("question", q.getQuestion());
                    item.put("optionA", q.getOptionA());
                    item.put("optionB", q.getOptionB());
                    item.put("optionC", q.getOptionC());
                    item.put("optionD", q.getOptionD());
                    return item;
                })
                .collect(Collectors.toList());

        return Map.of(
                "topic", topic,
                "difficulty", difficulty,
                "totalQuestions", result.size(),
                "timeLimitSeconds", result.size() * 60,
                "questions", result
        );
    }

    @PostMapping("/submit")
    public ResponseEntity<?> submitQuiz(
            @RequestBody Map<String, Object> data,
            HttpSession session) {

        Object sessionUserId = session.getAttribute("userId");

        if (sessionUserId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of(
                            "message",
                            "Please login before submitting a quiz"
                    ));
        }

        Long userId = Long.valueOf(sessionUserId.toString());

        String topic = String.valueOf(data.get("topic"));
        Object rawAnswers = data.get("answers");

        if (!(rawAnswers instanceof List<?> answers)
                || answers.isEmpty()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "No answers submitted"));
        }

        int score = 0;
        List<Map<String, Object>> review = new ArrayList<>();

        for (Object item : answers) {

            if (!(item instanceof Map<?, ?> answer)) {
                continue;
            }

            Long id = Long.valueOf(
                    String.valueOf(answer.get("questionId"))
            );

            String selected = String.valueOf(
                    answer.get("selectedAnswer")
            );

            QuizQuestion q = repository.findById(id).orElse(null);

            if (q == null || !q.getTopic().equalsIgnoreCase(topic)) {
                continue;
            }

            boolean correct = q.getCorrectAnswer()
                    .equalsIgnoreCase(selected);

            if (correct) {
                score++;
            }

            Map<String, Object> itemReview = new LinkedHashMap<>();
            itemReview.put("question", q.getQuestion());
            itemReview.put("selectedAnswer", selected);
            itemReview.put("correctAnswer", q.getCorrectAnswer());
            itemReview.put("correct", correct);
            itemReview.put("explanation", q.getExplanation());

            review.add(itemReview);
        }

        int total = review.size();

        if (total == 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "No valid answers found"));
        }

        quizService.saveAttempt(topic, score, total, userId);

        return ResponseEntity.ok(Map.of(
                "score", score,
                "totalQuestions", total,
                "percentage", (score * 100.0) / total,
                "review", review
        ));
    }

    @GetMapping("/attempts")
    public ResponseEntity<?> attempts(HttpSession session) {

        Object sessionUserId = session.getAttribute("userId");

        if (sessionUserId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Please login first."));
        }

        Long userId = Long.valueOf(sessionUserId.toString());

        return ResponseEntity.ok(
                quizService.getAllAttempts(userId)
        );
    }
}