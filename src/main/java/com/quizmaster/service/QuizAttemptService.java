package com.quizmaster.service;

import com.quizmaster.entity.QuizAttempt;
import com.quizmaster.entity.User;
import com.quizmaster.repository.QuizAttemptRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizAttemptService {

    private final QuizAttemptRepository quizAttemptRepository;

    private static final int TOTAL_ROUNDS = 20;
    private static final int TOTAL_QUESTIONS = 5;
    private static final int PASS_MARK = 4;

    public QuizAttemptService(QuizAttemptRepository quizAttemptRepository) {
        this.quizAttemptRepository = quizAttemptRepository;
    }

    // Save an attempt without a registered user
    public QuizAttempt saveAttempt(String category, int score, int totalQuestions) {

        QuizAttempt attempt = new QuizAttempt(category, score, totalQuestions);

        return quizAttemptRepository.save(attempt);
    }

    // Save an attempt for a registered user
    public QuizAttempt saveAttempt(
            String category,
            int score,
            int totalQuestions,
            User user) {

        QuizAttempt attempt = new QuizAttempt(category, score, totalQuestions, user);

        return quizAttemptRepository.save(attempt);
    }

    // Save an attempt with its round number
    public QuizAttempt saveAttempt(
            String category,
            int score,
            int totalQuestions,
            int roundNumber,
            User user) {

        QuizAttempt attempt = new QuizAttempt(
                category,
                score,
                totalQuestions,
                roundNumber,
                user);

        return quizAttemptRepository.save(attempt);
    }

    // Get all quiz attempts
    public List<QuizAttempt> getAllAttempts() {

        return quizAttemptRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getAttemptDate().compareTo(a.getAttemptDate()))
                .toList();
    }

    // Get attempts belonging to a particular user
    public List<QuizAttempt> getAttemptsForUser(User user) {

        if (user == null) {
            return List.of();
        }

        return quizAttemptRepository
                .findByUser_IdOrderByAttemptDateDesc(user.getId());
    }

    // Get attempts for a particular programming language
    public List<QuizAttempt> getAttemptsForCategory(
            User user,
            String category) {

        if (user == null) {
            return List.of();
        }

        return quizAttemptRepository
                .findByUser_IdAndCategoryOrderByAttemptDateDesc(
                        user.getId(),
                        category);
    }

    // Get attempts for a particular round
    public List<QuizAttempt> getAttemptsForRound(
            User user,
            String category,
            int roundNumber) {

        if (user == null) {
            return List.of();
        }

        return quizAttemptRepository
                .findByUser_IdAndCategoryAndRoundNumberOrderByAttemptDateDesc(
                        user.getId(),
                        category,
                        roundNumber);
    }

    // Check whether a particular round has been completed successfully
    public boolean isRoundCompleted(
            User user,
            String category,
            int roundNumber) {

        return getAttemptsForRound(user, category, roundNumber)
                .stream()
                .anyMatch(attempt -> attempt.getScore() >= PASS_MARK
                        && attempt.getTotalQuestions() == TOTAL_QUESTIONS);
    }

    // Find the next round available to the student
    public int getHighestUnlockedRound(
            User user,
            String category) {

        if (user == null) {
            return 1;
        }

        int nextRound = 1;

        while (nextRound <= TOTAL_ROUNDS
                && isRoundCompleted(user, category, nextRound)) {

            nextRound++;
        }

        return Math.min(nextRound, TOTAL_ROUNDS);
    }

    // Check whether a round is unlocked
    public boolean isRoundUnlocked(
            User user,
            String category,
            int roundNumber) {

        if (roundNumber < 1 || roundNumber > TOTAL_ROUNDS) {
            return false;
        }

        return roundNumber <= getHighestUnlockedRound(user, category);
    }

    // Get total quiz attempts
    public long getTotalAttempts() {

        return quizAttemptRepository.count();
    }

    // Get total attempts for a particular user
    public long getTotalAttemptsForUser(User user) {

        return getAttemptsForUser(user).size();
    }

    // Calculate average score across all attempts
    public double getAverageScore() {

        return calculateAverage(getAllAttempts());
    }

    // Calculate average score for a particular user
    public double getAverageScoreForUser(User user) {

        return calculateAverage(getAttemptsForUser(user));
    }

    // Calculate highest score across all attempts
    public double getHighestScore() {

        return calculateHighest(getAllAttempts());
    }

    // Calculate highest score for a particular user
    public double getHighestScoreForUser(User user) {

        return calculateHighest(getAttemptsForUser(user));
    }

    // Calculate average percentage
    private double calculateAverage(List<QuizAttempt> attempts) {

        if (attempts.isEmpty()) {
            return 0.0;
        }

        return attempts.stream()
                .mapToDouble(attempt -> attempt.getTotalQuestions() > 0
                        ? attempt.getScore() * 100.0
                                / attempt.getTotalQuestions()
                        : 0.0)
                .average()
                .orElse(0.0);
    }

    // Calculate highest percentage
    private double calculateHighest(List<QuizAttempt> attempts) {

        if (attempts.isEmpty()) {
            return 0.0;
        }

        return attempts.stream()
                .mapToDouble(attempt -> attempt.getTotalQuestions() > 0
                        ? attempt.getScore() * 100.0
                                / attempt.getTotalQuestions()
                        : 0.0)
                .max()
                .orElse(0.0);
    }
}