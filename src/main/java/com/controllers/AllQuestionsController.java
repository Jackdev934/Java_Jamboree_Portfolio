package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.javajambcoding.App;
import com.model.Application;
import com.model.Permission;
import com.model.Question;
import com.model.Status;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

/**
 * Controller for the all questions page.
 * Displays questions based on user permissions and handles navigation
 * and question selection.
 *
 * Students only see published questions, while editors/admins can see all.
 *
 * @author Alec Williams
 */
public class AllQuestionsController extends BaseController implements Initializable {

    @FXML
    private GridPane grid_All;

    @FXML
    private Button btn_createQuestion;

    @FXML
    private Label username_label;

    /**
     * Initializes the page by setting the username label
     * and displaying all visible questions.
     *
     * @param location the location used to resolve relative paths
     * @param resources the resources used for localization
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        super.initialize(location, resources);

        if (username_label != null && currentUser != null) {
            username_label.setText(currentUser.getUsername());
        }

        if (currentUser != null && currentUser.getAccountTag() != Permission.STUDENT) {
            btn_createQuestion.setVisible(true);
        } else if (btn_createQuestion != null) {
            btn_createQuestion.setVisible(false);
        }

        displayAllQuestions();
    }

    /**
     * Displays all questions available to the current user.
     * Each question is displayed as a clickable row that opens the question.
     */
    private void displayAllQuestions() {
        if (grid_All == null) {
            return;
        }

        grid_All.getChildren().clear();

        ArrayList<Question> questions = getVisibleQuestionsForCurrentUser();

        int row = 0;
        for (Question q : questions) {
            Pane rowPane = new Pane();
            rowPane.setPrefWidth(900);
            rowPane.setPrefHeight(48);
            rowPane.getStyleClass().add("question-row");

            Label status = new Label(getUserStatus(q));
            status.setLayoutX(40);
            status.setLayoutY(15);
            status.setPrefWidth(120);
            status.getStyleClass().add("question-cell-text");

            Label title = new Label(q.getTitle() != null ? q.getTitle() : "Untitled");
            title.setLayoutX(180);
            title.setLayoutY(15);
            title.setPrefWidth(350);
            title.getStyleClass().add("question-cell-text");

            Label difficulty = new Label(q.getDifficulty() != null ? q.getDifficulty().toString() : "N/A");
            difficulty.setLayoutX(620);
            difficulty.setLayoutY(15);
            difficulty.setPrefWidth(100);
            difficulty.getStyleClass().add("question-cell-text");

            Label category = new Label(getPrimaryType(q));
            category.setLayoutX(760);
            category.setLayoutY(15);
            category.setPrefWidth(160);
            category.getStyleClass().add("question-cell-text");

            rowPane.getChildren().addAll(status, title, difficulty, category);

            rowPane.setOnMouseClicked(e -> {
                try {
                    addToInProgressIfNeeded(q);
                    App.setCurrentQuestion(q);
                    Application.getInstance().openQuestion(q);
                    App.setRoot("currentQuestion");
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });

            grid_All.add(rowPane, 0, row, 5, 1);
            row++;
        }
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

    /**
     * Returns the list of questions visible to the current user.
     * Students only see published questions.
     *
     * @return list of visible questions
     */
    private ArrayList<Question> getVisibleQuestionsForCurrentUser() {
        ArrayList<Question> visibleQuestions = new ArrayList<>();

        if (currentUser == null) {
            return visibleQuestions;
        }

        if (currentUser.getAccountTag() == Permission.STUDENT) {
            for (Question q : questionList.getQuestions()) {
                if (q != null && q.getStatus() == Status.PUBLISHED) {
                    visibleQuestions.add(q);
                }
            }
        } else {
            visibleQuestions.addAll(questionList.getQuestions());
        }

        return visibleQuestions;
    }

    /**
     * Gets the primary category/type of a question.
     *
     * @param q the question
     * @return the first type or "N/A" if none exists
     */
    private String getPrimaryType(Question q) {
        if (q != null && q.getTypes() != null && !q.getTypes().isEmpty() && q.getTypes().get(0) != null) {
            return q.getTypes().get(0).toString();
        }
        return "N/A";
    }

    /**
     * Determines the user's status for a given question.
     *
     * @param q the question
     * @return status string (Completed, In Progress, Bookmarked, or Not Started)
     */
    private String getUserStatus(Question q) {
        if (currentUser == null || q == null || q.getId() == null) {
            return "N/A";
        }

        if (currentUser.getCompletedQuestion() != null
                && currentUser.getCompletedQuestion().stream()
                        .anyMatch(question -> question != null
                                && question.getId() != null
                                && question.getId().equals(q.getId()))) {
            return "Completed";
        }

        if (currentUser.getInProgressQuestion() != null
                && currentUser.getInProgressQuestion().stream()
                        .anyMatch(question -> question != null
                                && question.getId() != null
                                && question.getId().equals(q.getId()))) {
            return "In Progress";
        }

        if (currentUser.getBookmarked() != null
                && currentUser.getBookmarked().stream()
                        .anyMatch(question -> question != null
                                && question.getId() != null
                                && question.getId().equals(q.getId()))) {
            return "Bookmarked";
        }

        return "Not Started";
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
     * Switches to the create question page.
     *
     * @throws IOException if the create question page cannot be loaded
     */
    @FXML
    private void toCreate() throws IOException {
        App.setRoot("createQuestion");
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