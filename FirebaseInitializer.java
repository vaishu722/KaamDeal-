package com.runtime.controller;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import javafx.application.Platform;
import javafx.scene.control.Alert;

import java.io.FileInputStream;
import java.io.InputStream;

public class FirebaseInitializer {
    private static Firestore mockFirestore = null;

    public static void setMockFirestore(Firestore firestore) {
        mockFirestore = firestore;
    }

    public static Firestore initialize() {
        if (mockFirestore != null) {
            return mockFirestore;
        }
        try {
            // Try loading from resources first
            InputStream serviceAccount = FirebaseInitializer.class.getClassLoader()
                .getResourceAsStream("javaproject-cfaf2-firebase-adminsdk-fbsvc-d101004062.json");
            
            if (serviceAccount == null) {
                // Fallback to file system if not found in resources
                serviceAccount = new FileInputStream(
                    "src/main/resources/javaproject-cfaf2-firebase-adminsdk-fbsvc-d101004062.json"
                );
            }

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                    .setProjectId("javaproject-cfaf2")
                    .build();

            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(options);
            }

            return FirestoreClient.getFirestore();

        } catch (Exception e) {
            e.printStackTrace();
            // Show an alert to the user
            Platform.runLater(() -> {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Initialization Error");
                alert.setHeaderText("Failed to connect to database");
                alert.setContentText("Could not initialize Firebase: " + e.getMessage());
                alert.showAndWait();
            });
        }
        return null;
    }

    public static Firestore getDB() {
        return initialize();
    }
}
