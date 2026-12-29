package com.controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.javajambcoding.App;
import com.model.Application;
import com.model.Section;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

/**
 * Controller for the solution page.
 * Displays the selected solution, including its description and sections.
 *
 * @author Alec Williams
 */
public class SolutionController extends BaseController implements Initializable {
    
    /**
     * Initializes the solution page.
     * Displays the solution title, description, and sections.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        super.initialize(url, rb);

        if (currentUser != null && username_label != null) {
            username_label.setText(currentUser.getUsername());
        }

        if (App.getCurrentSolution() != null) {
            description_label.setText(App.getCurrentSolution().getDescription());
            questionTitle_label.setText(App.getCurrentSolution().getTitle());
            displaySections();
        }
    }

    /**
     * Displays all sections for the current solution.
     */
    private void displaySections() {
        if (section_vbox == null || App.getCurrentSolution() == null) {
            return;
        }

        section_vbox.getChildren().clear();

        for (Section section : App.getCurrentSolution().getSections()) {
            if (section == null) {
                continue;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/javajambcoding/sectionB.fxml"));
            try {
                Node sectionNode = loader.load();
                SectionBController sectionController = loader.getController();
                sectionController.createSection(section);
                section_vbox.getChildren().add(sectionNode);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML private Pane StatsPane;
    @FXML private ImageView account_Image;
    @FXML private ImageView bookmark_image;
    @FXML private Button btn_Account;
    @FXML private Button btn_Bookmarked;
    @FXML private Button btn_Completed;
    @FXML private Button btn_Daily;
    @FXML private Button btn_InProgress;
    @FXML private Button btn_Leaderboard;
    @FXML private Button btn_Logout;
    @FXML private Button btn_Back;
    @FXML private Button btn_Questions;
    @FXML private Label description_label;
    @FXML private GridPane grid_Comments;
    @FXML private ImageView problemsSolved_Image;
    @FXML private Label problemsSolved_Label;
    @FXML private Label questionTitle_label;
    @FXML private ImageView rank_Image;
    @FXML private Label rank_Label;
    @FXML private VBox section_vbox;
    @FXML private Pane sideQuestionPane;
    @FXML private ImageView streak_Image;
    @FXML private Label streak_Label;
    @FXML private Label username_label;

    /**
     * Logs out the current user and returns to the home screen.
     */
    @FXML
    void logout(ActionEvent event) {
        try {
            Application.getInstance().logout();
            App.logoutToHome();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void toAccount(ActionEvent event) {
        try { App.setRoot("account"); } catch (IOException e) { e.printStackTrace(); }
    }

    @FXML
    void toBookmarked(ActionEvent event) {
        try { App.setRoot("bookmarked"); } catch (IOException e) { e.printStackTrace(); }
    }

    @FXML
    void toCompleted(ActionEvent event) {
        try { App.setRoot("completed"); } catch (IOException e) { e.printStackTrace(); }
    }

    @FXML
    void toDaily(ActionEvent event) {
        try { App.setRoot("dashboard"); } catch (IOException e) { e.printStackTrace(); }
    }

    @FXML
    void toInProgress(ActionEvent event) {
        try { App.setRoot("inprogress"); } catch (IOException e) { e.printStackTrace(); }
    }

    @FXML
    void toLeaderboard(ActionEvent event) {
        try { App.setRoot("leaderboard"); } catch (IOException e) { e.printStackTrace(); }
    }

    @FXML
    void toQuestions(ActionEvent event) {
        try { App.setRoot("allQuestions"); } catch (IOException e) { e.printStackTrace(); }
    }

    /**
     * Returns to the previous question page.
     */
    @FXML
    void toBack(ActionEvent event) {
        try {
            App.setRoot("currentQuestion");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}