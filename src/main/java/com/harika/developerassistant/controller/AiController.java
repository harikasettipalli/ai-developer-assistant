package com.harika.developerassistant.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.harika.developerassistant.service.AiAssistantService;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiAssistantService service;

    public AiController(AiAssistantService service) {
        this.service = service;
    }

    @PostMapping("/ask")
    public Map<String, String> askQuestion(
            @RequestBody Map<String, String> request) {

        String topic = request.getOrDefault("topic", "General");
        String question = request.getOrDefault("question", "");

        if (question.isBlank()) {
            throw new IllegalArgumentException(
                    "Please enter a question.");
        }

        String answer = service.generateAnswer(topic, question);

        return Map.of("answer", answer);
    }
}