package com.quizmaster.model;

import java.util.List;

public class QuizEvaluation {

    private int questionNumber;
    private String question;
    private String selectedAnswer;
    private String correctAnswer;
    private boolean correct;
    private String explanation;
    private List<String> options;

    public QuizEvaluation(
            int questionNumber,
            String question,
            String selectedAnswer,
            String correctAnswer,
            boolean correct,
            String explanation,
            List<String> options) {

        this.questionNumber = questionNumber;
        this.question = question;
        this.selectedAnswer = selectedAnswer;
        this.correctAnswer = correctAnswer;
        this.correct = correct;
        this.explanation = explanation;
        this.options = options;
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public String getQuestion() {
        return question;
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public boolean isCorrect() {
        return correct;
    }

    public String getExplanation() {
        return explanation;
    }

    public List<String> getOptions() {
        return options;
    }
}