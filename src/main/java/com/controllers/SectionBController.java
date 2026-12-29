package com.controllers;

import java.nio.file.Files;
import java.nio.file.Path;

import com.model.Section;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * Controller for displaying a section inside a question.
 * Shows section title, content, media, and embedded Java code when available.
 *
 * @author Alec Williams
 */
public class SectionBController {
    
    @FXML
    private Label content_label;

    @FXML
    private ImageView media_image;

    @FXML
    private Pane codeDisplay;

    @FXML
    private Label title_label;

    /**
     * Loads section information into the section display.
     * If the section contains a Java file as media, the code is opened and displayed.
     *
     * @param section the section to display
     */
    public void createSection(Section section) {
        if (section.getTitle() != null) {
            title_label.setText(section.getTitle());
        }

        if (section.getContent() != null) {
            content_label.setText(section.getContent());
        }

        if (section.getMedia() != null) {
            openJavaFile(section);
        }
    }

    /**
     * Opens and displays a Java file attached to the section media.
     *
     * @param section the section containing the Java file media
     */
    private void openJavaFile(Section section) {
        String url = section.getMedia().getUrl();

        if (url == null || !url.endsWith(".java")) {
            return;
        }

        try {
            String code = Files.readString(Path.of(url));

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/javajambcoding/codeview.fxml"));
            Parent codeNode = loader.load();

            CodeViewController codeController = loader.getController();
            codeController.setCode(code);

            codeDisplay.getChildren().setAll(codeNode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}