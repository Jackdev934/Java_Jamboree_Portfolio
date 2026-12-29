package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

import com.javajambcoding.App;
import com.model.Application;
import com.model.Solution;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class CreateQuestionController extends BaseController implements Initializable {
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        super.initialize(location, resources);

        if (username_label != null && currentUser != null) {
            username_label.setText(currentUser.getUsername());
        }
        handleAddHint();
        addSolutions();
        createQuestion();
    }
    @FXML
    private void addSolutions() {
        VBox solutionBlock = new VBox(5);
        TextField solutionTitle = new TextField();
        solutionTitle.setPromptText("Solution Title");
        TextField solutionDescription = new TextField();
        solutionDescription.setPromptText("Solution Description");
        solutionBlock.getChildren().addAll(solutionTitle, solutionDescription);
        solution_VBox.getChildren().add(solutionBlock);
    }
    @FXML
    private void handleAddHint() {
        TextField hintField = new TextField();
        hint_VBox.getChildren().add(hintField);
    }
    private void createQuestion() {
        ArrayList<String> hints = new ArrayList<>();
        ArrayList<Solution> solutions = new ArrayList<>();
        btn_createQuestion.setOnAction(e -> {
            try {
                for (Node node : hint_VBox.getChildren()) {
                    if (node instanceof TextField) {
                        String text = ((TextField) node).getText();
                        if (!text.isEmpty()) hints.add(text);
                    }
                }
                for (Node node : solution_VBox.getChildren()) {
                    if (node instanceof VBox vbox) {
                        TextField solution_title = (TextField) vbox.getChildren().get(0);
                        TextField solution_description = (TextField) vbox.getChildren().get(1);
                        String solution_T = solution_title.getText();
                        String solution_D = solution_description.getText();
                        System.out.println("TITLE: " + solution_T);
                        System.out.println("DESC: " + solution_D);
                        if (!solution_T.isEmpty() && !solution_D.isEmpty())
                            solutions.add(new Solution(solution_T, solution_D));
                    }
                }
                String title = question_title.getText();
                String content = question_content.getText();
                String time = question_time.getText();
                AppInstance.createQuestion(title, content, time, hints, solutions);
                App.setRoot("allQuestions");
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        });
    }
    @FXML
    private Button btn_Bookmarked;

    @FXML
    private Button btn_Completed;

    @FXML
    private Button btn_Daily;

    @FXML
    private Button btn_InProgress;

    @FXML
    private Button btn_Leaderboard;

    @FXML
    private Button btn_Logout;

    @FXML
    private Button btn_Questions;

    @FXML
    private Button btn_addHint;

    @FXML
    private Button btn_addSolution;

    @FXML
    private Button btn_createQuestion;

    @FXML
    private VBox hint_VBox;

    @FXML
    private TextField question_content;

    @FXML
    private TextField question_time;

    @FXML
    private TextField question_title;

    @FXML
    private VBox solution_VBox;

    @FXML
    private Label username_label;
/**
     * Switches to the all questions page.
     *
     * @throws IOException if the all questions page cannot be loaded
     */
    @FXML
    private void toQuestions() throws IOException {
        App.setRoot("allQuestions");
    }

    @FXML
    private void toDaily() throws IOException {
        App.setRoot("dashboard");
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
