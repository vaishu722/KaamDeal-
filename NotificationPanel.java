package com.runtime.view;

import com.runtime.dao.DataStore;
import com.runtime.model.Notification;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class NotificationPanel {

    private String userId;
    private Stage primaryStage;
    private String role;
    private Runnable callback;

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setCallback(Runnable callback) {
        this.callback = callback;
    }

    public void start() throws Exception {
        DataStore dataStore = DataStore.getInstance();
        List<Notification> notifications = dataStore.getNotificationsForUser(userId);

        System.out.println("NotificationPanel: fetched " + notifications.size() + " notifications for user: " + userId);
        for (Notification n : notifications) {
            System.out.println("Notification: " + n.getMessage() + ", read: " + n.isRead() + ", timestamp: " + n.getTimestamp());
        }

        BorderPane root = new BorderPane();
        root.setPadding(new Insets(10));

        // Background color
        root.setStyle("-fx-background-color: #b988aeff;");

        Text title = new Text("Notifications");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");
        root.setTop(title);
        BorderPane.setAlignment(title, Pos.CENTER);

        ListView<String> listView = new ListView<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        for (Notification notification : notifications) {
            String displayText = (notification.isRead() ? "" : "[NEW] ") +
                    notification.getMessage() + " (" + notification.getTimestamp().format(formatter) + ")";
            listView.getItems().add(displayText);
        }

        root.setCenter(listView);

        // Buttons
        Button markReadButton = new Button("Mark All as Read");
        markReadButton.setOnAction(e -> {
            for (Notification notification : notifications) {
                notification.setRead(true);
            }
            listView.getItems().clear();
            for (Notification notification : notifications) {
                String displayText = notification.getMessage() + " (" + notification.getTimestamp().format(formatter) + ")";
                listView.getItems().add(displayText);
            }
        });

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> primaryStage.close());

        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            if (callback != null) {
                callback.run();  // Call the stored back navigation callback
            }
        });

        HBox buttonBox = new HBox(10, markReadButton, backButton, closeButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));
        root.setBottom(buttonBox);

        Scene scene = new Scene(root,
                javafx.stage.Screen.getPrimary().getBounds().getWidth(),
                javafx.stage.Screen.getPrimary().getBounds().getHeight());

        primaryStage.setScene(scene);
        primaryStage.setTitle("Notifications");
        // primaryStage.setFullScreen(true);
        // primaryStage.show();
    }
}
