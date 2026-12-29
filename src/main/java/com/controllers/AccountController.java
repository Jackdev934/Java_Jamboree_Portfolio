package com.controllers;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import com.javajambcoding.App;
import com.model.Account;
import com.model.AccountList;
import com.model.Application;
import com.model.Question;
import com.model.Student;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

/**
 * Controller for the account page.
 * Handles account page navigation, logout, account data display, and user stats.
 *
 * @author Alec Williams
 */
public class AccountController {

    @FXML private Label username_label;
    @FXML private Label accountUsername_label;
    @FXML private Label email_label;
    @FXML private Label lastLogged_label;

    @FXML private Label streak_label;
    @FXML private Label problemsSolved_label;
    @FXML private Label rank_label;
    @FXML private Label inProgress_label;
    @FXML private Label bookmarked_label;

    @FXML private GridPane grid_Recents;

    @FXML
    private void initialize() {
        Account currentUser = Application.getInstance().getCurrentUser();

        displayAccountInfo(currentUser);
        loadRecentQuestions(currentUser);
    }

    private void displayAccountInfo(Account currentUser) {
        if (currentUser == null) {
            setLabel(username_label, "User");
            setLabel(accountUsername_label, "User");
            setLabel(email_label, "Email");
            setLabel(lastLogged_label, LocalDate.now().toString());
            setLabel(streak_label, "0");
            setLabel(problemsSolved_label, "0");
            setLabel(rank_label, "#");
            setLabel(inProgress_label, "0");
            setLabel(bookmarked_label, "0");
            return;
        }

        setLabel(username_label, currentUser.getUsername());
        setLabel(accountUsername_label, currentUser.getUsername());
        setLabel(email_label, currentUser.getEmail());

        if (currentUser.getLastLoggedIn() != null) {
            setLabel(lastLogged_label, currentUser.getLastLoggedIn().toString());
        } else {
            setLabel(lastLogged_label, LocalDate.now().toString());
        }

        int completedCount = currentUser.getCompletedQuestion() != null
                ? currentUser.getCompletedQuestion().size()
                : 0;

        int inProgressCount = currentUser.getInProgressQuestion() != null
                ? currentUser.getInProgressQuestion().size()
                : 0;

        int bookmarkedCount = currentUser.getBookmarked() != null
                ? currentUser.getBookmarked().size()
                : 0;

        int streak = 0;
        if (currentUser instanceof Student) {
            streak = ((Student) currentUser).getStreak();
        }

        setLabel(streak_label, String.valueOf(streak));
        setLabel(problemsSolved_label, String.valueOf(completedCount));
        setLabel(rank_label, getLeaderboardRank(currentUser));
        setLabel(inProgress_label, String.valueOf(inProgressCount));
        setLabel(bookmarked_label, String.valueOf(bookmarkedCount));
    }

    private String getLeaderboardRank(Account currentUser) {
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

    private void loadRecentQuestions(Account currentUser) {
        if (grid_Recents == null) {
            return;
        }

        grid_Recents.getChildren().clear();

        if (currentUser == null || currentUser.getCompletedQuestion() == null
                || currentUser.getCompletedQuestion().isEmpty()) {
            addRecentQuestionRow(0, "No completed questions yet");
            return;
        }

        List<Question> completedQuestions = currentUser.getCompletedQuestion();
        Collections.reverse(completedQuestions);
        int row = 0;
        for (Question question : completedQuestions) {
            if (row >= 3) {
                break;
            }

            addRecentQuestionRow(row, question.getTitle());
            row++;
        }
    }

    private void addRecentQuestionRow(int row, String title) {
        Label titleLabel = new Label(title != null ? title : "Untitled");
        titleLabel.setPrefWidth(620);
        titleLabel.getStyleClass().add("question-cell-text");

        grid_Recents.add(titleLabel, 0, row);
    }

    private void setLabel(Label label, String text) {
        if (label != null) {
            label.setText(text);
        }
    }

    @FXML private void toDaily() throws IOException { App.setRoot("dashboard"); }
    @FXML private void toQuestions() throws IOException { App.setRoot("allQuestions"); }
    @FXML private void toLeaderboard() throws IOException { App.setRoot("leaderboard"); }
    @FXML private void toBookmarked() throws IOException { App.setRoot("bookmarked"); }
    @FXML private void toInProgress() throws IOException { App.setRoot("inprogress"); }
    @FXML private void toCompleted() throws IOException { App.setRoot("completed"); }
    @FXML private void toAccount() throws IOException { App.setRoot("account"); }

    @FXML
    private void logout() throws IOException {
        Application.getInstance().logout();
        App.logoutToHome();
    }
}