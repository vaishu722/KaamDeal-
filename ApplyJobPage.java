package com.runtime.view;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.runtime.dao.DataStore;
import com.runtime.model.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import com.runtime.controller.FirebaseInitializer;


import java.util.HashMap;
import java.util.Map;

public class ApplyJobPage {

    private String role;
    private Runnable backCallback;
    private String loggedInUserEmail;
    private String jobId;
    private String ownerEmail;
    private String jobTitle;
    private String userName;

    public void setRole(String role) { this.role = role; }
    public void setBackCallback(Runnable backCallback) { this.backCallback = backCallback; }
    public void setLoggedInUserEmail(String loggedInUserEmail) { this.loggedInUserEmail = loggedInUserEmail; }
    public void setJobId(String jobId) { this.jobId = jobId; }
    public void setOwnerEmail(String ownerEmail) { this.ownerEmail = ownerEmail; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public void setUserName(String userName) { this.userName = userName; }

    public void start(Stage primaryStage) {
        Text title = new Text("Apply for Job");
        title.setStyle("-fx-font-size: 32px; -fx-font-weight: bold;");
        title.setFill(Color.WHITE);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(15);
        formGrid.setVgap(12);
        formGrid.setPadding(new Insets(20));
        formGrid.setAlignment(Pos.CENTER);

        TextField nameField = new TextField();
        TextField mobileField = new TextField();
        TextField ageField = new TextField();
        ComboBox<String> genderCombo = new ComboBox<>();
        genderCombo.getItems().addAll("Male", "Female", "Other");
        TextField workTypeField = new TextField();
        TextField paymentField = new TextField();

        TextField[] fields = { nameField, mobileField, ageField, workTypeField, paymentField };
        for (TextField field : fields) {
            field.setPrefWidth(300);
            field.setMaxWidth(Double.MAX_VALUE);
        }
        genderCombo.setPrefWidth(300);
        genderCombo.setMaxWidth(Double.MAX_VALUE);

        Label[] labels = {
            new Label("Name:"), new Label("Mobile:"), new Label("Age:"),
            new Label("Gender:"), new Label("Work Type:"), new Label("Payment (per day/hr):")
        };
        for (Label label : labels) {
            label.setStyle("-fx-font-weight: bold; -fx-text-fill: white;");
        }

        formGrid.add(labels[0], 0, 0); formGrid.add(nameField, 1, 0);
        formGrid.add(labels[1], 0, 1); formGrid.add(mobileField, 1, 1);
        formGrid.add(labels[2], 0, 2); formGrid.add(ageField, 1, 2);
        formGrid.add(labels[3], 0, 3); formGrid.add(genderCombo, 1, 3);
        formGrid.add(labels[4], 0, 4); formGrid.add(workTypeField, 1, 4);
        formGrid.add(labels[5], 0, 5); formGrid.add(paymentField, 1, 5);

        Button applyButton = new Button("Apply");
        Button backButton = new Button("Back");
        applyButton.setPrefWidth(250);
        backButton.setPrefWidth(250);

        applyButton.setStyle("""
                -fx-background-color: #4CAF50;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-background-radius: 10;
                -fx-font-size: 15px;
                """);

        backButton.setStyle("""
                -fx-background-color: #f44336;
                -fx-text-fill: white;
                -fx-font-weight: bold;
                -fx-background-radius: 10;
                -fx-font-size: 15px;
                """);

        applyButton.setOnAction(e -> {
            Firestore firestore = FirebaseInitializer.initialize();

            String name = nameField.getText();
            String mobile = mobileField.getText();
            String ageStr = ageField.getText();
            String gender = genderCombo.getValue();
            String workType = workTypeField.getText();
            String paymentStr = paymentField.getText();

            int age = 0;
            double payment = 0.0;
            try { age = Integer.parseInt(ageStr); } catch (NumberFormatException ignored) {}
            try { payment = Double.parseDouble(paymentStr); } catch (NumberFormatException ignored) {}

            Application application = new Application(jobId, loggedInUserEmail, name, name, mobile, age, gender, workType, payment);
            DataStore.getInstance().addApplication(application);

            if (firestore != null) {
                Map<String, Object> applicationData = new HashMap<>();
                applicationData.put("name", name);
                applicationData.put("mobile", mobile);
                applicationData.put("age", age);
                applicationData.put("gender", gender);
                applicationData.put("workType", workType);
                applicationData.put("paymentExpected", payment);
                applicationData.put("role", role);
                applicationData.put("status", "APPLIED");
                applicationData.put("timestamp", System.currentTimeMillis());
                applicationData.put("userEmail", loggedInUserEmail);
                applicationData.put("isApplied", true);
                applicationData.put("jobId", jobId);

                try {
                    ApiFuture<DocumentReference> future = firestore.collection("applications").add(applicationData);
                    future.get();

                    Map<String, Object> notification = new HashMap<>();
                    notification.put("recipientEmail", ownerEmail);
                    notification.put("message", loggedInUserEmail + " applied for your job.");
                    notification.put("timestamp", System.currentTimeMillis());
                    notification.put("read", false);
                    firestore.collection("notifications").add(notification);

                    AppliedJobPage.addAppliedJob(jobTitle, userName);

                    new Alert(Alert.AlertType.INFORMATION, "Application submitted successfully!").show();

                    AppliedJobPage appliedJobPage = new AppliedJobPage();
                    appliedJobPage.setLoggedInUserEmail(loggedInUserEmail);
                    appliedJobPage.setBackCallback(backCallback);
                    Stage stage = (Stage) applyButton.getScene().getWindow();
                    appliedJobPage.start(stage);

                    if (backCallback != null) backCallback.run();
                } catch (Exception ex) {
                    ex.printStackTrace();
                    new Alert(Alert.AlertType.ERROR, "Error submitting application.").show();
                }
            } else {
                if (backCallback != null) backCallback.run();
            }
        });

        backButton.setOnAction(e -> {
            if (backCallback != null) backCallback.run();
        });

        VBox formBox = new VBox(30, title, formGrid, applyButton, backButton);
        formBox.setAlignment(Pos.CENTER);
        formBox.setPadding(new Insets(40));
        formBox.setMaxWidth(600);
        formBox.setMaxHeight(750);
        formBox.setStyle("""
                -fx-background-color: rgba(0, 0, 0, 0.65);
                -fx-background-radius: 25;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.7), 20, 0.5, 0, 10);
                """);

        StackPane root = new StackPane();
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));

        Image bgImg = new Image("/Assets/Images/joba.jpg");
        BackgroundImage bgImage = new BackgroundImage(
                bgImg,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, true)
        );
        root.setBackground(new Background(bgImage));
        root.getChildren().add(formBox);

        Scene scene = new Scene(root,
                javafx.stage.Screen.getPrimary().getBounds().getWidth(),
                javafx.stage.Screen.getPrimary().getBounds().getHeight());

        primaryStage.setScene(scene);
        // primaryStage.setTitle("Apply for Job");
        primaryStage.show();
    }

    public static void addAppliedJob(String jobTitle, String userName) {
        System.out.println("Applied job stored: " + jobTitle + " by " + userName);
    }
}
