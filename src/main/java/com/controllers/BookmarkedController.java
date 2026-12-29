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
 * Controller for the bookmarked questions page.
 * Displays questions the current user has bookmarked.
 *
 * @author Alec Williams
 */
public class BookmarkedController extends BaseController implements Initializable {

    @FXML
    private Label username_label;

    @FXML
    private GridPane grid_Bookmarked;

    /**
     * Initializes the bookmarked questions page.
     * Loads the current user's bookmarked questions and displays them.
     *
     * @param location the location used to resolve relative paths
     * @param resources the resources used for localization
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        super.initialize(location, resources);

        if (currentUser != null && username_label != null) {
            username_label.setText(currentUser.getUsername());
            displayBookmarkedQuestions(currentUser.getBookmarked(), 8);
        }
    }

    /**
     * Displays the current user's bookmarked questions in the grid.
     *
     * @param bookmarkedQuestions the list of bookmarked questions
     * @param size the maximum number of questions to display
     */
    private void displayBookmarkedQuestions(ArrayList<Question> bookmarkedQuestions, int size) {
        grid_Bookmarked.getChildren().clear();

        if (bookmarkedQuestions == null || bookmarkedQuestions.isEmpty()) {
            addEmptyRow(0);
            return;
        }

        for (int i = 0; i < bookmarkedQuestions.size() && i < size; i++) {
            addQuestionRow(i, bookmarkedQuestions.get(i));
        }
    }

    /**
     * Adds a placeholder row when the user has no bookmarked questions.
     *
     * @param row the row index
     */
    private void addEmptyRow(int row) {
        Pane rowPane = new Pane();
        rowPane.setPrefWidth(760);
        rowPane.setPrefHeight(48);
        rowPane.getStyleClass().add("question-row");

        Label titleLabel = new Label("No bookmarked questions yet");
        titleLabel.setLayoutX(70);
        titleLabel.setLayoutY(14);
        titleLabel.setPrefWidth(400);
        titleLabel.getStyleClass().add("question-cell-text");

        Label difficultyLabel = new Label("N/A");
        difficultyLabel.setLayoutX(520);
        difficultyLabel.setLayoutY(14);
        difficultyLabel.setPrefWidth(110);
        difficultyLabel.getStyleClass().add("question-cell-text");

        Label categoryLabel = new Label("N/A");
        categoryLabel.setLayoutX(640);
        categoryLabel.setLayoutY(14);
        categoryLabel.setPrefWidth(110);
        categoryLabel.getStyleClass().add("question-cell-text");

        rowPane.getChildren().addAll(titleLabel, difficultyLabel, categoryLabel);
        grid_Bookmarked.add(rowPane, 0, row);
    }

    /**
     * Adds one styled bookmarked question row to the grid.
     * The row includes a remove button that unbookmarks the question.
     *
     * @param row the row index
     * @param question the bookmarked question to display
     */
    private void addQuestionRow(int row, Question question) {
        Pane rowPane = new Pane();
        rowPane.setPrefWidth(760);
        rowPane.setPrefHeight(48);
        rowPane.getStyleClass().add("question-row");

        Button removeButton = new Button("✖");
        removeButton.setLayoutX(14);
        removeButton.setLayoutY(8);
        removeButton.setPrefWidth(28);
        removeButton.setPrefHeight(30);
        removeButton.getStyleClass().add("remove-bookmark-button");

        removeButton.setOnMouseClicked(e -> e.consume());

        removeButton.setOnAction(e -> {
            currentUser.getBookmarked().remove(question);
            displayBookmarkedQuestions(currentUser.getBookmarked(), 8);
        });

        Label titleLabel = new Label(question.getTitle());
        titleLabel.setLayoutX(70);
        titleLabel.setLayoutY(14);
        titleLabel.setPrefWidth(400);
        titleLabel.getStyleClass().add("question-cell-text");

        Label difficultyLabel = new Label("N/A");
        if (question.getDifficulty() != null) {
            difficultyLabel.setText(question.getDifficulty().toString());
        }
        difficultyLabel.setLayoutX(520);
        difficultyLabel.setLayoutY(14);
        difficultyLabel.setPrefWidth(110);
        difficultyLabel.getStyleClass().add("question-cell-text");

        Label categoryLabel = new Label("N/A");
        if (question.getTypes() != null && question.getTypes().size() > 0) {
            categoryLabel.setText(question.getTypes().get(0).toString());
        }
        categoryLabel.setLayoutX(640);
        categoryLabel.setLayoutY(14);
        categoryLabel.setPrefWidth(110);
        categoryLabel.getStyleClass().add("question-cell-text");

        rowPane.getChildren().addAll(removeButton, titleLabel, difficultyLabel, categoryLabel);

        rowPane.setOnMouseClicked(e -> {
            try {
                App.setCurrentQuestion(question);
                App.setRoot("currentQuestion");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });

        grid_Bookmarked.add(rowPane, 0, row);
    }

    /**
     * Switches to the daily dashboard page.
     *
     * @throws IOException if the dashboard page cannot be loaded
     */
    @FXML
    private void toDaily() throws IOException {
        App.setRoot("dashboard");
    }

    /**
     * Switches to the all questions page.
     *
     * @throws IOException if the all questions page cannot be loaded
     */
    @FXML
    private void toQuestions() throws IOException {
        App.setRoot("allQuestions");
    }

    /**
     * Switches to the leaderboard page.
     *
     * @throws IOException if the leaderboard page cannot be loaded
     */
    @FXML
    private void toLeaderboard() throws IOException {
        App.setRoot("leaderboard");
    }

    /**
     * Switches to the bookmarked questions page.
     *
     * @throws IOException if the bookmarked page cannot be loaded
     */
    @FXML
    private void toBookmarked() throws IOException {
        App.setRoot("bookmarked");
    }

    /**
     * Switches to the in-progress questions page.
     *
     * @throws IOException if the in-progress page cannot be loaded
     */
    @FXML
    private void toInProgress() throws IOException {
        App.setRoot("inprogress");
    }

    /**
     * Switches to the completed questions page.
     *
     * @throws IOException if the completed page cannot be loaded
     */
    @FXML
    private void toCompleted() throws IOException {
        App.setRoot("completed");
    }

    /**
     * Switches to the account page.
     *
     * @throws IOException if the account page cannot be loaded
     */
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
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            App.logoutToHome();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}