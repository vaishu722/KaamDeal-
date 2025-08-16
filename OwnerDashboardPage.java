package com.runtime.view;

import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class OwnerDashboardPage {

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

    public void start() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: linear-gradient(to right, #1f4037, #99f2c8);");

        // Top Profile Button
        Button profileButton = createRoundButton("👤", "#007ACC", "#005F99", 120);
        profileButton.setOnAction(e -> {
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

        HBox topRightButtons = new HBox(profileButton);
        topRightButtons.setAlignment(Pos.TOP_RIGHT);
        topRightButtons.setPadding(new Insets(10, 20, 0, 0));
        root.setTop(topRightButtons);

        // Center Content
        VBox contentBox = new VBox(50);
        contentBox.setAlignment(Pos.CENTER);

        Text welcomeText = new Text("🎉 Welcome");
        welcomeText.setFont(Font.font("Arial", 60));
        welcomeText.setFill(Color.WHITE);
        welcomeText.setEffect(new DropShadow());
        applyTextAnimation(welcomeText);

        Label label = new Label("👑 OWNER Dashboard - Work Provider");
        label.setStyle("-fx-font-size: 40px; -fx-font-weight: bold; -fx-text-fill: white;");
        label.setEffect(new DropShadow());

        HBox circularButtons = new HBox(100);
        circularButtons.setAlignment(Pos.CENTER);

        Button postJobButton = createFullCircularButton("📤", "#80e9dd", "#96c93d", "Post\nJob");
        postJobButton.setOnAction(e -> {
            try {
               PostJobPage postJobPage = new PostJobPage();
               postJobPage.setPrimaryStage(primaryStage);
               postJobPage.setUserName(userName); // ✅ SET IT HERE
               postJobPage.setBackCallback(() -> start());
               postJobPage.start();

             

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button viewPostedJobsButton = createFullCircularButton("📋", "#f7971e", "#ffd200", "Posted\nJobs");
        viewPostedJobsButton.setOnAction(e -> {
            try {
                ViewPostedJobsPage viewPostedJobsPage = new ViewPostedJobsPage();
                viewPostedJobsPage.setRole(role);
                viewPostedJobsPage.setUserName(userName);
                viewPostedJobsPage.setPrimaryStage(primaryStage);
                viewPostedJobsPage.setBackCallback(() -> start());
                viewPostedJobsPage.start();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button viewApplicationsButton = createFullCircularButton("📨", "#ff512f", "#dd2476", "Applications");
        viewApplicationsButton.setOnAction(e -> {
            try {
                ViewApplicationsPage viewApplicationsPage = new ViewApplicationsPage();
                viewApplicationsPage.setUserName(userName);
                viewApplicationsPage.setBackCallback(() -> start());
                viewApplicationsPage.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        circularButtons.getChildren().addAll(postJobButton, viewPostedJobsButton, viewApplicationsButton);
        contentBox.getChildren().addAll(welcomeText, label, circularButtons);
        root.setCenter(contentBox);

        // Bottom Back Button
        Button backButton = createRoundButton("⏪", "#ff7e5f", "#feb47b", 120);
        backButton.setOnAction(e -> {
            try {
                WelcomePage welcomePage = new WelcomePage();
                welcomePage.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox bottomLeftBox = new HBox(backButton);
        bottomLeftBox.setAlignment(Pos.BOTTOM_LEFT);
        bottomLeftBox.setPadding(new Insets(10, 0, 20, 20));
        root.setBottom(bottomLeftBox);

        Scene scene = new Scene(root, Screen.getPrimary().getBounds().getWidth(), Screen.getPrimary().getBounds().getHeight());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Owner Dashboard");
    }

    private Button createFullCircularButton(String emoji, String color1, String color2, String labelText) {
        Button button = new Button(emoji + "\n" + labelText);
        button.setPrefSize(260, 260);
        button.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, " + color1 + ", " + color2 + ");" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 30px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 200;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.5), 12, 0.7, 0, 3);"
        );
        button.setWrapText(true);
        addHoverAnimation(button);
        animateButtonText(button);
        return button;
    }

    private Button createRoundButton(String emoji, String color1, String color2, double size) {
        Button button = new Button(emoji);
        button.setPrefSize(size, size);
        button.setStyle(
                "-fx-background-color: linear-gradient(to right, " + color1 + ", " + color2 + ");" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 34px;" +
                        "-fx-background-radius: 100;" +
                        "-fx-cursor: hand;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 8, 0.7, 0, 2);"
        );
        addHoverAnimation(button);
        animateButtonText(button);
        return button;
    }

    private void addHoverAnimation(Button button) {
        ScaleTransition st = new ScaleTransition(Duration.millis(200), button);
        st.setToX(1.12);
        st.setToY(1.12);

        ScaleTransition stBack = new ScaleTransition(Duration.millis(200), button);
        stBack.setToX(1.0);
        stBack.setToY(1.0);

        button.setOnMouseEntered(e -> st.playFromStart());
        button.setOnMouseExited(e -> stBack.playFromStart());
    }

    private void applyTextAnimation(Text text) {
        ScaleTransition scale = new ScaleTransition(Duration.seconds(1), text);
        scale.setFromX(1.0);
        scale.setFromY(1.0);
        scale.setToX(1.1);
        scale.setToY(1.1);
        scale.setAutoReverse(true);
        scale.setCycleCount(ScaleTransition.INDEFINITE);
        scale.play();
    }

    private void animateButtonText(Button button) {
        TranslateTransition tt = new TranslateTransition(Duration.seconds(1), button);
        tt.setFromY(0);
        tt.setToY(-5);
        tt.setAutoReverse(true);
        tt.setCycleCount(TranslateTransition.INDEFINITE);
        tt.play();
    }
}
