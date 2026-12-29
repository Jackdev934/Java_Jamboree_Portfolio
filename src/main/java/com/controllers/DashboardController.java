package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.ResourceBundle;

import com.javajambcoding.App;
import com.model.Account;
import com.model.AccountList;
import com.model.Application;
import com.model.Question;
import com.model.Student;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

/**
 * Controller for the dashboard page.
 * Displays the current user's name, daily question, stats, and navigation options.
 *
 * @author Alec Williams
 */
public class DashboardController extends BaseController implements Initializable {

    @FXML
    private Pane daily_quesiton_pane;

    @FXML
    private Label nameLabel;

    @FXML
    private Label streakLabel;

    @FXML
    private Label solvedLabel;

    @FXML
    private Label rankLabel;

    @FXML
    private Label inProgressLabel;

    @FXML
    private Label bookmarkedLabel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        super.initialize(location, resources);

        if (nameLabel != null && currentUser != null) {
            nameLabel.setText(currentUser.getUsername());
        }

        if (currentUser != null) {
            currentUser.updateDailyQuestion(LocalDate.now(), questionList.getQuestions());
            App.setCurrentQuestion(currentUser.getDailyQuestion());
        }

        displayDailyQuestion();
        displayStats();
    }

    /**
     * Displays the current user's daily question as a full clickable card.
     */
    public void displayDailyQuestion() {
        if (daily_quesiton_pane == null || currentUser == null) {
            return;
        }

        Question dailyQuestion = currentUser.getDailyQuestion();

        if (dailyQuestion == null) {
            daily_quesiton_pane.setVisible(false);
            return;
        }

        daily_quesiton_pane.getChildren().clear();
        daily_quesiton_pane.getStyleClass().add("question-card");

        Label cardTitle = new Label("Daily Question");
        cardTitle.setLayoutX(24);
        cardTitle.setLayoutY(18);
        cardTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: 800; -fx-text-fill: #54E3FF;");

        Label titleLabel = new Label(dailyQuestion.getTitle());
        titleLabel.setLayoutX(24);
        titleLabel.setLayoutY(58);
        titleLabel.setPrefWidth(680);
        titleLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: 800; -fx-text-fill: #F2F6FF;");

        Label difficultyLabel = new Label("Difficulty: " + getDifficultyText(dailyQuestion));
        difficultyLabel.setLayoutX(24);
        difficultyLabel.setLayoutY(112);
        difficultyLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: 700; -fx-text-fill: #DCE7FF;");

        Label categoryLabel = new Label("Category: " + getPrimaryType(dailyQuestion));
        categoryLabel.setLayoutX(220);
        categoryLabel.setLayoutY(112);
        categoryLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: 700; -fx-text-fill: #DCE7FF;");

        Label timeLabel = new Label("Time: " + getTimeText(dailyQuestion));
        timeLabel.setLayoutX(455);
        timeLabel.setLayoutY(112);
        timeLabel.setStyle("-fx-font-size: 15px; -fx-font-weight: 700; -fx-text-fill: #DCE7FF;");

        Label promptLabel = new Label(dailyQuestion.getPrompt());
        promptLabel.setLayoutX(24);
        promptLabel.setLayoutY(160);
        promptLabel.setPrefWidth(700);
        promptLabel.setPrefHeight(250);
        promptLabel.setWrapText(true);
        promptLabel.setStyle("-fx-font-size: 15px; -fx-text-fill: #F2F6FF;");

        Label clickLabel = new Label("Click to open question");
        clickLabel.setLayoutX(24);
        clickLabel.setLayoutY(455);
        clickLabel.setStyle("-fx-font-size: 14px; -fx-font-weight: 700; -fx-text-fill: #54E3FF;");

        daily_quesiton_pane.getChildren().addAll(
                cardTitle,
                titleLabel,
                difficultyLabel,
                categoryLabel,
                timeLabel,
                promptLabel,
                clickLabel
        );

        daily_quesiton_pane.setOnMouseClicked(e -> {
            App.setCurrentQuestion(dailyQuestion);

            try {
                addToInProgressIfNeeded(dailyQuestion);
                App.setRoot("currentQuestion");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
    }

    /**
     * Displays real current user stats on the dashboard.
     */
    private void displayStats() {
        if (currentUser == null) {
            return;
        }

        int streak = 0;
        if (currentUser instanceof Student) {
            streak = ((Student) currentUser).getStreak();
        }

        int completed = 0;
        if (currentUser.getCompletedQuestion() != null) {
            completed = currentUser.getCompletedQuestion().size();
        }

        int inProgress = 0;
        if (currentUser.getInProgressQuestion() != null) {
            inProgress = currentUser.getInProgressQuestion().size();
        }

        int bookmarked = 0;
        if (currentUser.getBookmarked() != null) {
            bookmarked = currentUser.getBookmarked().size();
        }

        if (streakLabel != null) {
            streakLabel.setText(String.valueOf(streak));
        }

        if (solvedLabel != null) {
            solvedLabel.setText(String.valueOf(completed));
        }

        if (rankLabel != null) {
            rankLabel.setText(getLeaderboardRank());
        }

        if (inProgressLabel != null) {
            inProgressLabel.setText(String.valueOf(inProgress));
        }

        if (bookmarkedLabel != null) {
            bookmarkedLabel.setText(String.valueOf(bookmarked));
        }
    }

    /**
     * Gets the current user's leaderboard rank.
     *
     * @return leaderboard rank text
     */
    private String getLeaderboardRank() {
        if (!(currentUser instanceof Student)) {
            return "#";
        }

        ArrayList<Student> students = new ArrayList<>();

        for (Account account : AccountList.getInstance().getAccounts()) {
            if (account instanceof Student) {
                students.add((Student) account);
            }
        }

        students.sort(Comparator.comparingInt(Student::getStreak).reversed());

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getUsername().equals(currentUser.getUsername())) {
                return "#" + (i + 1);
            }
        }

        return "#";
    }

    /**
     * Gets the difficulty text for a question.
     *
     * @param question the question
     * @return difficulty text
     */
    private String getDifficultyText(Question question) {
        if (question != null && question.getDifficulty() != null) {
            return question.getDifficulty().toString();
        }
        return "N/A";
    }

    /**
     * Gets the primary question type.
     *
     * @param question the question
     * @return type text
     */
    private String getPrimaryType(Question question) {
        if (question != null && question.getTypes() != null
                && !question.getTypes().isEmpty()
                && question.getTypes().get(0) != null) {
            return question.getTypes().get(0).toString();
        }
        return "N/A";
    }

    /**
     * Gets the expected completion time text.
     *
     * @param question the question
     * @return time text
     */
    private String getTimeText(Question question) {
        if (question != null && question.getTimeCompletion() != null) {
            return question.getTimeCompletion();
        }
        return "N/A";
    }

    /**
     * Adds a question to in-progress if it is not already started or completed.
     *
     * @param question the question being opened
     */
    private void addToInProgressIfNeeded(Question question) {
        if (currentUser == null || question == null || question.getId() == null) {
            return;
        }

        boolean alreadyInProgress = currentUser.getInProgressQuestion().stream()
                .anyMatch(q -> q != null && q.getId() != null && q.getId().equals(question.getId()));

        boolean alreadyCompleted = currentUser.getCompletedQuestion().stream()
                .anyMatch(q -> q != null && q.getId() != null && q.getId().equals(question.getId()));

        if (!alreadyInProgress && !alreadyCompleted) {
            currentUser.getInProgressQuestion().add(question);
        }
    }

    @FXML
    private void toQuestions() throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML
    private void toLeaderboard() throws IOException {
        App.setRoot("leaderboard");
    }

    @FXML
    private void toBookmarked() throws IOException {
        App.setRoot("bookmarked");
    }

    @FXML
    private void toInProgress() throws IOException {
        App.setRoot("inprogress");
    }

    @FXML
    private void toCompleted() throws IOException {
        App.setRoot("completed");
    }

    @FXML
    private void toAccount() throws IOException {
        App.setRoot("account");
    }

    @FXML
    private void logout() {
        try {
            Application.getInstance().logout();
            App.logoutToHome();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}