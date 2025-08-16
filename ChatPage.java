package com.runtime.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class ChatPage {

    private String role;
    private String userName;
    private Stage primaryStage;
    private Runnable backCallback;

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void start() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Chat display area
        TextArea chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        root.setCenter(chatArea);

        // Input field
        TextField inputField = new TextField();
        inputField.setPromptText("Type your message here...");
        inputField.setPrefWidth(400);

        // Send button
        Button sendButton = new Button("Send");
        sendButton.setOnAction(e -> {
            String message = inputField.getText().trim();
            if (!message.isEmpty()) {
                chatArea.appendText(userName + ": " + message + "\n");
                inputField.clear();
                // TODO: Implement sending message to others if needed
            }
        });

        HBox inputBox = new HBox(10, inputField, sendButton);
        inputBox.setAlignment(Pos.CENTER);
        inputBox.setPadding(new Insets(10, 0, 0, 0));

        // Back button
        Button backButton = new Button("Back");
        backButton.setStyle("-fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b); -fx-text-fill: white; -fx-font-weight: bold;");
        backButton.setPrefWidth(200);
        backButton.setOnAction(e -> {
            if (backCallback != null) {
                backCallback.run();
            }
        });

        VBox bottomBox = new VBox(10, inputBox, backButton);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(10));
        root.setBottom(bottomBox);

        Scene scene = new Scene(
            root,
            Screen.getPrimary().getBounds().getWidth(),
            Screen.getPrimary().getBounds().getHeight()
        );

        primaryStage.setScene(scene);
        primaryStage.setTitle("Chat Page");
        // primaryStage.setFullScreen(true);
        // primaryStage.show();
    }
}
