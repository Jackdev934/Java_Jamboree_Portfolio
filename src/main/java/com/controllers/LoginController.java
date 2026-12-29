package com.controllers;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

import com.javajambcoding.App;
import com.model.Application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * Controller for the login and signup page.
 * Handles switching between login/signup tabs, logging in users,
 * and creating new accounts.
 *
 * @author Alec Williams
 */
public class LoginController {

    @FXML
    private AnchorPane loginPane;

    @FXML
    private AnchorPane signupPane;

    @FXML
    private Button loginTabButton;

    @FXML
    private Button signupTabButton;

    @FXML
    private Button btn_login;

    @FXML
    private PasswordField confirmPassword;

    @FXML
    private Button createAccount;

    @FXML
    private DatePicker dobInput;

    @FXML
    private TextField emailInput;

    @FXML
    private Label errorLabel;

    @FXML
    private Label invalidSignLabel;

    @FXML
    private PasswordField password2;

    @FXML
    private PasswordField txt_Password;

    @FXML
    private TextField txt_Username;

    @FXML
    private TextField uscidInput;

    @FXML
    private TextField username2;

    /**
     * Initializes the authentication page.
     * Opens either the login tab or signup tab based on the saved tab index.
     */
    @FXML
    public void initialize() {
        if (App.getAuthTabIndex() == 1) {
            showSignupTab();
        } else {
            showLoginTab();
        }
    }

    /**
     * Displays the login tab and hides the signup tab.
     */
    @FXML
    private void showLoginTab() {
        loginPane.setVisible(true);
        loginPane.setManaged(true);
        signupPane.setVisible(false);
        signupPane.setManaged(false);

        loginTabButton.getStyleClass().removeAll("auth-switch-button", "auth-switch-button-active");
        signupTabButton.getStyleClass().removeAll("auth-switch-button", "auth-switch-button-active");

        loginTabButton.getStyleClass().add("auth-switch-button-active");
        signupTabButton.getStyleClass().add("auth-switch-button");
    }

    /**
     * Displays the signup tab and hides the login tab.
     */
    @FXML
    private void showSignupTab() {
        signupPane.setVisible(true);
        signupPane.setManaged(true);
        loginPane.setVisible(false);
        loginPane.setManaged(false);

        loginTabButton.getStyleClass().removeAll("auth-switch-button", "auth-switch-button-active");
        signupTabButton.getStyleClass().removeAll("auth-switch-button", "auth-switch-button-active");

        loginTabButton.getStyleClass().add("auth-switch-button");
        signupTabButton.getStyleClass().add("auth-switch-button-active");
    }

    /**
     * Attempts to log in the user using the entered username and password.
     * If login is successful, the user is sent to the dashboard.
     *
     * @param event the login button action event
     * @throws IOException if the dashboard page cannot be loaded
     */
    @FXML
    void login(ActionEvent event) throws IOException {
        if (txt_Username == null || txt_Password == null) {
            errorLabel.setVisible(true);
            errorLabel.setText("Login fields are not connected correctly.");
            return;
        }

        String userName = txt_Username.getText().trim();
        String password = txt_Password.getText();

        if (userName.isEmpty() || password.isEmpty()) {
            errorLabel.setVisible(true);
            errorLabel.setText("Please fill in username and password");
            return;
        }

        errorLabel.setVisible(false);

        Application application = Application.getInstance();

        if (application.login(userName, password)) {
            App.setCurrentUserName(userName);
            App.setRoot("dashboard");
        } else {
            errorLabel.setVisible(true);
            errorLabel.setText("Invalid username or password.");
        }
    }

    /**
     * Attempts to create a new account using the signup form.
     * If account creation is successful, the new user is sent to the dashboard.
     *
     * @param event the create account button action event
     * @throws IOException if the dashboard page cannot be loaded
     */
    @FXML
    void createAccount(ActionEvent event) throws IOException {
        if (username2.getText().isEmpty() || password2.getText().isEmpty()
                || confirmPassword.getText().isEmpty() || emailInput.getText().isEmpty()
                || dobInput.getValue() == null || uscidInput.getText().isEmpty()) {
            invalidSignLabel.setVisible(true);
            invalidSignLabel.setText("Please fill out all fields.");
            return;
        }

        String userName = username2.getText().trim();
        String password = password2.getText();
        String confirmedPassword = confirmPassword.getText();
        String email = emailInput.getText().trim();
        String dob = dobInput.getValue().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
        String uscid = uscidInput.getText().trim();

        if (!password.equals(confirmedPassword)) {
            invalidSignLabel.setVisible(true);
            invalidSignLabel.setText("Passwords do not match!");
            return;
        }

        Application application = Application.getInstance();
        boolean created = application.createAccount(userName, password, email, dob, uscid);

        if (created) {
            invalidSignLabel.setVisible(false);
            App.setCurrentUserName(userName);
            App.setRoot("dashboard");
        } else {
            invalidSignLabel.setVisible(true);
            invalidSignLabel.setText("Could not create account. Username may already exist.");
        }
    }
}