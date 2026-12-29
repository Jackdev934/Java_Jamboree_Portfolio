package com.controllers;

import java.io.IOException;

import com.javajambcoding.App;

import javafx.fxml.FXML;

/**
 * Controller for the home page.
 * Handles navigation to the login and signup pages.
 *
 * @author Alec Williams
 */
public class HomeController {

    /**
     * Opens the login page.
     *
     * @throws IOException if the login page cannot be loaded
     */
    @FXML
    private void goToLogin() throws IOException {
        App.openLoginPage();
    }

    /**
     * Opens the signup page.
     *
     * @throws IOException if the signup page cannot be loaded
     */
    @FXML
    private void goToSignup() throws IOException {
        App.openSignupPage();
    }
}