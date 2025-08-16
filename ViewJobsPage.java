package com.runtime.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.runtime.controller.FirebaseInitializer;
import com.runtime.model.Job;
import com.runtime.model.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.List;
import java.util.Map;

public class ViewJobsPage {

    private String role;
    private Runnable backCallback;
    private Stage primaryStage;
    private User currentUser;

    public void setRole(String role) {
        this.role = role;
    }

    public void setCurrentUser(User currentUser) {
        this.currentUser = currentUser;
    }

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;

        // Title
        Text title = new Text("Available Jobs");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 46));
        title.setStyle("-fx-fill: #222222;");

        // Job Grid
        GridPane jobsGrid = new GridPane();
        jobsGrid.setPadding(new Insets(30));
        jobsGrid.setHgap(40);
        jobsGrid.setVgap(40);
        jobsGrid.setAlignment(Pos.TOP_CENTER);

        Firestore db = FirebaseInitializer.initialize();
        ApiFuture<QuerySnapshot> future = db.collection("jobs").get();

        int col = 0, row = 0, serial = 1;

        try {
            List<QueryDocumentSnapshot> documents = future.get().getDocuments();
            for (QueryDocumentSnapshot document : documents) {
                Job job;
                try {
                    job = document.toObject(Job.class);
                    job.setJobId(document.getId());
                } catch (Exception ex) {
                    Map<String, Object> data = document.getData();
                    Job tempJob = new Job();
                    tempJob.setJobId(document.getId());
                    tempJob.setDescription((String) data.get("description"));
                    tempJob.setDuration((String) data.get("duration"));
                    tempJob.setMalakId((String) data.get("malakId"));
                    tempJob.setNumberOfKamgars(((Long) data.getOrDefault("numberOfKamgars", 0L)).intValue());
                    tempJob.setPayment((String) data.get("payment"));
                    tempJob.setStatus((String) data.get("status"));
                    tempJob.setRole((String) data.get("role"));
                    job = tempJob;
                }

                Job finalJob = job;

                VBox jobCard = new VBox(15);
                jobCard.setPadding(new Insets(20));
                jobCard.setAlignment(Pos.TOP_LEFT);
                jobCard.setStyle("""
                        -fx-background-color: #f9f9f9;
                        -fx-background-radius: 16;
                        -fx-border-radius: 16;
                        -fx-border-color: #dddddd;
                        -fx-border-width: 1;
                        -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 8, 0.2, 0, 4);
                        """);
                jobCard.setPrefWidth(360);

                Label jobLabel = new Label(serial + ". " + finalJob.toString());
                jobLabel.setWrapText(true);
                jobLabel.setMaxWidth(320);
                jobLabel.setStyle("-fx-font-size: 14px; -fx-font-family: 'Segoe UI'; -fx-text-fill: #333333;");

                Button applyButton = new Button("Apply");
                applyButton.setPrefWidth(140);
                applyButton.setStyle("""
                        -fx-background-color: #4CAF50;
                        -fx-text-fill: white;
                        -fx-font-weight: bold;
                        -fx-font-size: 14px;
                        -fx-background-radius: 10;
                        """);

                applyButton.setOnMouseEntered(e -> applyButton.setStyle("-fx-background-color: #388E3C; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 10;"));
                applyButton.setOnMouseExited(e -> applyButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 10;"));

                applyButton.setOnAction(e -> {
                    try {
                        ApplyJobPage applyJobPage = new ApplyJobPage();
                        applyJobPage.setRole(role);
                        applyJobPage.setBackCallback(() -> {
                            try {
                                this.start(primaryStage);
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }
                        });
                        applyJobPage.setJobId(finalJob.getJobId());
                        if (currentUser != null && currentUser.getEmail() != null) {
                            applyJobPage.setLoggedInUserEmail(currentUser.getEmail());
                        }
                        applyJobPage.setOwnerEmail(finalJob.getMalakId());
                        applyJobPage.start(primaryStage);
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });

                jobCard.getChildren().addAll(jobLabel, applyButton);
                jobsGrid.add(jobCard, col, row);

                col++;
                serial++;
                if (col == 2) {
                    col = 0;
                    row++;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        ScrollPane scrollPane = new ScrollPane(jobsGrid);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");
        scrollPane.setPadding(new Insets(20));
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        // Back Button
        Button backButton = new Button("Back to Dashboard");
        backButton.setPrefWidth(300);
        backButton.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        backButton.setStyle("""
                -fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b);
                -fx-text-fill: white;
                -fx-background-radius: 12;
                """);

        backButton.setOnMouseEntered(e -> backButton.setStyle("-fx-background-color: linear-gradient(to right, #f857a6, #ff5858); -fx-text-fill: white; -fx-background-radius: 12;"));
        backButton.setOnMouseExited(e -> backButton.setStyle("-fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b); -fx-text-fill: white; -fx-background-radius: 12;"));

        backButton.setOnAction(e -> {
            if (backCallback != null) {
                backCallback.run();
            }
        });

        VBox contentBox = new VBox(40, title, scrollPane, backButton);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setPadding(new Insets(40));
        contentBox.setStyle("-fx-background-color: #f0f4f8;");

        StackPane root = new StackPane(contentBox);
        root.setStyle("-fx-background-color: #e5ecf4;");

        Scene scene = new Scene(root, javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
        primaryStage.setScene(scene);
        // primaryStage.setTitle("View Available Jobs");
        primaryStage.show();
    }
}
