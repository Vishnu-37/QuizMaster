
package com.quizmaster;

import com.quizmaster.entity.User;
import com.quizmaster.model.QuizEvaluation;
import com.quizmaster.model.QuizQuestion;
import com.quizmaster.service.QuestionBankService;
import com.quizmaster.service.QuizAttemptService;
import com.quizmaster.service.UserService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

@Controller
public class HomeController {

    private static final long QUIZ_TIME_LIMIT = 7 * 60 * 1000L;

    // Allows a short delay for automatic browser submission.
    private static final long SUBMISSION_GRACE_PERIOD = 5000L;

    private final QuizAttemptService quizAttemptService;
    private final UserService userService;
    private final QuestionBankService questionBankService;

    public HomeController(
            QuizAttemptService quizAttemptService,
            UserService userService,
            QuestionBankService questionBankService) {

        this.quizAttemptService = quizAttemptService;
        this.userService = userService;
        this.questionBankService = questionBankService;
    }

    private User getLoggedInUser(Principal principal) {

        if (principal == null) {
            return null;
        }

        return userService.findByEmail(principal.getName());
    }

    private String getLanguage(String category) {

        switch (category.toLowerCase()) {
            case "java":
                return "Java";

            case "python":
                return "Python";

            case "c":
                return "C";

            case "cpp":
                return "C++";

            default:
                return null;
        }
    }

    private boolean isValidCategory(String category) {
        return getLanguage(category) != null;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/categories")
    public String categories() {
        return "categories";
    }

    @GetMapping("/rounds/{category}")
    public String showRounds(
            @PathVariable String category,
            Principal principal,
            Model model) {

        User user = getLoggedInUser(principal);

        if (user == null) {
            return "redirect:/login";
        }

        if (!isValidCategory(category)) {
            return "redirect:/categories";
        }

        String language = getLanguage(category);

        int highestUnlockedRound = quizAttemptService.getHighestUnlockedRound(user, language);

        model.addAttribute("category", category);
        model.addAttribute("language", language);
        model.addAttribute("highestUnlockedRound", highestUnlockedRound);

        model.addAttribute(
                "rounds",
                IntStream.rangeClosed(1, 20).boxed().toList());

        return "rounds";
    }

    // DISPLAY QUIZ
    @GetMapping("/quiz/{category}")
    public String showQuiz(
            @PathVariable String category,
            @RequestParam(defaultValue = "1") int round,
            Principal principal,
            Model model,
            HttpSession session) {

        User user = getLoggedInUser(principal);

        if (user == null) {
            return "redirect:/login";
        }

        if (!isValidCategory(category)) {
            return "redirect:/categories";
        }

        String language = getLanguage(category);

        if (round < 1 || round > 20
                || !quizAttemptService.isRoundUnlocked(user, language, round)) {

            return "redirect:/rounds/" + category;
        }

        String quizKey = "quiz_" + category + "_" + round;

        Map<String, List<QuizQuestion>> activeQuizzes = (Map<String, List<QuizQuestion>>) session
                .getAttribute("activeQuizzes");

        Map<String, Long> quizTimers = (Map<String, Long>) session.getAttribute("quizTimers");

        if (activeQuizzes == null) {
            activeQuizzes = new HashMap<>();
        }

        if (quizTimers == null) {
            quizTimers = new HashMap<>();
        }

        // Preserve the existing quiz and timer on page refresh.
        List<QuizQuestion> questions = activeQuizzes.get(quizKey);

        Long expiresAt = quizTimers.get(quizKey);

        if (questions == null || expiresAt == null
                || System.currentTimeMillis() > expiresAt) {

            questions = questionBankService.getRandomQuestions(language, round);

            if (questions.size() != 5) {

                model.addAttribute(
                        "error",
                        "Five questions are not available for this round yet.");

                model.addAttribute("category", category);
                model.addAttribute("language", language);

                model.addAttribute(
                        "highestUnlockedRound",
                        quizAttemptService.getHighestUnlockedRound(user, language));

                model.addAttribute(
                        "rounds",
                        IntStream.rangeClosed(1, 20).boxed().toList());

                return "rounds";
            }

            // Start a fresh seven-minute timer.
            expiresAt = System.currentTimeMillis() + QUIZ_TIME_LIMIT;

            activeQuizzes.put(quizKey, questions);
            quizTimers.put(quizKey, expiresAt);
        }

        session.setAttribute("activeQuizzes", activeQuizzes);
        session.setAttribute("quizTimers", quizTimers);

        model.addAttribute("questions", questions);
        model.addAttribute("category", category);
        model.addAttribute("language", language);
        model.addAttribute("round", round);
        model.addAttribute("expiresAt", expiresAt);

        return "dynamic-quiz";
    }

    // SUBMIT AND EVALUATE QUIZ
    @PostMapping("/submit-quiz")
    public String submitQuiz(
            @RequestParam String category,
            @RequestParam int round,
            @RequestParam Map<String, String> answers,
            Principal principal,
            Model model,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        User user = getLoggedInUser(principal);

        if (user == null) {
            return "redirect:/login";
        }

        if (!isValidCategory(category)) {
            return "redirect:/categories";
        }

        String language = getLanguage(category);

        if (round < 1 || round > 20
                || !quizAttemptService.isRoundUnlocked(user, language, round)) {

            return "redirect:/rounds/" + category;
        }

        String quizKey = "quiz_" + category + "_" + round;

        Map<String, List<QuizQuestion>> activeQuizzes = (Map<String, List<QuizQuestion>>) session
                .getAttribute("activeQuizzes");

        Map<String, Long> quizTimers = (Map<String, Long>) session.getAttribute("quizTimers");

        if (activeQuizzes == null || quizTimers == null
                || !activeQuizzes.containsKey(quizKey)
                || !quizTimers.containsKey(quizKey)) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "Your quiz session has expired. Please start again.");

            return "redirect:/rounds/" + category;
        }

        List<QuizQuestion> questions = activeQuizzes.get(quizKey);

        if (questions == null || questions.size() != 5) {
            return "redirect:/rounds/" + category;
        }

        long expiresAt = quizTimers.get(quizKey);
        long currentTime = System.currentTimeMillis();

        boolean timeExpired = currentTime > expiresAt + SUBMISSION_GRACE_PERIOD;

        int score = 0;

        List<QuizEvaluation> evaluations = new ArrayList<>();

        for (int i = 0; i < questions.size(); i++) {

            QuizQuestion question = questions.get(i);

            String selectedAnswer = answers.get("q" + i);

            // Ignore answers received after the time limit and grace period.
            if (timeExpired || selectedAnswer == null) {
                selectedAnswer = "No answer selected";
            }

            boolean correct = selectedAnswer.equals(question.getCorrectAnswer());

            if (correct) {
                score++;
            }

            QuizEvaluation evaluation = new QuizEvaluation(
                    i + 1,
                    question.getQuestion(),
                    selectedAnswer,
                    question.getCorrectAnswer(),
                    correct,
                    question.getExplanation(),
                    question.getOptions());

            evaluations.add(evaluation);
        }

        // Save the completed attempt.
        quizAttemptService.saveAttempt(
                language,
                score,
                5,
                round,
                user);

        // Remove completed quiz and timer.
        activeQuizzes.remove(quizKey);
        quizTimers.remove(quizKey);

        session.setAttribute("activeQuizzes", activeQuizzes);
        session.setAttribute("quizTimers", quizTimers);

        int percentage = score * 100 / 5;

        boolean passed = score >= 4;

        int nextRound = round + 1;

        model.addAttribute("evaluations", evaluations);
        model.addAttribute("score", score);
        model.addAttribute("total", 5);
        model.addAttribute("percentage", percentage);
        model.addAttribute("passed", passed);
        model.addAttribute("category", category);
        model.addAttribute("language", language);
        model.addAttribute("round", round);
        model.addAttribute("nextRound", nextRound);
        model.addAttribute("timeExpired", timeExpired);

        return "result";
    }

    // QUIZ HISTORY
    @GetMapping("/history")
    public String history(
            Principal principal,
            Model model) {

        User user = getLoggedInUser(principal);

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "attempts",
                quizAttemptService.getAttemptsForUser(user));

        return "history";
    }

    // DASHBOARD
    @GetMapping("/dashboard")
    public String dashboard(
            Principal principal,
            Model model) {

        User user = getLoggedInUser(principal);

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        model.addAttribute(
                "totalAttempts",
                quizAttemptService.getTotalAttemptsForUser(user));

        model.addAttribute(
                "averageScore",
                quizAttemptService.getAverageScoreForUser(user));

        model.addAttribute(
                "highestScore",
                quizAttemptService.getHighestScoreForUser(user));

        List<?> attempts = quizAttemptService.getAttemptsForUser(user);

        model.addAttribute(
                "recentAttempts",
                attempts.stream().limit(5).toList());

        return "dashboard";
    }
}
