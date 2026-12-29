package com.controllers;

import java.net.URL;
import java.util.ResourceBundle;

import com.model.Account;
import com.model.AccountList;
import com.model.Application;
import com.model.Leaderboard;
import com.model.QuestionList;
import com.model.Student;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.layout.Pane;

/**
 * Base controller that provides shared functionality for all controllers.
 * Initializes core application data such as the current user, question list,
 * leaderboard, and account list.
 *
 * Also manages loading of the stats panel for student accounts.
 *
 * @author Alec Williams
 */
public class BaseController implements Initializable {

    protected Application AppInstance;
    protected Account currentUser;
    protected QuestionList questionList;
    protected Leaderboard leaderboard;
    protected AccountList accountList;

    @FXML
    protected Pane StatsPane;

    /**
     * Initializes shared data for all controllers.
     *
     * @param location the location used to resolve relative paths
     * @param resources the resources used for localization
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        AppInstance = Application.getInstance();
        currentUser = AppInstance.getCurrentUser();
        questionList = QuestionList.getInstance();
        accountList = AccountList.getInstance();
        leaderboard = Leaderboard.getInstance();

        AppInstance.initializeLeaderboard();
        statsPane();
    }

    /**
     * Loads the stats panel if the current user is a student.
     * Hides the panel for non-student accounts.
     */
    protected void statsPane() {
        if (StatsPane == null || currentUser == null) {
            return;
        }

        if (!currentUser.getAccountTag().toString().equalsIgnoreCase("student")) {
            StatsPane.setVisible(false);
            StatsPane.setManaged(false);
            return;
        }

        StatsPane.setVisible(true);
        StatsPane.setManaged(true);
        StatsPane.getChildren().clear();

        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/javajambcoding/stats.fxml")
            );

            Node statsNode = loader.load();
            StatsPane.getChildren().add(statsNode);

            StatsController statsController = loader.getController();
            statsController.updateStats((Student) currentUser);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}