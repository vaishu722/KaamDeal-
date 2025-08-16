package com.runtime.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.runtime.controller.FirebaseInitializer;
import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.*;
import javafx.scene.paint.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.List;

public class ViewApplicationsPage extends Application {

    private Stage primaryStage;
    private Runnable backCallback;
    private String userName;

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;

        Text title = new Text("📄 View Job Applications");
        title.setFont(Font.font("Verdana", FontWeight.BOLD, 42));
        title.setFill(new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#43cea2")), new Stop(1, Color.web("#185a9d"))));

        VBox applicationsContainer = new VBox(30);
        applicationsContainer.setPadding(new Insets(30));
        applicationsContainer.setAlignment(Pos.TOP_CENTER);
        applicationsContainer.setStyle("-fx-background-color: transparent;");

        Firestore db = FirebaseInitializer.initialize();
        CollectionReference applicationsRef = db.collection("applications");

        ApiFuture<QuerySnapshot> future = applicationsRef.whereEqualTo("status", "APPLIED").get();
        List<QueryDocumentSnapshot> documents = future.get().getDocuments();

        int index = 0;
        for (QueryDocumentSnapshot doc : documents) {
            String name = doc.getString("name");
            String mobile = doc.getString("mobile");
            String gender = doc.getString("gender");
            String workType = doc.getString("workType");

            VBox card = new VBox(12);
            card.setStyle("""
                    -fx-background-color: linear-gradient(to bottom right, #ffffff, #f2f2f2);
                    -fx-padding: 25px;
                    -fx-background-radius: 20;
                    -fx-border-radius: 20;
                    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0.2, 2, 2);
                    -fx-border-color: #dddddd;
                    -fx-border-width: 1px;
                    """);
            card.setMaxWidth(600);
            card.setOnMouseEntered(e -> card.setStyle(card.getStyle() + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 10, 0.3, 4, 4);"));
            card.setOnMouseExited(e -> card.setStyle(card.getStyle().replaceAll("-fx-effect:.*?;", "")));

            Label nameLabel = new Label("👤 User Name: " + name);
            Label mobileLabel = new Label("📞 Mobile No.: " + mobile);
            Label genderLabel = new Label("⚥ Gender: " + gender);
            Label workTypeLabel = new Label("💼 Work Type: " + workType);

            for (Label label : new Label[]{nameLabel, mobileLabel, genderLabel, workTypeLabel}) {
                label.setStyle("-fx-font-size: 16px; -fx-text-fill: #222;");
            }

            HBox buttons = new HBox(15);
            buttons.setAlignment(Pos.CENTER_RIGHT);

            Button acceptButton = new Button("✅ Accept");
            acceptButton.setStyle("""
                    -fx-background-color: #32CD32;
                    -fx-text-fill: white;
                    -fx-font-weight: bold;
                    -fx-background-radius: 8;
                    """);
            addHoverAnimation(acceptButton);

            acceptButton.setOnAction(e -> {
                doc.getReference().update("status", "ACCEPTED");
                sendNotification(doc, "Your application has been accepted.");
                navigateToDashboard();
            });

            Button rejectButton = new Button("❌ Reject");
            rejectButton.setStyle("""
                    -fx-background-color: #FF6347;
                    -fx-text-fill: white;
                    -fx-font-weight: bold;
                    -fx-background-radius: 8;
                    """);
            addHoverAnimation(rejectButton);

            rejectButton.setOnAction(e -> {
                doc.getReference().update("status", "REJECTED");
                sendNotification(doc, "Your application has been rejected.");
                navigateToDashboard();
            });

            buttons.getChildren().addAll(acceptButton, rejectButton);
            card.getChildren().addAll(nameLabel, mobileLabel, genderLabel, workTypeLabel, buttons);

            FadeTransition fade = new FadeTransition(Duration.millis(500), card);
            fade.setFromValue(0);
            fade.setToValue(1);
            fade.setDelay(Duration.millis(index * 120));
            fade.play();

            applicationsContainer.getChildren().add(card);
            index++;
        }

        ScrollPane scrollPane = new ScrollPane(applicationsContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setMaxHeight(600);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        Button backButton = new Button("🔙 Back to Dashboard");
        backButton.setStyle("""
                -fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b);
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-padding: 10px 20px;
                -fx-background-radius: 10;
                """);
        addHoverAnimation(backButton);
        backButton.setOnAction(e -> {
            if (backCallback != null) backCallback.run();
        });

        VBox contentBox = new VBox(30);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(40));
        contentBox.setMaxWidth(800);
        contentBox.setStyle("""
                -fx-background-color: rgba(255, 255, 255, 0.9);
                -fx-background-radius: 25;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 20, 0.1, 4, 4);
                """);

        if (userName != null) {
            Text welcome = new Text("👋 Welcome, " + userName);
            welcome.setStyle("-fx-font-size: 22px; -fx-fill: #2E8B57;");
            contentBox.getChildren().add(welcome);
        }

        contentBox.getChildren().addAll(title, scrollPane, backButton);

        BackgroundImage bgImage = new BackgroundImage(
                new Image("Assets/Images/forget2.jpg"),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, false)
        );

        StackPane root = new StackPane();
        root.setBackground(new Background(bgImage));
        root.getChildren().add(contentBox);
        root.setAlignment(Pos.CENTER);

         Scene scene = new Scene(root, javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
        primaryStage.setScene(scene);
        // primaryStage.setTitle("Welcome");
        // primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    private void sendNotification(QueryDocumentSnapshot doc, String message) {
        try {
            com.runtime.model.Notification notification = new com.runtime.model.Notification();
            String kamgarId = doc.getString("userEmail");
            notification.setUserId(kamgarId);
            notification.setMessage(message);
            notification.setRead(false);
            notification.setTimestamp(java.time.LocalDateTime.now());
            com.runtime.dao.DataStore.getInstance().addNotification(notification);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void navigateToDashboard() {
        try {
            com.runtime.view.OwnerDashboardPage ownerDashboard = new com.runtime.view.OwnerDashboardPage();
            ownerDashboard.setUserName(userName);
            ownerDashboard.setPrimaryStage(primaryStage);
            ownerDashboard.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void addHoverAnimation(Button button) {
        button.setOnMouseEntered(e -> button.setScaleX(1.08));
        button.setOnMouseExited(e -> button.setScaleX(1.0));
        button.setOnMouseEntered(e2 -> button.setScaleY(1.08));
        button.setOnMouseExited(e2 -> button.setScaleY(1.0));
    }
}
