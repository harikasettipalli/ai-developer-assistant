package com.harika.developerassistant.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.harika.developerassistant.entity.Question;
import com.harika.developerassistant.entity.UserBookmark;
import com.harika.developerassistant.repository.QuestionRepository;
import com.harika.developerassistant.repository.UserBookmarkRepository;

@Service
public class QuestionService {

    private final QuestionRepository repository;
    private final UserBookmarkRepository bookmarkRepository;

    public QuestionService(
            QuestionRepository repository,
            UserBookmarkRepository bookmarkRepository) {

        this.repository = repository;
        this.bookmarkRepository = bookmarkRepository;
    }

    public Question saveQuestion(Question question) {
        return repository.save(question);
    }

    // Get questions with the current user's bookmark status
    public List<Question> getAllQuestions(Long userId) {

        List<Question> questions = repository.findAll();

        Set<Long> bookmarkedIds = bookmarkRepository
                .findByUserId(userId)
                .stream()
                .map(UserBookmark::getQuestionId)
                .collect(Collectors.toSet());

        questions.forEach(question ->
                question.setBookmarked(
                        bookmarkedIds.contains(question.getId())
                )
        );

        return questions;
    }

    // Search questions with the current user's bookmark status
    public List<Question> searchQuestions(
            String search, String topic, Long userId) {

        return getAllQuestions(userId).stream()
                .filter(q -> topic == null || topic.isBlank()
                        || q.getTopic().equalsIgnoreCase(topic))
                .filter(q -> search == null || search.isBlank()
                        || q.getQuestion().toLowerCase()
                                .contains(search.toLowerCase())
                        || q.getAnswer().toLowerCase()
                                .contains(search.toLowerCase()))
                .toList();
    }

    public Question getQuestionById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Question updateQuestion(Long id, Question updated) {

        Question existing = getQuestionById(id);

        if (existing == null) {
            return null;
        }

        existing.setTopic(updated.getTopic());
        existing.setQuestion(updated.getQuestion());
        existing.setAnswer(updated.getAnswer());

        return repository.save(existing);
    }

    @Transactional
    public void deleteQuestion(Long id) {
        bookmarkRepository.deleteByQuestionId(id);
        repository.deleteById(id);
    }

    // Toggle bookmark for one particular user
    @Transactional
    public Question toggleBookmark(Long questionId, Long userId) {

        Question question = getQuestionById(questionId);

        if (question == null) {
            return null;
        }

        boolean alreadyBookmarked =
                bookmarkRepository.existsByUserIdAndQuestionId(
                        userId, questionId
                );

        if (alreadyBookmarked) {
            bookmarkRepository.deleteByUserIdAndQuestionId(
                    userId, questionId
            );
            question.setBookmarked(false);
        } else {
            bookmarkRepository.save(
                    new UserBookmark(userId, questionId)
            );
            question.setBookmarked(true);
        }

        return question;
    }

    public long countQuestions() {
        return repository.count();
    }

    public long countBookmarks(Long userId) {
        return bookmarkRepository.countByUserId(userId);
    }
}