package com.runtime.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import com.runtime.controller.FirebaseInitializer;
import com.runtime.model.Job;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class ViewPostedJobsPage {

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

    public void setBackCallback(Runnable callback) {
        this.backCallback = callback;
    }

    public void start() {
        VBox jobListContainer = new VBox(25);
        jobListContainer.setPadding(new Insets(30));
        jobListContainer.setAlignment(Pos.TOP_CENTER);

        Text title = new Text("📋 Your Posted Jobs");
        title.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-fill: #2c3e50;");
        jobListContainer.getChildren().add(title);

        ScrollPane scrollPane = new ScrollPane(jobListContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent;");
        scrollPane.setPadding(new Insets(10));
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        fetchPostedJobs(jobListContainer); // fetch using correct username

        Button backButton = new Button("🔙 Back");
        backButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
        backButton.setOnAction(e -> {
            if (backCallback != null) backCallback.run();
        });

        VBox root = new VBox(20, scrollPane, backButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #f9fbff, #d6e6f2);");

        Scene scene = new Scene(root, 1000, 700);
        primaryStage.setScene(scene);
        // primaryStage.setTitle("📋 View Posted Jobs");
        primaryStage.setFullScreen(true);
        primaryStage.show(); // Show stage
    }

    private void fetchPostedJobs(VBox container) {
        Firestore db = FirebaseInitializer.getDB();
        CollectionReference jobsRef = db.collection("jobs");

        if (userName == null || userName.isEmpty()) {
            System.err.println("UserName not set. Aborting job fetch.");
            return;
        }

        ApiFuture<QuerySnapshot> query = jobsRef.whereEqualTo("postedBy", userName).get();

        try {
            List<QueryDocumentSnapshot> documents = query.get().getDocuments();
            System.out.println("==============Document============== " + documents);

            if (documents.isEmpty()) {
                Text emptyText = new Text("❌ You haven't posted any jobs yet.");
                emptyText.setStyle("-fx-font-size: 18px; -fx-font-style: italic; -fx-fill: gray;");
                container.getChildren().add(emptyText);
                return;
            }

            for (QueryDocumentSnapshot doc : documents) {
                Job job = new Job();
                job.setRole((String) doc.get("role"));
                job.setDescription((String) doc.get("description"));
                job.setDuration((String) doc.get("duration"));
                job.setNumberOfKamgars(((Long) doc.get("numberOfKamgars")).intValue());
                job.setTimestamp((Long) doc.get("timestamp"));
                job.setPostedBy((String) doc.get("postedBy"));

                VBox jobCard = createJobCard(job);
                container.getChildren().add(jobCard);
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }

    private VBox createJobCard(Job job) {
        VBox box = new VBox(10);
        box.setPadding(new Insets(20));
        box.setSpacing(10);
        box.setAlignment(Pos.TOP_LEFT);
        box.setMaxWidth(850);
        box.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-border-radius: 15; " +
                "-fx-border-color: #d1d1d1; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 10, 0, 0, 4);");

        Text role = new Text("🧰 Role: " + job.getRole());
        Text desc = new Text("📄 Description: " + job.getDescription());
        Text duration = new Text("🕒 Duration: " + job.getDuration());
        Text count = new Text("👥 Required Kamgars: " + job.getNumberOfKamgars());

        String formattedDate = new SimpleDateFormat("dd MMM yyyy, hh:mm a")
                .format(new Date(job.getTimestamp()));
        Text postedOn = new Text("📅 Posted on: " + formattedDate);

        role.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #2d3436;");
        desc.setStyle("-fx-font-size: 15px;");
        duration.setStyle("-fx-font-size: 15px;");
        count.setStyle("-fx-font-size: 15px;");
        postedOn.setStyle("-fx-font-size: 14px; -fx-font-style: italic; -fx-fill: gray;");

        box.getChildren().addAll(role, desc, duration, count, postedOn);

        return box;
    }
}
