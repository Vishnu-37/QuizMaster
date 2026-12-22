package com.quizmaster.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Column;

import java.time.LocalDateTime;

@Entity
public class QuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category;

    private int score;

    private int totalQuestions;

    private int roundNumber = 1;

    private LocalDateTime attemptDate;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = true)
    private User user;

    public QuizAttempt() {
    }

    public QuizAttempt(String category, int score, int totalQuestions) {

        this.category = category;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.roundNumber = 1;
        this.attemptDate = LocalDateTime.now();
    }

    public QuizAttempt(
            String category,
            int score,
            int totalQuestions,
            User user) {

        this.category = category;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.roundNumber = 1;
        this.user = user;
        this.attemptDate = LocalDateTime.now();
    }

    public QuizAttempt(
            String category,
            int score,
            int totalQuestions,
            int roundNumber,
            User user) {

        this.category = category;
        this.score = score;
        this.totalQuestions = totalQuestions;
        this.roundNumber = roundNumber;
        this.user = user;
        this.attemptDate = LocalDateTime.now();
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(int totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public void setRoundNumber(int roundNumber) {
        this.roundNumber = roundNumber;
    }

    public LocalDateTime getAttemptDate() {
        return attemptDate;
    }

    public void setAttemptDate(LocalDateTime attemptDate) {
        this.attemptDate = attemptDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}