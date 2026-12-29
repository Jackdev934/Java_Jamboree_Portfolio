package com.controllers;

import com.model.Leaderboard;
import com.model.Student;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Controller for displaying user statistics.
 * Updates streak, problems solved, and leaderboard rank for a student.
 *
 * @author Alec Williams
 */
public class StatsController {

    @FXML
    private Label streak_Label;

    @FXML
    private Label problemsSolved_Label;

    @FXML
    private Label rank_Label;

    /**
     * Updates the stats panel with the given student's data.
     *
     * @param student the student whose stats will be displayed
     */
    public void updateStats(Student student) {
        streak_Label.setText(student.getStreak() + "");
        problemsSolved_Label.setText(student.getCompletedQuestion().size() + "");

        Leaderboard leaderboard = Leaderboard.getInstance();
        int rank = leaderboard.getRank(student);

        rank_Label.setText("#" + rank);
    }
}