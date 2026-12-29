package com.controllers;

import java.time.LocalDate;

import com.model.Comment;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;

/**
 * Controller for displaying a single comment.
 * Loads comment content, date, likes, dislikes, and writer information
 * into the comment view.
 *
 * @author Alec Williams
 */
public class CommentController {

    @FXML
    private Button btn_replies;

    @FXML
    private Label content_label;

    @FXML
    private Label date_label;

    @FXML
    private Label dislikes_label;

    @FXML
    private Label likes_label;

    @FXML
    private ImageView thumbsDown_image;

    @FXML
    private ImageView thumbsUp_image;

    @FXML
    private Label writer_label;

    /**
     * Loads comment information into the comment display.
     *
     * @param comment the comment to display
     */
    public void loadComments(Comment comment) {
        if (comment.getContent() != null) {
            content_label.setText(comment.getContent());
        }

        if (comment.getDate() != null) {
            date_label.setText(LocalDate.now().toString());
        }

        if (comment.getDislikeCount() >= 0) {
            dislikes_label.setText(String.valueOf(comment.getDislikeCount()));
        }

        if (comment.getLikeCount() >= 0) {
            likes_label.setText(String.valueOf(comment.getLikeCount()));
        }

        writer_label.setText(comment.getWriter().getUsername());
    }
}