package com.runtime.view;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class ProfileMenuPage {

    private String role;
    private String userName;
    private Stage primaryStage;
    private Runnable backCallback;

    public void setRole(String role) {
        this.role = role;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public void start() throws Exception {
        // Title
        Text title = new Text("👤 Profile Menu");
        title.setFont(Font.font("Arial", 48));
        title.setStyle("-fx-fill: white; -fx-effect: dropshadow(gaussian, black, 4, 0.5, 0, 2);");

        // Main buttons
        Button personalInfoButton = createAnimatedSquareButton("📝 Personal Information");
        personalInfoButton.setOnAction(e -> {
            try {
                PersonalInformationPage personalInfoPage = new PersonalInformationPage();
                personalInfoPage.setUserName(userName);
                personalInfoPage.setRole(role);
                personalInfoPage.setPrimaryStage(primaryStage);
                personalInfoPage.start();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button accountSettingsButton = createAnimatedSquareButton("🔧 Account Settings");
        accountSettingsButton.setOnAction(e -> {
            try {
                AccountSettingsPage accountSettingsPage = new AccountSettingsPage();
                accountSettingsPage.setUserName(userName);
                accountSettingsPage.setRole(role);
                accountSettingsPage.setPrimaryStage(primaryStage);
                accountSettingsPage.start();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // VBox for main content
        VBox mainButtonsBox = new VBox(40, title, personalInfoButton, accountSettingsButton);
        mainButtonsBox.setAlignment(Pos.CENTER);
        mainButtonsBox.setPadding(new Insets(50));

        // Back Button (small, bottom-left)
        Button backButton = createBackButton("⬅️ Back");
        backButton.setOnAction(e -> {
            try {
                if (backCallback != null) {
                    backCallback.run();
                } else {
                    if ("Malak".equalsIgnoreCase(role)) {
                        OwnerDashboardPage ownerDashboardPage = new OwnerDashboardPage();
                        ownerDashboardPage.setRole(role);
                        ownerDashboardPage.setUserName(userName);
                        ownerDashboardPage.setPrimaryStage(primaryStage);
                        ownerDashboardPage.start();
                    } else if ("Kamgar".equalsIgnoreCase(role)) {
                        DashboardPage workerDashboardPage = new DashboardPage();
                        workerDashboardPage.setRole(role);
                        workerDashboardPage.setUserName(userName);
                        workerDashboardPage.setPrimaryStage(primaryStage);
                        workerDashboardPage.start();
                    } else {
                        System.out.println("Unknown role: " + role);
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Bottom area for back button
        HBox bottomLeftBox = new HBox(backButton);
        bottomLeftBox.setAlignment(Pos.BOTTOM_LEFT);
        bottomLeftBox.setPadding(new Insets(20));

        // Root layout
        BorderPane root = new BorderPane();
        root.setCenter(mainButtonsBox);
        root.setBottom(bottomLeftBox);

        // Background image
        Image backgroundImage = new Image("Assets/Images/profile.jpg");
        BackgroundSize backgroundSize = new BackgroundSize(100, 100, true, true, false, true);
        BackgroundImage bgImage = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize
        );
        root.setBackground(new Background(bgImage));

        // Scene
        Scene scene = new Scene(
                root,
                javafx.stage.Screen.getPrimary().getBounds().getWidth(),
                javafx.stage.Screen.getPrimary().getBounds().getHeight()
        );

        primaryStage.setScene(scene);
        // primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    // Square main buttons
    private Button createAnimatedSquareButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(400);
        button.setPrefHeight(400);
        button.setStyle("-fx-background-radius: 30;" +
                "-fx-background-color: linear-gradient(to right, #43cea2, #185a9d);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 22px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 10, 0.3, 0, 4);");

        ScaleTransition st = new ScaleTransition(Duration.millis(200), button);
        button.setOnMouseEntered(e -> {
            st.setToX(1.07);
            st.setToY(1.07);
            st.playFromStart();
        });
        button.setOnMouseExited(e -> {
            st.setToX(1);
            st.setToY(1);
            st.playFromStart();
        });

        return button;
    }

    // Small back button
    private Button createBackButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(120);
        button.setPrefHeight(40);
        button.setStyle("-fx-background-radius: 20;" +
                "-fx-background-color: linear-gradient(to right, #ff6a00, #ee0979);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14px;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 5, 0.3, 0, 2);");

        ScaleTransition st = new ScaleTransition(Duration.millis(150), button);
        button.setOnMouseEntered(e -> {
            st.setToX(1.1);
            st.setToY(1.1);
            st.playFromStart();
        });
        button.setOnMouseExited(e -> {
            st.setToX(1);
            st.setToY(1);
            st.playFromStart();
        });

        return button;
    }
}
