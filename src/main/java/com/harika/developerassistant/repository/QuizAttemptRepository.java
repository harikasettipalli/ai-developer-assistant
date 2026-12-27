package com.harika.developerassistant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harika.developerassistant.entity.QuizAttempt;

public interface QuizAttemptRepository
        extends JpaRepository<QuizAttempt, Long> {

    List<QuizAttempt> findByUserIdOrderByAttemptedAtDesc(Long userId);

    List<QuizAttempt> findByUserId(Long userId);

    long countByUserId(Long userId);
}