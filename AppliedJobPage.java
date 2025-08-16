package com.runtime.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.runtime.controller.FirebaseInitializer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

public class AppliedJobPage {

    private String loggedInUserEmail;
    private Runnable backCallback;

    private VBox applicationListVBox;
    private ComboBox<String> filterCombo;

    public void setLoggedInUserEmail(String loggedInUserEmail) {
        this.loggedInUserEmail = loggedInUserEmail;
    }

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        VBox header = new VBox(10);
        header.setPadding(new Insets(25));
        header.setAlignment(Pos.CENTER);
        header.setStyle("-fx-background-color: linear-gradient(to right, #d3cce3, #e9e4f0);");

        Label title = new Label("📄 My Job Applications");
        title.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, 36));
        title.setTextFill(Color.web("#4B0082"));

        filterCombo = new ComboBox<>();
        filterCombo.getItems().addAll("ALL", "APPLIED", "REJECTED", "ACCEPTED", "CANCELLED");
        filterCombo.setValue("ALL");
        filterCombo.setOnAction(e -> fetchAndDisplayApplications());
        filterCombo.setStyle("-fx-font-size: 16px; -fx-background-color: #f8f8ff; -fx-border-color: #ccc;");

        header.getChildren().addAll(title, filterCombo);

        applicationListVBox = new VBox(15);
        applicationListVBox.setPadding(new Insets(20));
        applicationListVBox.setAlignment(Pos.TOP_CENTER);
        applicationListVBox.setStyle("-fx-background-color: #f5f5f5;");

        ScrollPane scrollPane = new ScrollPane(applicationListVBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");
        scrollPane.setPadding(new Insets(10));

        Button backButton = new Button("⏪ Back");
        backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        backButton.setStyle("""
            -fx-background-color: #9370DB;
            -fx-text-fill: white;
            -fx-padding: 8 16;
            -fx-background-radius: 10;
        """);
        backButton.setOnMouseEntered(e -> backButton.setStyle("""
            -fx-background-color: #7B68EE;
            -fx-text-fill: white;
            -fx-padding: 8 16;
            -fx-background-radius: 10;
        """));
        backButton.setOnMouseExited(e -> backButton.setStyle("""
            -fx-background-color: #9370DB;
            -fx-text-fill: white;
            -fx-padding: 8 16;
            -fx-background-radius: 10;
        """));
        backButton.setOnAction(e -> {
            if (backCallback != null) backCallback.run();
        });

        HBox bottomBox = new HBox(backButton);
        bottomBox.setPadding(new Insets(12));
        bottomBox.setAlignment(Pos.CENTER_LEFT);
        bottomBox.setStyle("-fx-background-color: #f0f0f0;");

        root.setTop(header);
        root.setCenter(scrollPane);
        root.setBottom(bottomBox);

        Scene scene = new Scene(
            root,
            javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight()
        );

        primaryStage.setScene(scene);
        // primaryStage.setTitle("Applied Jobs");
        primaryStage.show();

        fetchAndDisplayApplications();
    }

    private void fetchAndDisplayApplications() {
        applicationListVBox.getChildren().clear();

        Firestore db = FirebaseInitializer.initialize();
        CollectionReference applicationsRef = db.collection("applications");
        ApiFuture<QuerySnapshot> future = applicationsRef.whereEqualTo("userEmail", loggedInUserEmail).get();

        try {
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            String filter = filterCombo.getValue();

            List<QueryDocumentSnapshot> filteredDocs = documents.stream()
                    .filter(doc -> {
                        String status = doc.getString("status");
                        return filter.equals("ALL") || filter.equalsIgnoreCase(status);
                    })
                    .collect(Collectors.toList());

            for (QueryDocumentSnapshot doc : filteredDocs) {
                applicationListVBox.getChildren().add(createApplicationCard(doc));
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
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
    """);

    // Enable only if status is APPLIED (case-insensitive)
    boolean isApplied = "APPLIED".equalsIgnoreCase(status);
    cancelBtn.setDisable(!isApplied);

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
        DocumentReference appRef = db.collection("applications").document(applicationId);
        ApiFuture<WriteResult> future = appRef.update("status", "CANCELLED");

        try {
            future.get();
            sendNotificationToOwner(jobId, "User cancelled their application.");
            fetchAndDisplayApplications();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }

    private void sendNotificationToOwner(String jobId, String message) {
        Firestore db = FirebaseInitializer.initialize();
        DocumentReference jobRef = db.collection("jobs").document(jobId);
        ApiFuture<DocumentSnapshot> future = jobRef.get();

        try {
            DocumentSnapshot snapshot = future.get();
            String ownerEmail = snapshot.getString("ownerEmail");
            if (ownerEmail != null) {
                Map<String, Object> notification = new NotificationBuilder()
                        .recipient(ownerEmail)
                        .message(message)
                        .build();
                db.collection("notifications").add(notification);
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }

    static class NotificationBuilder {
        private final Map<String, Object> map = new HashMap<>();

        NotificationBuilder recipient(String email) {
            map.put("recipientEmail", email);
            return this;
        }

        NotificationBuilder message(String message) {
            map.put("message", message);
            map.put("timestamp", System.currentTimeMillis());
            map.put("read", false);
            return this;
        }

        Map<String, Object> build() {
            return map;
        }
    }

    // Optional helper storage
    private static final List<Map<String, String>> appliedJobs = new ArrayList<>();

    public static void addAppliedJob(String jobTitle, String userName) {
        Map<String, String> jobEntry = new HashMap<>();
        jobEntry.put("jobTitle", jobTitle);
        jobEntry.put("userName", userName);
        appliedJobs.add(jobEntry);
        System.out.println("Applied job stored: " + jobTitle + " by " + userName);
    }

    private String role;
    private String userName;

    public void setRole(String role) {
        this.role = role;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}