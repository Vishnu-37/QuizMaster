package com.quizmaster.service;

import com.quizmaster.model.QuizQuestion;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class QuestionBankService {

    private final List<QuizQuestion> questionBank = new ArrayList<>();

    public QuestionBankService() {

        // Load Java questions.
        questionBank.addAll(JavaQuestionBank.load());

        // Load Python questions.
        questionBank.addAll(PythonQuestionBank.load());

        // Load C questions.
        questionBank.addAll(CQuestionBank.load());

        // Load C++ questions.
        questionBank.addAll(CppQuestionBank.load());

        System.out.println("------------------------------------");
        System.out.println("QUIZ QUESTION BANK LOADED");
        System.out.println("Java Questions: " + getQuestionCount("Java"));
        System.out.println("Python Questions: " + getQuestionCount("Python"));
        System.out.println("C Questions: " + getQuestionCount("C"));
        System.out.println("C++ Questions: " + getQuestionCount("C++"));
        System.out.println("Total Questions: " + questionBank.size());
        System.out.println("------------------------------------");
    }

    // Normalize category names.
    private String normalizeCategory(String category) {

        if (category == null) {
            return "";
        }

        String value = category.trim().toLowerCase(Locale.ROOT);

        switch (value) {
            case "java":
                return "Java";

            case "python":
                return "Python";

            case "c":
                return "C";

            case "cpp":
            case "c++":
            case "c plus plus":
                return "C++";

            default:
                return category.trim();
        }
    }

    // Get random questions for a particular category and round.
    public List<QuizQuestion> getRandomQuestions(
            String category,
            int roundNumber) {

        String normalizedCategory = normalizeCategory(category);

        List<QuizQuestion> filteredQuestions = questionBank.stream()
                .filter(q -> q.getCategory() != null
                        && q.getCategory().equalsIgnoreCase(normalizedCategory))
                .filter(q -> q.getRoundNumber() == roundNumber)
                .collect(Collectors.toList());

        Collections.shuffle(filteredQuestions);

        if (filteredQuestions.size() > 5) {
            return new ArrayList<>(filteredQuestions.subList(0, 5));
        }

        return filteredQuestions;
    }

    // Get all questions.
    public List<QuizQuestion> getAllQuestions() {
        return new ArrayList<>(questionBank);
    }

    // Get total questions for a language.
    public long getQuestionCount(String category) {

        String normalizedCategory = normalizeCategory(category);

        return questionBank.stream()
                .filter(q -> q.getCategory() != null
                        && q.getCategory().equalsIgnoreCase(normalizedCategory))
                .count();
    }

    // Get total questions for a particular round.
    public long getRoundQuestionCount(
            String category,
            int roundNumber) {

        String normalizedCategory = normalizeCategory(category);

        return questionBank.stream()
                .filter(q -> q.getCategory() != null
                        && q.getCategory().equalsIgnoreCase(normalizedCategory))
                .filter(q -> q.getRoundNumber() == roundNumber)
                .count();
    }

    // Check whether a language has questions.
    public boolean hasQuestions(String category) {
        return getQuestionCount(category) > 0;
    }

    // Check whether a particular round has five questions.
    public boolean isRoundComplete(
            String category,
            int roundNumber) {

        return getRoundQuestionCount(category, roundNumber) >= 5;
    }
}