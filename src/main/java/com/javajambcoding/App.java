package com.javajambcoding;

import java.io.IOException;

import com.model.Question;
import com.model.Solution;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main JavaFX application class for Java Jamboree.
 * Manages scene loading, navigation, and currently selected user/question/solution data.
 *
 * @author Alec Williams
 */
public class App extends Application {

    private static Scene scene;
    private static String currentUserName = "";
    private static int authTabIndex = 0;
    private static Question currentQuestion;
    private static Solution currentSolution;

    /**
     * Starts the JavaFX application and loads the home screen.
     *
     * @param stage the main application window
     * @throws IOException if the home screen FXML cannot be loaded
     */
    @Override
    public void start(Stage stage) throws IOException {
        
        scene = new Scene(loadFXML("homescreen"), 1280, 720);
        stage.setScene(scene);
        stage.setTitle("Java Jamboree");
        stage.show();
    }

    /**
     * Changes the current root scene to the given FXML page.
     *
     * @param fxml the name of the FXML file to load
     * @throws IOException if the FXML file cannot be loaded
     */
    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Sets the currently selected question.
     *
     * @param question the question to store
     */
    public static void setCurrentQuestion(Question question) {
        currentQuestion = question;
    }

    /**
     * Gets the currently selected question.
     *
     * @return the current question
     */
    public static Question getCurrentQuestion() {
        return currentQuestion;
    }

    /**
     * Sets the currently selected solution.
     *
     * @param solution the solution to store
     */
    public static void setCurrentSolution(Solution solution) {
        currentSolution = solution;
    }

    /**
     * Gets the currently selected solution.
     *
     * @return the current solution
     */
    public static Solution getCurrentSolution() {
        return currentSolution;
    }

    /**
     * Sets the username of the current user.
     *
     * @param userName the current user's username
     */
    public static void setCurrentUserName(String userName) {
        currentUserName = userName;
    }

    /**
     * Gets the username of the current user.
     *
     * @return the current user's username
     */
    public static String getCurrentUserName() {
        return currentUserName;
    }

    /**
     * Opens the login page with the login tab selected.
     *
     * @throws IOException if the login page cannot be loaded
     */
    public static void openLoginPage() throws IOException {
        authTabIndex = 0;
        setRoot("login");
    }

    /**
     * Opens the login page with the signup tab selected.
     *
     * @throws IOException if the login page cannot be loaded
     */
    public static void openSignupPage() throws IOException {
        authTabIndex = 1;
        setRoot("login");
    }

    /**
     * Gets the current authentication tab index.
     *
     * @return 0 for login tab, 1 for signup tab
     */
    public static int getAuthTabIndex() {
        return authTabIndex;
    }

    /**
     * Logs the user out and returns the application to the home screen.
     *
     * @throws IOException if the home screen cannot be loaded
     */
    public static void logoutToHome() throws IOException {
        currentUserName = "";
        currentQuestion = null;
        currentSolution = null;
        authTabIndex = 0;
        setRoot("homescreen");
    }

    /**
     * Loads an FXML file from the resources folder.
     *
     * @param fxml the name of the FXML file without the extension
     * @return the loaded FXML root node
     * @throws IOException if the FXML file cannot be loaded
     */
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    /**
     * Main method that launches the JavaFX application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch();
    }
}