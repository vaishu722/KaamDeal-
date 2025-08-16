package com.runtime.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import com.runtime.dao.DataStore;
import com.runtime.model.Application;

public class KamgarProfilePage {

    private String role;
    private String userName;
    private Runnable backCallback;
    private Stage primaryStage;

    public void setRole(String role) {
        this.role = role;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;

        VBox root = new VBox(20);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);

        Text title = new Text("Kamgar Profile");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        ListView<String> jobListView = new ListView<>();
        jobListView.setPrefSize(500, 300);

        // Populate job list with jobs and their status for this Kamgar
        DataStore dataStore = DataStore.getInstance();
        for (Application app : dataStore.getApplications()) {
            if (app.getKamgarName().equalsIgnoreCase(userName)) {
                String jobInfo = "Job ID: " + app.getJobId() + ", Status: " + app.getStatus();
                if ("ACCEPTED".equalsIgnoreCase(app.getStatus())) {
                    jobInfo += " (Accepted)";
                } else if ("REJECTED".equalsIgnoreCase(app.getStatus())) {
                    jobInfo += " (Rejected)";
                }
                jobListView.getItems().add(jobInfo);
            }
        }

        // Notification panel
        VBox notificationPanel = new VBox(10);
        notificationPanel.setPadding(new Insets(10));
        notificationPanel.setStyle("-fx-border-color: #007ACC; -fx-border-width: 2; -fx-background-color: #E0F7FA;");
        Text notificationTitle = new Text("Notifications");
        notificationTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-fill: #007ACC;");
        notificationPanel.getChildren().add(notificationTitle);

        // Add notifications for accepted/rejected applications
        for (Application app : dataStore.getApplications()) {
            if (app.getKamgarName().equalsIgnoreCase(userName)) {
                if ("ACCEPTED".equalsIgnoreCase(app.getStatus())) {
                    Text notif = new Text("Your application for Job ID " + app.getJobId() + " has been accepted.");
                    notificationPanel.getChildren().add(notif);
                } else if ("REJECTED".equalsIgnoreCase(app.getStatus())) {
                    Text notif = new Text("Your application for Job ID " + app.getJobId() + " has been rejected.");
                    notificationPanel.getChildren().add(notif);
                }
            }
        }

        // Add "Ready to Work" button
        Button readyToWorkButton = new Button("Ready to Work");
        readyToWorkButton.setPrefWidth(200);
        readyToWorkButton.setOnAction(e -> {
            try {
                com.runtime.model.Notification notification = new com.runtime.model.Notification();
                notification.setUserId("owner"); // Assuming "owner" is the userId for owner; adjust as needed
                notification.setMessage(userName + " is ready to work.");
                notification.setRead(false);
                notification.setTimestamp(java.time.LocalDateTime.now());
                dataStore.addNotification(notification);
                readyToWorkButton.setDisable(true);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        notificationPanel.getChildren().add(readyToWorkButton);

        Button historyButton = new Button("History");
        historyButton.setPrefWidth(100);
        historyButton.setOnAction(e -> {
            try {
                HistoryPage historyPage = new HistoryPage();
                historyPage.setRole(role);
                historyPage.setBackCallback(() -> {
                    if (backCallback != null) {
                        backCallback.run();
                    }
                });
                historyPage.start(primaryStage);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Button backButton = new Button("Back");
        backButton.setPrefWidth(100);
        backButton.setOnAction(e -> {
            if (backCallback != null) {
                backCallback.run();
            }
        });

        root.getChildren().addAll(title, jobListView, notificationPanel, historyButton, backButton);

       StackPane backgroundPane = new StackPane();
    backgroundPane.setStyle(
        "-fx-background-image: url('Assets\\Images\\kamgarprofile.jpg');" +
        "-fx-background-size: cover;" +
        "-fx-background-position: center center;" +
        "-fx-background-repeat: no-repeat;"
    );
    backgroundPane.getChildren().add(root);

    // Scene scene = new Scene(backgroundPane, 600, 600);
    // primaryStage.setScene(scene);
    // primaryStage.setTitle("Kamgar Profile");
    // primaryStage.show();
    
        Scene scene = new Scene(backgroundPane, javafx.stage.Screen.getPrimary().getBounds().getWidth(), javafx.stage.Screen.getPrimary().getBounds().getHeight());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Kamgar Profile");
        // primaryStage.setFullScreen(true);
        // primaryStage.show();
}
}
