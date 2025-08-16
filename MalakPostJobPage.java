package com.runtime.view;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class MalakPostJobPage {

    public void show(Stage primaryStage) {
        // Create root layout
        StackPane root = new StackPane();
        
        //  Set background image
        Image backgroundImage = new Image("Assets\\Images\\malakpostjob.jpg"); // Replace with your actual path
        BackgroundImage bgImage = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.DEFAULT,
                new BackgroundSize(100, 100, true, true, true, false)
        );
        root.setBackground(new Background(bgImage));

        //  Example: Add your content container on top of the background
        VBox contentBox = new VBox();
        contentBox.setPadding(new Insets(20));
        contentBox.setSpacing(10);
        // Add more UI elements here like labels, textfields, buttons, etc.
        root.getChildren().add(contentBox);

        // Create scene with full screen size
        Scene scene = new Scene(root,
                Screen.getPrimary().getBounds().getWidth(),
                Screen.getPrimary().getBounds().getHeight());

        primaryStage.setScene(scene);
        primaryStage.setTitle("Malak Post Job");
        // primaryStage.setFullScreen(true);
        // primaryStage.show();
    }
}
