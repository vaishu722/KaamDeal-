package com.runtime.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.runtime.controller.FirebaseInitializer;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

public class AppliedJobsPage {

    private final Stage primaryStage;
    private final VBox applicationListVBox = new VBox(20);
    private final ComboBox<String> filterCombo = new ComboBox<>();
    private String loggedInUserEmail;
    private String role; // ✅ Added field for role

    public AppliedJobsPage(Stage stage, String email) {
        this.primaryStage = stage;
        this.loggedInUserEmail = email;
    }

    // ✅ Implemented the previously missing method
    public void setRole(String role) {
        this.role = role;
        System.out.println("Role set to: " + role);
    }

    public void show() {
        ScrollPane scrollPane = new ScrollPane(applicationListVBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPadding(new Insets(20));

        filterCombo.getItems().addAll("ALL", "APPLIED", "REJECTED", "ACCEPTED", "CANCELLED");
        filterCombo.setValue("ALL");
        filterCombo.setOnAction(e -> fetchAndDisplayApplications());

        Button backButton = new Button("⬅ Back");
        backButton.setOnAction(e -> primaryStage.setScene(null)); // Replace with your back navigation logic

        HBox topBar = new HBox(20, backButton, new Label("Filter by Status:"), filterCombo);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);

        VBox root = new VBox(20, topBar, scrollPane);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #F0F8FF");

        fetchAndDisplayApplications();

        Scene scene = new Scene(root, javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
        primaryStage.setScene(scene);
        // primaryStage.setFullScreen(true);
    }

    private void fetchAndDisplayApplications() {
        applicationListVBox.getChildren().clear();

        Firestore db = FirebaseInitializer.initialize();
        CollectionReference applicationsRef = db.collection("applications");

        new Thread(() -> {
            ApiFuture<QuerySnapshot> future = applicationsRef.whereEqualTo("userEmail", loggedInUserEmail).get();

            try {
                List<QueryDocumentSnapshot> documents = future.get().getDocuments();
                String filter = filterCombo.getValue();

                List<QueryDocumentSnapshot> filteredDocs = documents.stream()
                        .filter(doc -> {
                            String status = doc.getString("status");
                            return filter.equals("ALL") || (status != null && filter.equalsIgnoreCase(status.trim()));
                        })
                        .collect(Collectors.toList());

                Platform.runLater(() -> {
                    for (QueryDocumentSnapshot doc : filteredDocs) {
                        applicationListVBox.getChildren().add(createApplicationCard(doc));
                    }
                });

            } catch (InterruptedException | ExecutionException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private HBox createApplicationCard(QueryDocumentSnapshot doc) {
        String jobId = doc.getString("jobId");
        String status = doc.getString("status");
        String workType = doc.getString("workType");
        String payment = String.valueOf(doc.get("paymentExpected"));

        Label jobIdLabel = new Label("🆔 Job ID: " + jobId);
        Label statusLabel = new Label("📌 Status: " + status);
        Label typeLabel = new Label("💼 Work Type: " + workType);
        Label payLabel = new Label("💰 Payment: ₹" + payment);

        for (Label label : List.of(jobIdLabel, statusLabel, typeLabel, payLabel)) {
            label.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 16));
            label.setTextFill(Color.web("#4B0082"));
        }

        VBox details = new VBox(jobIdLabel, statusLabel, typeLabel, payLabel);
        details.setSpacing(10);
        details.setPadding(new Insets(15));

        Button cancelBtn = new Button("❌ Cancel Application");
        cancelBtn.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        cancelBtn.setStyle("""
            -fx-background-color: #FF6B6B;
            -fx-text-fill: white;
            -fx-background-radius: 10;
            -fx-cursor: hand;
            -fx-border-color: black;
            -fx-border-width: 2;
        """);

        boolean isApplied = status != null && status.trim().equalsIgnoreCase("APPLIED");
        cancelBtn.setDisable(!isApplied); // Enable only if status is "APPLIED"

        cancelBtn.setOnAction(e -> {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                    "Are you sure you want to cancel this application?",
                    ButtonType.YES, ButtonType.NO);
            confirm.setHeaderText("Confirm Cancellation");
            confirm.showAndWait().ifPresent(response -> {
                if (response == ButtonType.YES) {
                    cancelApplication(doc.getId(), jobId);
                    Alert info = new Alert(Alert.AlertType.INFORMATION, "Application cancelled successfully.");
                    info.setHeaderText(null);
                    info.show();
                }
            });
        });

        VBox buttonBox = new VBox(cancelBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(15));

        HBox card = new HBox(30, details, buttonBox);
        HBox.setHgrow(details, Priority.ALWAYS);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setPadding(new Insets(15));
        card.setStyle("""
            -fx-background-color: #FFF0F5;
            -fx-background-radius: 15;
            -fx-border-radius: 15;
            -fx-border-color: #ddd;
        """);
        card.setEffect(new DropShadow(8, Color.rgb(120, 120, 120, 0.3)));

        return card;
    }

    private void cancelApplication(String applicationId, String jobId) {
        Firestore db = FirebaseInitializer.initialize();
        DocumentReference docRef = db.collection("applications").document(applicationId);

        docRef.update("status", "CANCELLED").addListener(() -> {
            System.out.println("Cancelled application for jobId: " + jobId);
            Platform.runLater(this::fetchAndDisplayApplications);
        }, Runnable::run);
    }
}
