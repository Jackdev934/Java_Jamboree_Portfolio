package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.ResourceBundle;

import com.javajambcoding.App;
import com.model.Account;
import com.model.AccountList;
import com.model.Application;
import com.model.Student;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

/**
 * Controller for the leaderboard page.
 * Displays all students sorted by streak.
 *
 * Includes fallback demo data if no students exist.
 *
 * @author Alec Williams
 */
public class LeaderboardController extends BaseController implements Initializable {

    @FXML
    private Label username_label;

    @FXML
    private GridPane grid_Leaderboard;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        super.initialize(location, resources);

        if (currentUser != null && username_label != null) {
            username_label.setText(currentUser.getUsername());
        }

        loadLeaderboard();
    }

    /**
     * Loads leaderboard data using real student accounts if available.
     * Falls back to demo rows only when no students are loaded.
     */
    private void loadLeaderboard() {
        if (grid_Leaderboard == null) {
            return;
        }

        grid_Leaderboard.getChildren().clear();

        ArrayList<Student> students = getAllStudentsSorted();

        if (students.isEmpty()) {
            addDemoRows();
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            addLeaderboardRow(i, i + 1, students.get(i));
        }
    }

    /**
     * Gets all student accounts sorted by streak from highest to lowest.
     *
     * @return sorted list of students
     */
    private ArrayList<Student> getAllStudentsSorted() {
        ArrayList<Student> students = new ArrayList<>();

        for (Account account : AccountList.getInstance().getAccounts()) {
            if (account instanceof Student) {
                students.add((Student) account);
            }
        }

        students.sort(Comparator.comparingInt(Student::getStreak).reversed());
        return students;
    }

    /**
     * Applies medal-colored borders to the top three ranks.
     *
     * @param rowPane the row being styled
     * @param rank the user's rank
     */
    private void applyRankStyle(Pane rowPane, int rank) {
        if (rank == 1) {
            rowPane.setStyle("-fx-border-color: #FFD700; -fx-border-width: 2;");
        } else if (rank == 2) {
            rowPane.setStyle("-fx-border-color: #C0C0C0; -fx-border-width: 2;");
        } else if (rank == 3) {
            rowPane.setStyle("-fx-border-color: #CD7F32; -fx-border-width: 2;");
        }
    }

    /**
     * Adds one real student row to the leaderboard.
     *
     * @param row the grid row index
     * @param rank the student's leaderboard rank
     * @param student the student being displayed
     */
    private void addLeaderboardRow(int row, int rank, Student student) {
        Pane rowPane = createRowPane();

        applyRankStyle(rowPane, rank);

        if (currentUser != null && student.getUsername().equals(currentUser.getUsername())) {
            rowPane.setStyle(rowPane.getStyle() + "-fx-background-color: #263874;");
        }

        Label rankLabel = createLabel(String.valueOf(rank), 95, 100);
        Label userLabel = createLabel(student.getUsername(), 390, 220);
        Label streakLabel = createLabel(String.valueOf(student.getStreak()), 720, 100);

        rowPane.getChildren().addAll(rankLabel, userLabel, streakLabel);
        grid_Leaderboard.add(rowPane, 0, row);
    }

    /**
     * Adds fallback demo rows so the leaderboard layout can be tested.
     */
    private void addDemoRows() {
        addDemoRow(0, 1, "Alec", "12");
        addDemoRow(1, 2, "Vinkee", "9");
        addDemoRow(2, 3, "Selvin", "7");
        addDemoRow(3, 4, "Jackson", "5");
    }

    /**
     * Adds one fallback demo row to the leaderboard.
     *
     * @param row the grid row index
     * @param rank the demo rank
     * @param user the demo username
     * @param streak the demo streak
     */
    private void addDemoRow(int row, int rank, String user, String streak) {
        Pane rowPane = createRowPane();

        applyRankStyle(rowPane, rank);

        if (currentUser != null && user.equals(currentUser.getUsername())) {
            rowPane.setStyle(rowPane.getStyle() + "-fx-background-color: #263874;");
        }

        Label rankLabel = createLabel(String.valueOf(rank), 95, 100);
        Label userLabel = createLabel(user, 390, 220);
        Label streakLabel = createLabel(streak, 720, 100);

        rowPane.getChildren().addAll(rankLabel, userLabel, streakLabel);
        grid_Leaderboard.add(rowPane, 0, row);
    }

    /**
     * Creates a styled leaderboard row pane.
     *
     * @return styled row pane
     */
    private Pane createRowPane() {
        Pane rowPane = new Pane();
        rowPane.setPrefWidth(940);
        rowPane.setPrefHeight(48);
        rowPane.getStyleClass().add("question-row");
        return rowPane;
    }

    /**
     * Creates a styled leaderboard cell label.
     *
     * @param text the label text
     * @param x the x position
     * @param width the preferred label width
     * @return styled label
     */
    private Label createLabel(String text, double x, double width) {
        Label label = new Label(text);
        label.setLayoutX(x);
        label.setLayoutY(14);
        label.setPrefWidth(width);
        label.getStyleClass().add("question-cell-text");
        return label;
    }

    @FXML
    private void toQuestions() throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML
    private void toDaily() throws IOException {
        App.setRoot("dashboard");
    }

    @FXML
    private void toLeaderboard() {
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

    /**
     * Logs out the current user and returns to the home screen.
     */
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