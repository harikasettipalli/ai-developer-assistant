package com.harika.developerassistant.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.harika.developerassistant.entity.UserBookmark;

public interface UserBookmarkRepository
        extends JpaRepository<UserBookmark, Long> {

    boolean existsByUserIdAndQuestionId(Long userId, Long questionId);

    List<UserBookmark> findByUserId(Long userId);

    long countByUserId(Long userId);

    void deleteByUserIdAndQuestionId(Long userId, Long questionId);

    void deleteByQuestionId(Long questionId);
}