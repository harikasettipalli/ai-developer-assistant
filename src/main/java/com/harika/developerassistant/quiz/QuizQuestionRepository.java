package com.harika.developerassistant.quiz;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizQuestionRepository
        extends JpaRepository<QuizQuestion, Long> {

    List<QuizQuestion> findByTopicIgnoreCaseAndDifficultyIgnoreCase(
            String topic, String difficulty);
    
    boolean existsByTopicIgnoreCaseAndDifficultyIgnoreCaseAndQuestionIgnoreCase(
            String topic,
            String difficulty,
            String question
    );
}