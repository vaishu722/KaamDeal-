package com.runtime.view;

import com.runtime.controller.SignInPageController;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class page1 extends Application {

    private String role;
    private Labeled resultLabel;
    SignInPageController signInPage = new SignInPageController();

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Text userName = new Text();
        Text emailLabel = new Text("Email Address");
        TextField userTextField = new TextField();
        userTextField.setPromptText("Enter Your Email");
        userTextField.setStyle("-fx-min-width: 250;-fx-min-height: 30;-fx-background-radius:15;");
        userTextField.setMaxWidth(550);

        PasswordField passwordField = new PasswordField();
        passwordField.setStyle("-fx-min-width: 250;-fx-min-height: 30;-fx-background-radius:15;");
        passwordField.setPromptText("Enter Your Password");
        passwordField.setPrefWidth(520);

        TextField visiblePasswordField = new TextField();
        visiblePasswordField.setManaged(false);
        visiblePasswordField.setVisible(false);
        visiblePasswordField.setPrefWidth(280);
        visiblePasswordField.textProperty().bindBidirectional(passwordField.textProperty());

        Button toggleButton = new Button("👁");
        toggleButton.setFocusTraversable(false);
        toggleButton.setPrefHeight(30);
        toggleButton.setOnAction(e -> {
            boolean isVisible = visiblePasswordField.isVisible();
            visiblePasswordField.setVisible(!isVisible);
            visiblePasswordField.setManaged(!isVisible);
            passwordField.setVisible(isVisible);
            passwordField.setManaged(isVisible);
        });

        Text instructionText = new Text("Password must start with a capital letter, include a special character, and contain a number.");
        instructionText.setStyle("-fx-font-size: 20; -fx-fill:black;");

        Text validationMessage = new Text();
        validationMessage.setFill(Color.RED);

        VBox formBox = new VBox(15);
        formBox.setPadding(new Insets(30));
        formBox.setAlignment(Pos.CENTER);
        formBox.setMaxWidth(450);
        formBox.setMaxHeight(550);
        formBox.setStyle("-fx-background-color: rgba(255, 255, 255, 0.82); -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0, 0, 0, 0.25), 10, 0, 0, 4);");

        Text title = new Text("Login");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 55));
        title.setFill(Color.BLACK);

        //userTextField.setPrefWidth(320);

        HBox passwordBox = new HBox(5, passwordField, visiblePasswordField, toggleButton);
        passwordBox.setAlignment(Pos.CENTER);

        Button btn1 = new Button("Login");
        btn1.setStyle("-fx-background-color: rgba(77, 240, 164, 1); -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 18; -fx-background-radius: 10; -fx-cursor: hand;");
        btn1.setPrefWidth(320);
        btn1.setOnMouseEntered(e -> {
            btn1.setScaleX(1.05);
            btn1.setScaleY(1.05);
            btn1.setEffect(new javafx.scene.effect.DropShadow(15, Color.BROWN));
        });
        btn1.setOnMouseExited(e -> {
            btn1.setScaleX(1.0);
            btn1.setScaleY(1.0);
            btn1.setEffect(null);
        });

        Button btn2 = new Button("Create Account");
        btn2.setStyle(btn1.getStyle());
        btn2.setPrefWidth(320);
        btn2.setOnMouseEntered(btn1.getOnMouseEntered());
        btn2.setOnMouseExited(btn1.getOnMouseExited());

        Hyperlink forgetPassword = new Hyperlink("Forgot Password?");
        forgetPassword.setFont(Font.font("Arial", 14));
        forgetPassword.setTextFill(Color.BLUE);

        Button backButton = new Button("Back");
        backButton.setStyle("-fx-background-color:  #ff7e5f, #feb47b; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16; -fx-background-radius: 10; -fx-cursor: hand;");
        backButton.setPrefWidth(100);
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
        backButton.setOnAction(event -> {
            try {
                new WelcomePage().start(primaryStage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        formBox.getChildren().addAll(title, userTextField, passwordBox, instructionText, validationMessage, btn1, btn2, forgetPassword, backButton);

        btn1.setOnAction(event -> {
            try {
                String email = userTextField.getText();
                String password = passwordField.getText();
                boolean success = signInPage.signInWithEmailAndPassword(email, password);
                if (success) {
                    com.runtime.dao.DataStore dataStore = com.runtime.dao.DataStore.getInstance();
                    com.runtime.model.User user = dataStore.getUserByEmail(email);
                    if (user == null) {
                        user = new com.runtime.model.User();
                        user.setEmail(email);
                        user.setName(email);
                        user.setRole("kamgar");
                        dataStore.addUserProfile(user);
                    }
                    String effectiveRole = (role != null && !role.isEmpty()) ? role : user.getRole();
if ("malak".equalsIgnoreCase(effectiveRole)) {
    OwnerDashboardPage ownerDashboardPage = new OwnerDashboardPage();
    ownerDashboardPage.setRole(effectiveRole);
    ownerDashboardPage.setUserName(user.getEmail());
    ownerDashboardPage.setPrimaryStage(primaryStage);
    ownerDashboardPage.start();
} else {
                        DashboardPage dashboardPage = new DashboardPage();
                        dashboardPage.setRole(effectiveRole);
                        dashboardPage.setUserName(user.getName());
                        dashboardPage.setPrimaryStage(primaryStage);
                        dashboardPage.start();
                    }
                    validationMessage.setText("");
                } else {
                    validationMessage.setText("Login failed.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        btn2.setOnAction(event -> {
            try {
                SignInPage signInPage = new SignInPage();
                signInPage.setRole(role);
                signInPage.start(primaryStage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        forgetPassword.setOnAction(event -> {
            try {
                new ForgetPasswordPage().start(primaryStage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Image bgImage = new Image("/Assets/Images/login.jpg");
        ImageView bgImageView = new ImageView(bgImage);
        bgImageView.setPreserveRatio(false);
        bgImageView.setFitWidth(javafx.stage.Screen.getPrimary().getBounds().getWidth());
        bgImageView.setFitHeight(javafx.stage.Screen.getPrimary().getBounds().getHeight());

        Hyperlink homeLink = new Hyperlink("Home");
        homeLink.setStyle("-fx-font-size: 16; -fx-text-fill: #4df0a4; -fx-font-weight: bold;");
        homeLink.setOnAction(e -> {
            try {
                new WelcomePage().start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Hyperlink aboutUsLink = new Hyperlink("About Us");
        aboutUsLink.setStyle("-fx-font-size: 16; -fx-text-fill: #4df0a4; -fx-font-weight: bold;");
        aboutUsLink.setOnAction(e -> {
            try {
                AboutUsPage aboutUsPage = new AboutUsPage();
                aboutUsPage.setBackCallback(() -> {
                    try {
                        start(primaryStage);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
                Scene aboutScene = new Scene((Parent) aboutUsPage.getView(), javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
                primaryStage.setScene(aboutScene);
                primaryStage.setTitle("About Us - KaamDeal");
                primaryStage.setFullScreen(true);
                primaryStage.show();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        HBox navLinks = new HBox(20, homeLink, aboutUsLink);
        navLinks.setPadding(new Insets(15));
        navLinks.setAlignment(Pos.CENTER_RIGHT);

        BorderPane mainContent = new BorderPane();
        mainContent.setTop(navLinks);
        BorderPane.setAlignment(navLinks, Pos.TOP_RIGHT);
        mainContent.setCenter(formBox);

        StackPane root = new StackPane();
        root.getChildren().addAll(bgImageView, mainContent);

        Scene scene = new Scene(root, javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
        primaryStage.setScene(scene);
        primaryStage.setTitle("KaamDeal");
        // primaryStage.setFullScreen(true);
         primaryStage.show();
    }
}
