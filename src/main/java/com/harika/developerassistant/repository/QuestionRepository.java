package com.harika.developerassistant.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harika.developerassistant.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}