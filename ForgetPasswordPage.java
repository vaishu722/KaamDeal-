package com.runtime.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class ForgetPasswordPage extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Text forgetPasswordText = new Text("Forget Password");
        forgetPasswordText.setStyle("-fx-font-size: 45; -fx-font-weight: bold;");

        javafx.scene.control.TextField numberField = new javafx.scene.control.TextField();
        numberField.setPromptText("Enter your registered number");
        numberField.setMaxWidth(300);

        javafx.scene.control.PasswordField newPasswordField = new javafx.scene.control.PasswordField();
        newPasswordField.setPromptText("Enter new password");
        newPasswordField.setMaxWidth(300);

        javafx.scene.control.PasswordField confirmPasswordField = new javafx.scene.control.PasswordField();
        confirmPasswordField.setPromptText("Confirm new password");
        confirmPasswordField.setMaxWidth(300);

        Button resetButton = new Button("Reset Password");
        resetButton.setStyle("-fx-background-color: linear-gradient(to right, #4facfe, #00f2fe); -fx-text-fill: white; -fx-font-weight: bold;");
        resetButton.setMaxWidth(250);
        resetButton.setMaxHeight(250);

        Button backButton = new Button("Back to Login");
        backButton.setStyle("-fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b); -fx-text-fill: white; -fx-font-weight: bold;");
        backButton.setMaxWidth(250);
        backButton.setMaxHeight(250);

        backButton.setOnAction(event -> {
            try {
                page1 loginPage = new page1();
                loginPage.start(primaryStage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
         backButton.setOnMouseEntered(e -> {
            backButton.setScaleX(1.05);
            backButton.setScaleY(1.05);
            backButton.setEffect(new javafx.scene.effect.DropShadow(15, Color.BROWN));
        });
        backButton.setOnMouseExited(e -> {
            backButton.setScaleX(1.0);
            backButton.setScaleY(1.0);
            backButton.setEffect(null);
        });

        resetButton.setOnAction(event -> {
            // Here you can add logic to verify number and reset password
            // For now, just print to console
            System.out.println("Number: " + numberField.getText());
            System.out.println("New Password: " + newPasswordField.getText());
            System.out.println("Confirm Password: " + confirmPasswordField.getText());
        });
          resetButton.setOnMouseEntered(e -> {
            resetButton.setScaleX(1.05);
            resetButton.setScaleY(1.05);
            resetButton.setEffect(new javafx.scene.effect.DropShadow(15, Color.BROWN));
        });
        resetButton.setOnMouseExited(e -> {
            resetButton.setScaleX(1.0);
            resetButton.setScaleY(1.0);
            resetButton.setEffect(null);
        });

        
        VBox formBox = new VBox(25, forgetPasswordText, numberField, newPasswordField, confirmPasswordField, resetButton, backButton);
        formBox.setPadding(new Insets(30));
        formBox.setAlignment(Pos.CENTER);
        formBox.setPrefWidth(450);
        formBox.setPrefHeight(550);
        formBox.setMaxWidth(450);
        formBox.setMaxHeight(550);
        formBox.setMinWidth(450);
        formBox.setMinHeight(550);
        // prevents it from stretching too much
        formBox.setStyle(
                "-fx-background-color: rgba(205, 183, 201, 0.85);" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 10, 0, 0, 5);"
        );

        // StackPane as root with full background color
        Image backgroundImage = new Image("Assets\\Images\\forget2.jpg"); // <-- Replace with actual path if needed
        
        BackgroundSize backgroundSize = new BackgroundSize(
                BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true);

        BackgroundImage bgImage = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize
        );

        // Create the root StackPane and set its background
        StackPane root = new StackPane();
        root.setBackground(new Background(bgImage));

        // Add the VBox (form) to the StackPane
        root.getChildren().add(formBox);

        Scene scene = new Scene(
                root,
                javafx.stage.Screen.getPrimary().getBounds().getWidth(),
                javafx.stage.Screen.getPrimary().getBounds().getHeight()
        );

        primaryStage.setScene(scene);
        primaryStage.setTitle("Forget Password Page");
        // primaryStage.setFullScreen(true);
        // primaryStage.show();
    }
}