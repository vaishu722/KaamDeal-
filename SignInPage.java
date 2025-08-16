package com.runtime.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

import com.google.cloud.firestore.Firestore;
import com.runtime.controller.FirebaseInitializer;
import com.runtime.controller.SignUpPage;
import com.runtime.view.page1;

public class SignInPage extends Application {

    private String role;
    SignUpPage signInPage = new SignUpPage();

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Text signInText = new Text("Create Account");
        signInText.setStyle("-fx-font-size: 55; -fx-font-weight: bold;");
        signInText.setFill(Color.web("#2E8B57"));

        TextField nameField = new TextField();
        nameField.setPromptText("Enter Your Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter Your Email");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter Your Password");

        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Confirm Your Password");

        nameField.setPrefWidth(250);
        emailField.setPrefWidth(250);
        passwordField.setPrefWidth(250);
        confirmPasswordField.setPrefWidth(250);

        Button createAccountButton = new Button("Create Account");
        createAccountButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #43e97b, #38f9d7); " +
                "-fx-text-fill: white; -fx-font-weight: bold;"
        );
        createAccountButton.setPrefWidth(350);

        Text validationMessage = new Text();

        Button backButton = new Button("Back to Login");
        backButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b); " +
                "-fx-text-fill: white; -fx-font-weight: bold;"
        );

        backButton.setOnAction(event -> {
            try {
                page1 loginPage = new page1();
                loginPage.setRole(role);
                loginPage.start(primaryStage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        createAccountButton.setOnAction(event -> {
            Firestore db = FirebaseInitializer.initialize();
            try {
                String name = nameField.getText();
                String email = emailField.getText();
                String password = passwordField.getText();
                String confirmPassword = confirmPasswordField.getText();

                if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                    validationMessage.setText("Please fill all fields.");
                    return;
                }

                if (!password.equals(confirmPassword)) {
                    validationMessage.setText("Passwords do not match.");
                    return;
                }

                Map<String, Object> userProfile = new HashMap<>();
                userProfile.put("name", name);
                userProfile.put("email", email);
                userProfile.put("password", password);
                userProfile.put("role", role);
                userProfile.put("createdAt", System.currentTimeMillis());

                db.collection("users").document(email).set(userProfile);

                final String assignedRole = email.endsWith("@owner.com") ? "malak" : "kamgar";

                boolean success = SignUpPage.signUpWithEmailAndPassword(email, password);
                if (success) {
                    boolean profileCreated = SignUpPage.createNewUser(name, email, password, assignedRole);
                    if (!profileCreated) {
                        validationMessage.setText("Failed to create user profile.");
                        return;
                    }

                    validationMessage.setText("Account created successfully! Redirecting to login...");
                    new Thread(() -> {
                        try {
                            Thread.sleep(1500);
                            javafx.application.Platform.runLater(() -> {
                                try {
                                    page1 loginPage = new page1();
                                    loginPage.setRole(assignedRole);
                                    loginPage.start(primaryStage);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            });
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }).start();
                } else {
                    validationMessage.setText("Failed to create account. Please try again.");
                }

            } catch (Exception e) {
                e.printStackTrace();
                validationMessage.setText("An unexpected error occurred. Please try again.");
            }
        });

        VBox formBox = new VBox(15, signInText, nameField, emailField, passwordField, confirmPasswordField, createAccountButton, backButton, validationMessage);
        formBox.setPadding(new Insets(30));
        formBox.setAlignment(Pos.CENTER);
        formBox.setPrefWidth(450);
        formBox.setPrefHeight(550);
        formBox.setMaxWidth(450);
        formBox.setMaxHeight(550);
        formBox.setMinWidth(450);
        formBox.setMinHeight(550);
        formBox.setStyle(
                "-fx-background-color: rgba(205, 183, 201, 0.85);" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 10, 0, 0, 5);"
        );

        StackPane root = new StackPane();
        root.getChildren().add(formBox);

        // ✅ Set background image
        Image backgroundImage = new Image("Assets\\Images\\forget2.jpg"); // <-- Replace with actual path if needed
       
        BackgroundSize backgroundSize = new BackgroundSize(
                BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true
        );
        BackgroundImage bgImage = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize
        );
        root.setBackground(new Background(bgImage));

        Scene scene = new Scene(
                root,
                javafx.stage.Screen.getPrimary().getBounds().getWidth(),
                javafx.stage.Screen.getPrimary().getBounds().getHeight()
        );

        primaryStage.setScene(scene);
        primaryStage.setTitle("Create Account");
        // primaryStage.setFullScreen(true);
        // primaryStage.show();
    }
}
