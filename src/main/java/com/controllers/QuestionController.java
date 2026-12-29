package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ResourceBundle;

import com.javajambcoding.App;
import com.model.Application;
import com.model.Comment;
import com.model.Question;
import com.model.Section;
import com.model.Solution;
import com.model.Student;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * Controller for the current question page.
 * Displays the selected question's prompt, title, difficulty, sections,
 * main solutions, comments, and bookmark state.
 *
 * @author Alec Williams
 */
public class QuestionController extends BaseController implements Initializable {

    @FXML
    private Pane sections;

    @FXML
    private Label difficulty_label;

    @FXML
    private ImageView account_Image;

    @FXML
    private ImageView bookmarkImage;

    @FXML
    private Button btn_Account;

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
    private Button btn_Bookmark;

    @FXML
    private Button btn_commentSubmit;

    @FXML
    private Button btn_solutionSubmit;

    @FXML
    private Label description_label;

    @FXML
    private Pane comment_pane;

    @FXML
    private Pane stats_pane;

    @FXML
    private ImageView problemsSolved_Image;

    @FXML
    private Pane solution_container;

    @FXML
    private Label problemsSolved_Label;

    @FXML
    private Label questionTitle_label;

    @FXML
    private TextField comment_description;

    @FXML
    private ImageView rank_Image;

    @FXML
    private Label rank_Label;

    @FXML
    private Pane section_pane;

    @FXML
    private Pane commentsPane;

    @FXML
    private VBox commentsVBox;

    @FXML
    private Pane solutions_pane;

    @FXML
    private ImageView streak_Image;

    @FXML
    private Label streak_Label;

    @FXML
    private Label username_label;

    private Image outlineIcon;

    private Image filledIcon;

    @FXML
    private Pane user_solution_pane;
    @FXML
    private CodeViewController codeViewController;
    /**
     * Initializes the current question page.
     * Loads shared controller data, displays the username, fills the page
     * with the selected question's information, and updates the bookmark icon.
     *
     * @param url the location used to resolve relative paths
     * @param rb the resources used for localization
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        super.initialize(url, rb);
        loadBookmarkIcons();

        if (currentUser != null && username_label != null) {
            username_label.setText(currentUser.getUsername());
        }

        if (App.getCurrentQuestion() != null) {
            description_label.setText(App.getCurrentQuestion().getPrompt());
            questionTitle_label.setText(App.getCurrentQuestion().getTitle());

            if (App.getCurrentQuestion().getDifficulty() != null) {
                difficulty_label.setText(App.getCurrentQuestion().getDifficulty().toString());
            } else {
                difficulty_label.setText("N/A");
            }

            solution_container.setPrefHeight(45 * App.getCurrentQuestion().getMainSolutions().size() + 70);
            solutions_pane.setPrefSize(740, 45 * App.getCurrentQuestion().getMainSolutions().size());
            try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/javajambcoding/stats.fxml")
            );

            Node statsNode = loader.load();
            stats_pane.getChildren().add(statsNode);
            StatsController statsController = loader.getController();
            statsController.updateStats((Student)currentUser);
            } catch (Exception e) {
                e.printStackTrace();
            }


            updateBookmarkButton();
            displaySections();
            displayMainSolutions();
            displayComments();
            submitSolution();
            submitComment();
            generateCodeArea();
        }
    }
    private void generateCodeArea() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/javajambcoding/codeview.fxml"));
            Node codeViewNode = loader.load();
            codeViewController = loader.getController();
            codeViewController.setCode("");
            user_solution_pane.getChildren().add(codeViewNode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    /**
     * Loads the outline and filled bookmark icons from the resources folder.
     */
    private void loadBookmarkIcons() {
        try {
            outlineIcon = new Image(getClass()
                    .getResource("/com/javajambcoding/images/bookmark_outline.png")
                    .toExternalForm());

            filledIcon = new Image(getClass()
                    .getResource("/com/javajambcoding/images/bookmark_filled.png")
                    .toExternalForm());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates the bookmark icon to show whether the current question is bookmarked.
     */
    private void updateBookmarkButton() {
        if (currentUser == null || App.getCurrentQuestion() == null || bookmarkImage == null) {
            return;
        }

        if (currentUser.getBookmarked().contains(App.getCurrentQuestion())) {
            bookmarkImage.setImage(filledIcon);
        } else {
            bookmarkImage.setImage(outlineIcon);
        }
    }

    /**
     * Adds or removes the current question from the user's bookmarked questions.
     */
    @FXML
    private void toggleBookmark() {
        if (currentUser == null || App.getCurrentQuestion() == null) {
            return;
        }

        Question currentQuestion = App.getCurrentQuestion();

        if (currentUser.getBookmarked().contains(currentQuestion)) {
            currentUser.getBookmarked().remove(currentQuestion);
        } else {
            currentUser.getBookmarked().add(currentQuestion);
        }

        updateBookmarkButton();
    }

    /**
     * Sets up the comment submit button to add a comment to the current question.
     */
    private void submitComment() {
        btn_commentSubmit.setOnAction(e -> {
            try {
                String description = comment_description.getText().trim();
                AppInstance.addComment(App.getCurrentQuestion(), description);
                displayComments();
                comment_description.clear();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    /**
     * Sets up the solution submit button to mark the current question as completed.
     */
    private void submitSolution() {
        btn_solutionSubmit.setOnAction(e -> {
            try {
                Question currQuestion = App.getCurrentQuestion();
                if (currQuestion == null) {
                    System.out.println("No current question selected.");
                    return;
                }
                // get text from CodeView
                String code = codeViewController.getCurrentCode();
                System.out.println("codeViewController = " + codeViewController);
                if (code == null || code.trim().isEmpty()) {
                    System.out.println("No code entered.");
                    return;
                }
                currQuestion.addSolution("User Solution", code);
                AppInstance.saveQuestions();
                if (!currentUser.getCompletedQuestion().contains(currQuestion)) {
                    currentUser.getCompletedQuestion().add(currQuestion);
                }
                if (currentUser.getInProgressQuestion().contains(currQuestion)) {
                    currentUser.getInProgressQuestion().remove(currQuestion);
                }
                ((Student) currentUser).updateStreak(LocalDate.now());
                statsPane();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    /**
     * Displays the comments for the current question.
     * Each comment is loaded using the comment FXML and CommentController.
     */
    private void displayComments() {
        if (commentsVBox == null || App.getCurrentQuestion() == null) {
            return;
        }

        commentsVBox.getChildren().clear();

        List<Comment> comments = new ArrayList<>(App.getCurrentQuestion().getComments());
        Collections.reverse(comments);

        for (Comment comment : comments) {
            if (comment == null) {
                continue;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/javajambcoding/comment.fxml"));

            try {
                Node commentNode = loader.load();
                CommentController commentController = loader.getController();
                commentController.loadComments(comment);
                commentsVBox.getChildren().add(commentNode);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Displays all sections for the current question.
     * Each section is loaded using the section FXML and SectionBController.
     */
    private void displaySections() {
        if (sections == null || App.getCurrentQuestion() == null) {
            return;
        }

        sections.getChildren().clear();

        for (Section section : App.getCurrentQuestion().getSections()) {
            if (section == null) {
                continue;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/javajambcoding/sectionB.fxml"));

            try {
                Node sectionNode = loader.load();
                SectionBController sectionController = loader.getController();
                sectionController.createSection(section);
                sections.getChildren().add(sectionNode);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Displays the main solutions for the current question.
     * Each solution is shown as a clickable row that opens the selected solution.
     */
    private void displayMainSolutions() {
        if (solutions_pane == null || App.getCurrentQuestion() == null) {
            return;
        }

        solutions_pane.getChildren().clear();

        for (Solution solution : App.getCurrentQuestion().getMainSolutions()) {
            Pane rowPane = new Pane();
            rowPane.setPrefWidth(solutions_pane.getPrefWidth());
            rowPane.setPrefHeight(45);
            rowPane.getStyleClass().add("solution-row");

            Label title = new Label(solution.getTitle() != null ? solution.getTitle() : "Untitled");
            title.setLayoutX(30);
            title.setLayoutY(12);
            title.getStyleClass().add("solution-cell-text");

            rowPane.getChildren().add(title);
            solutions_pane.getChildren().add(rowPane);

            rowPane.setOnMouseClicked(e -> {
                try {
                    App.setCurrentSolution(solution);
                    App.setRoot("solution");
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });
        }
    }

    /**
     * Logs out the current user and returns to the home screen.
     *
     * @param event the logout button action event
     */
    @FXML
    void logout(ActionEvent event) {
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

    /**
     * Switches to the account page.
     *
     * @param event the account button action event
     * @throws IOException if the account page cannot be loaded
     */
    @FXML
    void toAccount(ActionEvent event) throws IOException {
        App.setRoot("account");
    }

    /**
     * Switches to the bookmarked questions page.
     *
     * @param event the bookmarked button action event
     * @throws IOException if the bookmarked page cannot be loaded
     */
    @FXML
    void toBookmarked(ActionEvent event) throws IOException {
        App.setRoot("bookmarked");
    }

    /**
     * Switches to the completed questions page.
     *
     * @param event the completed button action event
     * @throws IOException if the completed page cannot be loaded
     */
    @FXML
    void toCompleted(ActionEvent event) throws IOException {
        App.setRoot("completed");
    }

    /**
     * Switches to the daily dashboard page.
     *
     * @param event the daily button action event
     * @throws IOException if the dashboard page cannot be loaded
     */
    @FXML
    void toDaily(ActionEvent event) throws IOException {
        App.setRoot("dashboard");
    }

    /**
     * Switches to the in-progress questions page.
     *
     * @param event the in-progress button action event
     * @throws IOException if the in-progress page cannot be loaded
     */
    @FXML
    void toInProgress(ActionEvent event) throws IOException {
        App.setRoot("inprogress");
    }

    /**
     * Switches to the leaderboard page.
     *
     * @param event the leaderboard button action event
     * @throws IOException if the leaderboard page cannot be loaded
     */
    @FXML
    void toLeaderboard(ActionEvent event) throws IOException {
        App.setRoot("leaderboard");
    }

    /**
     * Switches to the all questions page.
     *
     * @param event the questions button action event
     * @throws IOException if the all questions page cannot be loaded
     */
    @FXML
    void toQuestions(ActionEvent event) throws IOException {
        App.setRoot("allQuestions");
    }
}