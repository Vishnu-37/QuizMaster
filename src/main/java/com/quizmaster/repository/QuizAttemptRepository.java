package com.quizmaster.repository;

import com.quizmaster.entity.QuizAttempt;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizAttemptRepository extends JpaRepository<QuizAttempt, Long> {

    // Get all quiz attempts of a particular student
    List<QuizAttempt> findByUser_IdOrderByAttemptDateDesc(Long userId);

    // Get attempts of a student for a particular programming language
    List<QuizAttempt> findByUser_IdAndCategoryOrderByAttemptDateDesc(
            Long userId, String category);

    // Get attempts for a particular round
    List<QuizAttempt> findByUser_IdAndCategoryAndRoundNumberOrderByAttemptDateDesc(
            Long userId, String category, int roundNumber);

}