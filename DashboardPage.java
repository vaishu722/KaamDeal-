package com.runtime.view;

import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class DashboardPage {

    private String role;
    private String userName;
    private Stage primaryStage;

    public void setRole(String role) {
        this.role = role;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void start() throws Exception {
        double screenWidth = Screen.getPrimary().getVisualBounds().getWidth();
        double screenHeight = Screen.getPrimary().getVisualBounds().getHeight();

        Text welcomeText = new Text("👋 Welcome");
        welcomeText.setFont(Font.font("Arial", screenHeight * 0.08));
        welcomeText.setFill(Color.WHITE);
        welcomeText.setStyle("-fx-font-weight: bold; -fx-effect: dropshadow(gaussian, black, 6, 0.6, 0, 2);");

        Text dashboardText = new Text("Worker Dashboard - Work Seeker");
        dashboardText.setFont(Font.font("Segoe UI", screenHeight * 0.035));
        dashboardText.setFill(Color.LIGHTYELLOW);
        dashboardText.setStyle("-fx-font-weight: bold;");

        VBox titleBox = new VBox(10, welcomeText, dashboardText);
        titleBox.setAlignment(Pos.CENTER);

        StackPane welcomePane = new StackPane(titleBox);
        welcomePane.setAlignment(Pos.TOP_CENTER);
        welcomePane.setPadding(new Insets(80, 0, 30, 0));

        fadeIn(welcomeText, 1000);
        slideDown(welcomeText, 0, 30, 1000);
        fadeIn(dashboardText, 1400);
        slideDown(dashboardText, 0, 20, 1400);

        double buttonDiameter = screenHeight * 0.35;

        Button viewJobsButton = createCircularAnimatedButton("View\nJobs", "#38b000", buttonDiameter);
        Button applyJobButton = createCircularAnimatedButton("Apply\nJob", "#ff6f61", buttonDiameter);
        Button appliedJobsButton = createCircularAnimatedButton("Applied\nJobs", "#f4a261", buttonDiameter);

        HBox buttonRow = new HBox(100, viewJobsButton, applyJobButton, appliedJobsButton);
        buttonRow.setAlignment(Pos.CENTER);

        VBox centerButtons = new VBox(60, buttonRow);
        centerButtons.setAlignment(Pos.CENTER);

        fadeIn(centerButtons, 1200);
        slideDown(centerButtons, 0, 20, 1200);

        VBox glassOverlay = new VBox(welcomePane, centerButtons);
        glassOverlay.setAlignment(Pos.TOP_CENTER);
        glassOverlay.setSpacing(30);
        glassOverlay.setPadding(new Insets(20));
        glassOverlay.setMaxWidth(screenWidth * 0.9);
        glassOverlay.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.10);" +
                        "-fx-background-radius: 30;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 12, 0.5, 0, 4);"
        );

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #2c3e50, #3498db);");
        root.setCenter(glassOverlay);

        Button profileRoundBtn = createRoundButton("👤", "#007ACC", "#005F99", 65);
        profileRoundBtn.setOnAction(e -> {
            try {
                ProfileMenuPage page = new ProfileMenuPage();
                page.setRole(role);
                page.setUserName(userName);
                page.setPrimaryStage(primaryStage);
                page.start();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox topRightButtons = new HBox(profileRoundBtn);
        topRightButtons.setAlignment(Pos.TOP_RIGHT);
        topRightButtons.setPadding(new Insets(10, 20, 0, 0));
        root.setTop(topRightButtons);

        Button backRoundBtn = createRoundButton("⏪", "#ff7e5f", "#feb47b", 65);
        backRoundBtn.setOnAction(e -> {
            try {
                WelcomePage welcomePage = new WelcomePage();
                welcomePage.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox bottomLeftBox = new HBox(backRoundBtn);
        bottomLeftBox.setAlignment(Pos.BOTTOM_LEFT);
        bottomLeftBox.setPadding(new Insets(10, 0, 20, 20));
        root.setBottom(bottomLeftBox);

        Scene scene = new Scene(root, screenWidth, screenHeight);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Dashboard");
        primaryStage.show();

        // Button Actions
        viewJobsButton.setOnAction(e -> {
            try {
                ViewJobsPage page = new ViewJobsPage();
                page.setRole(role);
                page.setBackCallback(() -> {
                    try {
                        this.start();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
                page.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        applyJobButton.setOnAction(e -> {
            try {
                ApplyJobPage page = new ApplyJobPage();
                page.setRole(role);
                page.setBackCallback(() -> {
                    try {
                        this.start();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
                page.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        appliedJobsButton.setOnAction(e -> {
            try {
                AppliedJobPage page = new AppliedJobPage();
                page.setRole(role);
                page.setUserName(userName);
                page.setBackCallback(() -> {
                    try {
                        this.start();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
                page.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });
    }

    private Button createCircularAnimatedButton(String text, String color, double size) {
        Button button = new Button(text);
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 26;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 100%;" +
                        "-fx-cursor: hand;" +
                        "-fx-text-alignment: center;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0.6, 0, 3);"
        );
        button.setPrefWidth(size);
        button.setPrefHeight(size);

        ScaleTransition st = new ScaleTransition(Duration.millis(300), button);
        st.setCycleCount(1);
        button.setOnMouseEntered(e -> {
            st.setToX(1.13);
            st.setToY(1.13);
            st.playFromStart();
        });
        button.setOnMouseExited(e -> {
            st.setToX(1.0);
            st.setToY(1.0);
            st.playFromStart();
        });

        return button;
    }

    private Button createRoundButton(String emoji, String startColor, String endColor, double size) {
        Button button = new Button(emoji);
        button.setStyle(
                "-fx-background-color: linear-gradient(" + startColor + ", " + endColor + ");" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 26;" +
                        "-fx-background-radius: 50%;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 6, 0.4, 0, 2);"
        );
        button.setPrefSize(size, size);
        return button;
    }

    private void fadeIn(javafx.scene.Node node, int durationMillis) {
        FadeTransition ft = new FadeTransition(Duration.millis(durationMillis), node);
        ft.setFromValue(0.0);
        ft.setToValue(1.0);
        ft.play();
    }

    private void slideDown(javafx.scene.Node node, int fromY, int toY, int durationMillis) {
        TranslateTransition tt = new TranslateTransition(Duration.millis(durationMillis), node);
        tt.setFromY(fromY);
        tt.setToY(toY);
        tt.play();
    }
}
