package com.runtime.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class WelcomePage extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Text Title
        Text welcomeText = new Text("Welcome to KaamDeal");
        Text welcomeText1 = new Text("Connecting Worker With the Local Job Providers!!");
        welcomeText.setFont(Font.font("Arial",FontWeight.BOLD, 60));
        welcomeText.setFill(Color.IVORY);
        welcomeText1.setFont(Font.font("Italic",FontWeight.BOLD, 45));
        welcomeText1.setFill(Color.BURLYWOOD);

        // Buttons
        Button workerButton = new Button("WORKER");
        Button ownerButton = new Button("OWNER");

        // Update button size
        workerButton.setPrefWidth(300);
        workerButton.setPrefHeight(70);
        ownerButton.setPrefWidth(300);
        ownerButton.setPrefHeight(70);

        // Update button style to dark brown background with white text and bold font
        String darkBrownStyle = "-fx-background-color: #f89d52ff; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 20; -fx-background-radius: 10;";
        workerButton.setStyle(darkBrownStyle);
        ownerButton.setStyle(darkBrownStyle);

        // VBox for content
        VBox contentBox = new VBox(40, welcomeText,welcomeText1, workerButton, ownerButton);
        contentBox.setAlignment(Pos.CENTER);

        // Background Image
        Image bgImage = new Image("Assets\\Images\\welcome.jpg.jpg");
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setPreserveRatio(false);
        bgImageView.setFitWidth(javafx.stage.Screen.getPrimary().getBounds().getWidth());
        bgImageView.setFitHeight(javafx.stage.Screen.getPrimary().getBounds().getHeight());

        // StackPane to hold background + content
        StackPane root = new StackPane(bgImageView, contentBox);

        // Add animation to buttons
        workerButton.setStyle(workerButton.getStyle() + "; -fx-cursor: hand;");
        ownerButton.setStyle(ownerButton.getStyle() + "; -fx-cursor: hand;");

        // Add smooth scale and shadow glow animation on hover
        workerButton.setOnMouseEntered(e -> {
            workerButton.setScaleX(1.1);
            workerButton.setScaleY(1.1);
            workerButton.setEffect(new javafx.scene.effect.DropShadow(20, Color.BROWN));
        });
        workerButton.setOnMouseExited(e -> {
            workerButton.setScaleX(1.0);
            workerButton.setScaleY(1.0);
            workerButton.setEffect(null);
        });

        ownerButton.setOnMouseEntered(e -> {
            ownerButton.setScaleX(1.1);
            ownerButton.setScaleY(1.1);
            ownerButton.setEffect(new javafx.scene.effect.DropShadow(20, Color.BROWN));
        });
        ownerButton.setOnMouseExited(e -> {
            ownerButton.setScaleX(1.0);
            ownerButton.setScaleY(1.0);
            ownerButton.setEffect(null);
        });

        // Button Actions
        workerButton.setOnAction(event -> {
            try {
                page1 page1Instance = new page1();
                page1Instance.setRole("kamgar");
                page1Instance.start(primaryStage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        ownerButton.setOnAction(event -> {
            try {
                page1 page1Instance = new page1();
                page1Instance.setRole("malak");
                page1Instance.start(primaryStage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        //  Scene and Stage Setup
          Scene scene = new Scene(root, javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
       
        primaryStage.setScene(scene);
        primaryStage.setTitle("Welcome");
        // primaryStage.setFullScreen(true);
        primaryStage.show();
    }
}
