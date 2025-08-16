package com.runtime.view;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class PersonalInformationPage {

    private String userName;
    private String role;
    private Stage primaryStage;

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void start() throws Exception {
        // Title
        Text title = new Text("👤 Personal Information");
        title.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 48));
        title.setFill(Color.web("#4B4453"));

        // Avatar
        ImageView avatar = new ImageView(new Image("file:resources/avatar.png"));
        avatar.setFitWidth(120);
        avatar.setFitHeight(120);
        avatar.setClip(new Circle(60, 60, 60));

        // Info Labels
        Label gmailLabel = createAnimatedLabel("📧 Gmail ID: " + userName);
        Label roleLabel = createAnimatedLabel("👔 Role: " + (role.equalsIgnoreCase("malak") ? "Owner" : "Worker"));
        Label mobileLabel = createAnimatedLabel("📱 Mobile No: 123-456-7890");

        // Buttons
        Button backButton = createAnimatedButton("⬅ Back");
        Button editButton = createAnimatedButton("✏️ Edit");

        backButton.setOnAction(e -> {
            try {
                ProfileMenuPage profileMenuPage = new ProfileMenuPage();
                profileMenuPage.setRole(role);
                profileMenuPage.setUserName(userName);
                profileMenuPage.setPrimaryStage(primaryStage);
                profileMenuPage.start();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        editButton.setOnAction(e -> showEditDialog());

        HBox buttonBox = new HBox(20, backButton, editButton);
        buttonBox.setAlignment(Pos.CENTER);

        VBox infoBox = new VBox(25, title, avatar, gmailLabel, roleLabel, mobileLabel, buttonBox);
        infoBox.setAlignment(Pos.CENTER);
        infoBox.setPadding(new Insets(50));
        infoBox.setMaxWidth(500);
        infoBox.setStyle("""
            -fx-background-color: rgba(255, 255, 255, 0.95);
            -fx-background-radius: 20;
            -fx-border-radius: 20;
            -fx-border-color: #D3CCE3;
            -fx-border-width: 2;
        """);

        StackPane rootPane = new StackPane(infoBox);
        rootPane.setStyle("""
            -fx-background-color: linear-gradient(to bottom right, #F8F6F0, #ECE4F0, #F2F2F2);
        """);

        StackPane.setAlignment(infoBox, Pos.CENTER);
        StackPane.setMargin(infoBox, new Insets(80, 0, 80, 0));

        Scene scene = new Scene(rootPane,
                javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());

        FadeTransition fadeIn = new FadeTransition(Duration.millis(1000), infoBox);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        ScaleTransition pulse = new ScaleTransition(Duration.seconds(3), infoBox);
        pulse.setFromX(1);
        pulse.setFromY(1);
        pulse.setToX(1.01);
        pulse.setToY(1.01);
        pulse.setCycleCount(ScaleTransition.INDEFINITE);
        pulse.setAutoReverse(true);
        pulse.play();

         
        primaryStage.setScene(scene);
        // primaryStage.setTitle("Personal Information");
        //  primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private Label createAnimatedLabel(String text) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 32));
        label.setStyle("-fx-text-fill: #2E2E2E;");

        FadeTransition ft = new FadeTransition(Duration.seconds(1.5), label);
        ft.setFromValue(0);
        ft.setToValue(1);
        ft.play();

        return label;
    }

    private Button createAnimatedButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(180);
        button.setPrefHeight(45);
        button.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        button.setStyle("""
            -fx-background-color: linear-gradient(to right, #e0c3fc, #8ec5fc);
            -fx-text-fill: white;
            -fx-background-radius: 14;
            -fx-cursor: hand;
        """);

        ScaleTransition hover = new ScaleTransition(Duration.millis(200), button);
        button.setOnMouseEntered(e -> {
            hover.setToX(1.1);
            hover.setToY(1.1);
            hover.playFromStart();
        });
        button.setOnMouseExited(e -> {
            hover.setToX(1.0);
            hover.setToY(1.0);
            hover.playFromStart();
        });

        return button;
    }

    private void showEditDialog() {
        Alert editAlert = new Alert(Alert.AlertType.INFORMATION);
        editAlert.setTitle("Edit Info");
        editAlert.setHeaderText("Edit feature not yet implemented.");
        editAlert.setContentText("In future, this can open a form to update user details.");
        editAlert.initModality(Modality.APPLICATION_MODAL);
        editAlert.showAndWait();
    }
}
