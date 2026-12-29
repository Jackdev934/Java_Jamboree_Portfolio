package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.javajambcoding.App;
import com.model.Application;
import com.model.Question;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

/**
 * Controller for the in-progress questions page.
 * Displays questions the current user has started but not completed.
 *
 * @author Alec Williams
 */
public class InProgressController extends BaseController implements Initializable {

    @FXML private Button btn_Bookmarked;
    @FXML private Button btn_Completed;
    @FXML private Button btn_Daily;
    @FXML private Button btn_InProgress;
    @FXML private Button btn_Leaderboard;
    @FXML private Button btn_Logout;
    @FXML private Button btn_Questions;
    @FXML private GridPane grid_InProgress;
    @FXML private Label username_label;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        super.initialize(location, resources);

        if (currentUser != null && username_label != null) {
            username_label.setText(currentUser.getUsername());
            displayInProgressQuestions(currentUser.getInProgressQuestion(), 8);
        }
    }

    private void displayInProgressQuestions(ArrayList<Question> inProgressQuestions, int size) {
        grid_InProgress.getChildren().clear();

        if (inProgressQuestions == null || inProgressQuestions.isEmpty()) {
            addEmptyRow(0);
            return;
        }

        for (int i = 0; i < inProgressQuestions.size() && i < size; i++) {
            addQuestionRow(i, inProgressQuestions.get(i));
        }
    }

    private void addEmptyRow(int row) {
        Pane rowPane = createRowPane();

        Label titleLabel = createCellLabel("No in-progress questions yet", 38, 430);
        Label difficultyLabel = createCellLabel("N/A", 520, 110);
        Label categoryLabel = createCellLabel("N/A", 640, 110);

        rowPane.getChildren().addAll(titleLabel, difficultyLabel, categoryLabel);
        grid_InProgress.add(rowPane, 0, row, 3, 1);
    }

    private void addQuestionRow(int row, Question question) {
        Pane rowPane = createRowPane();

        Label titleLabel = createCellLabel(question.getTitle(), 38, 430);

        String difficulty = "N/A";
        if (question.getDifficulty() != null) {
            difficulty = question.getDifficulty().toString();
        }
        Label difficultyLabel = createCellLabel(difficulty, 520, 110);

        String category = "N/A";
        if (question.getTypes() != null && question.getTypes().size() > 0) {
            category = question.getTypes().get(0).toString();
        }
        Label categoryLabel = createCellLabel(category, 640, 110);

        rowPane.getChildren().addAll(titleLabel, difficultyLabel, categoryLabel);

        rowPane.setOnMouseClicked(e -> {
            try {
                App.setCurrentQuestion(question);
                App.setRoot("currentQuestion");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        grid_InProgress.add(rowPane, 0, row, 3, 1);
    }

    private Pane createRowPane() {
        Pane rowPane = new Pane();
        rowPane.setPrefWidth(760);
        rowPane.setPrefHeight(48);
        rowPane.getStyleClass().add("question-row");
        return rowPane;
    }

    private Label createCellLabel(String text, double layoutX, double width) {
        Label label = new Label(text != null ? text : "Untitled");
        label.setLayoutX(layoutX);
        label.setLayoutY(14);
        label.setPrefWidth(width);
        label.getStyleClass().add("question-cell-text");
        return label;
    }

    @FXML private void toDaily() throws IOException { App.setRoot("dashboard"); }
    @FXML private void toQuestions() throws IOException { App.setRoot("allQuestions"); }
    @FXML private void toLeaderboard() throws IOException { App.setRoot("leaderboard"); }
    @FXML private void toBookmarked() throws IOException { App.setRoot("bookmarked"); }
    @FXML private void toInProgress() throws IOException { App.setRoot("inprogress"); }
    @FXML private void toCompleted() throws IOException { App.setRoot("completed"); }
    @FXML private void toAccount() throws IOException { App.setRoot("account"); }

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