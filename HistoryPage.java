package com.runtime.view;

import com.runtime.dao.DataStore;
import com.runtime.model.Application;
import com.runtime.model.Job;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.List;
import java.util.stream.Collectors;

public class HistoryPage {

    private String role;
    private String userName; // For simplicity, user name to filter history
    private Runnable backCallback;

    public void setRole(String role) {
        this.role = role;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public void start(Stage primaryStage) throws Exception {
        VBox root = new VBox(15);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: white; -fx-background-radius: 15; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 10,0,0,4);");

        Text title = new Text();
        ListView<String> historyList = new ListView<>();
        historyList.setPrefSize(500, 400);

        if ("malak".equalsIgnoreCase(role)) {
            title.setText("Malak Job Posting History");
            title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-fill: #2E8B57;");

            // Show jobs with user info and accept/reject notification status
            Job[] jobs = DataStore.getInstance().getJobs();
            List<Application> applications = DataStore.getInstance().getAllApplications();
            List<String> jobStrings = java.util.Arrays.stream(jobs)
                    .map(job -> {
                        // Find application status for this job by any kamgar
                        String status = applications.stream()
                                .filter(app -> app.getJobId() == job.getJobId())
                                .map(Application::getStatus)
                                .findFirst()
                                .orElse("Pending");
                        return "Job: " + job.toString() + " | Posted by: " + userName + " | Email: user@example.com | Status: " + status;
                    })
                    .collect(Collectors.toList());
            historyList.getItems().addAll(jobStrings);

        } else if ("kamgar".equalsIgnoreCase(role)) {
            title.setText("Kamgar Application History");
            title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-fill: #1E90FF;");

            // Show applications with user info and status
            List<Application> applications = DataStore.getInstance().getAllApplications();
            List<String> appStrings = applications.stream()
                    .filter(app -> app.getKamgarName().equalsIgnoreCase(userName))
                    .map(app -> "Application: " + app.toString() + " | Applicant: " + userName + " | Status: " + app.getStatus())
                    .collect(Collectors.toList());
            historyList.getItems().addAll(appStrings);

        } else {
            title.setText("History");
            historyList.getItems().add("No history available.");
        }

        Button backButton = new Button("Back to Dashboard");
        backButton.setStyle("-fx-background-color: linear-gradient(to right, #ff7e5f, #feb47b); -fx-text-fill: white; -fx-font-weight: bold;");
        backButton.setPrefWidth(200);

        backButton.setOnAction(e -> {
            if (backCallback != null) {
                backCallback.run();
            }
        });

        root.getChildren().addAll(title, historyList, backButton);
        StackPane stackPane = new StackPane();
            stackPane.setStyle("-fx-background-image: url('Assets\\Images\\KD logo1.jpg');"
                + "-fx-background-size: cover; "
                + "-fx-background-position: center center; "
                + "-fx-background-repeat: no-repeat;");
            stackPane.getChildren().add(root);


        // Scene scene = new Scene(root, 600, 500);
        // primaryStage.setScene(scene);
        // primaryStage.setTitle("History");
        // primaryStage.show();
        
        Scene scene = new Scene(root, javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
        primaryStage.setScene(scene);
        primaryStage.setTitle("History");
        // primaryStage.setFullScreen(true);
        // primaryStage.show();
    }
}
