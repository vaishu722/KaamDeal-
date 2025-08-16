package com.runtime.view;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class AccountSettingsPage {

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
        Text title = new Text("⚙️ Account Settings");
        title.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 48));
        title.setStyle("-fx-fill: linear-gradient(to right, #ffffff, #ffe0e0);");

        Hyperlink changeAccountLink = createStyledLink("🔄 Change Account");
        changeAccountLink.setOnAction(e -> System.out.println("Change Account clicked"));

        Hyperlink deleteAccountLink = createStyledLink("🗑 Delete Account");
        deleteAccountLink.setOnAction(e -> System.out.println("Delete Account clicked"));

        Hyperlink logoutLink = createStyledLink("🚪 Logout");
        logoutLink.setOnAction(e -> {
            try {
                WelcomePage welcomePage = new WelcomePage();
                welcomePage.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button backButton = createAnimatedButton("⬅ Back");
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

        VBox contentBox = new VBox(30, title, changeAccountLink, deleteAccountLink, logoutLink, backButton);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setPadding(new Insets(60));
        contentBox.setMaxWidth(600);
        contentBox.setStyle("""
            -fx-background-color: rgba(255, 255, 255, 0.1);
            -fx-background-radius: 25;
            -fx-border-radius: 25;
            -fx-border-color: rgba(255, 255, 255, 0.4);
            -fx-border-width: 2;
            -fx-effect: dropshadow(gaussian, rgba(255,255,255,0.3), 20, 0.5, 0, 15);
        """);

        StackPane root = new StackPane(contentBox);
        root.setAlignment(Pos.CENTER);
        root.setStyle("""
            -fx-background-color: linear-gradient(to bottom right, #20002c, #cbb4d4);
        """);

        Scene scene = new Scene(
                root,
                javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight()
        );

        primaryStage.setScene(scene);
        // primaryStage.setTitle("Account Settings");
        // primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private Hyperlink createStyledLink(String text) {
        Hyperlink link = new Hyperlink(text);
        link.setFont(Font.font("Segoe UI", FontWeight.BOLD, 30));
        link.setStyle("""
            -fx-text-fill: white;
            -fx-underline: false;
        """);

        link.setOnMouseEntered(e -> link.setStyle("-fx-text-fill: #ffdf00; -fx-underline: true;"));
        link.setOnMouseExited(e -> link.setStyle("-fx-text-fill: white; -fx-underline: false;"));

        return link;
    }

    private Button createAnimatedButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(250);
        button.setPrefHeight(50);
        button.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
        button.setStyle("""
            -fx-background-color: linear-gradient(to right, #00b09b, #96c93d);
            -fx-text-fill: white;
            -fx-background-radius: 15;
            -fx-cursor: hand;
        """);

        ScaleTransition st = new ScaleTransition(Duration.millis(200), button);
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
