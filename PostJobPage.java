package com.runtime.view;

import com.google.cloud.firestore.Firestore;
import com.runtime.controller.FirebaseInitializer;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.util.HashMap;
import java.util.Map;

public class PostJobPage {

    private Stage primaryStage;
    private String role;
    private String userName;
    private Runnable backCallback;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setBackCallback(Runnable callback) {
        this.backCallback = callback;
    }

    public void start() {
        double screenWidth = Screen.getPrimary().getBounds().getWidth();
        double screenHeight = Screen.getPrimary().getBounds().getHeight();

        Label heading = new Label("📢 Post a New Job");
        heading.setFont(Font.font("Segoe UI", FontWeight.EXTRA_BOLD, screenWidth * 0.03));
        heading.setTextFill(Color.web("#2e86de"));

        GridPane form = new GridPane();
        form.setVgap(25);
        form.setHgap(20);
        form.setPadding(new Insets(30));

        double labelFontSize = screenWidth * 0.014;
        double inputFontSize = screenWidth * 0.013;

        Label roleLabel = createLabel("Role:", labelFontSize);
        TextField roleField = createTextField("e.g. Electrician", inputFontSize);

        Label descriptionLabel = createLabel("Description:", labelFontSize);
        TextArea descriptionArea = new TextArea();
        descriptionArea.setPromptText("Brief job description...");
        descriptionArea.setFont(Font.font("Segoe UI", inputFontSize));
        descriptionArea.setPrefRowCount(4);
        descriptionArea.setWrapText(true);

        Label salaryLabel = createLabel("Salary:", labelFontSize);
        TextField salaryField = createTextField("e.g. ₹10,000/month", inputFontSize);

        Label durationLabel = createLabel("Duration:", labelFontSize);
        TextField durationField = createTextField("e.g. 3 months", inputFontSize);

        Label kamgarsLabel = createLabel("Number of Kamgars:", labelFontSize);
        Spinner<Integer> kamgarSpinner = new Spinner<>(1, 100, 1);
        kamgarSpinner.setEditable(true); // ✅ editable spinner
        kamgarSpinner.setStyle("-fx-font-size: " + inputFontSize + "px;");

        form.add(roleLabel, 0, 0);       form.add(roleField, 1, 0);
        form.add(descriptionLabel, 0, 1);form.add(descriptionArea, 1, 1);
        form.add(salaryLabel, 0, 2);     form.add(salaryField, 1, 2);
        form.add(durationLabel, 0, 3);   form.add(durationField, 1, 3);
        form.add(kamgarsLabel, 0, 4);    form.add(kamgarSpinner, 1, 4);

        Label statusLabel = new Label();
        statusLabel.setFont(Font.font("Segoe UI", inputFontSize));

        Button postBtn = new Button("✅ Post Job");
        Button backButton = new Button("🔙 Back");

        double buttonFontSize = screenWidth * 0.015;
        styleButton(postBtn, "#27ae60", buttonFontSize);
        styleButton(backButton, "#e74c3c", buttonFontSize);

        HBox buttonBox = new HBox(40, postBtn, backButton);
        buttonBox.setAlignment(Pos.CENTER);

        VBox contentBox = new VBox(35, heading, form, buttonBox, statusLabel);
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(40));
        contentBox.setMaxWidth(screenWidth * 0.65);
        contentBox.setStyle("""
                -fx-background-color: #ffffff;
                -fx-background-radius: 20;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 20, 0, 0, 6);
                """);

        StackPane root = new StackPane(contentBox);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #dbeafe, #f0f4ff);");

        postBtn.setOnAction(e -> {
            String roleInput = roleField.getText().trim();
            String desc = descriptionArea.getText().trim();
            String salary = salaryField.getText().trim();
            String duration = durationField.getText().trim();
            int count = kamgarSpinner.getValue();

            System.out.println("Posting job by user: " + userName); // ✅ add this


            if (roleInput.isEmpty() || desc.isEmpty() || salary.isEmpty() || duration.isEmpty()) {
                statusLabel.setText("⚠ Please fill all fields.");
                statusLabel.setTextFill(Color.RED);
                return;
            }

            System.out.println("Posting job by: " + userName); // ✅ DEBUG PRINT

            Firestore db = FirebaseInitializer.getDB();
            Map<String, Object> jobData = new HashMap<>();
            jobData.put("role", roleInput);
            jobData.put("description", desc);
            jobData.put("salary", salary);
            jobData.put("duration", duration);
            jobData.put("numberOfKamgars", count);
            jobData.put("postedBy", userName); // ✅ WILL BE SET NOW
            jobData.put("timestamp", System.currentTimeMillis());

            db.collection("jobs").add(jobData).addListener(() -> {
                statusLabel.setText("✅ Job posted successfully!");
                statusLabel.setTextFill(Color.GREEN);
                roleField.clear();
                descriptionArea.clear();
                salaryField.clear();
                durationField.clear();
                kamgarSpinner.getValueFactory().setValue(1);
            }, Runnable::run);
        });

        backButton.setOnAction(e -> {
            if (backCallback != null) backCallback.run();
        });

        BackgroundImage bgImage = new BackgroundImage(
                new Image("Assets/Images/forget2.jpg"),
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(1.0, 1.0, true, true, false, false)
        );

        Scene scene = new Scene(root, screenWidth, screenHeight);
        primaryStage.setScene(scene);
       // primaryStage.setTitle("📢 Post Job");
        primaryStage.show();
    }

    private Label createLabel(String text, double size) {
        Label label = new Label(text);
        label.setFont(Font.font("Segoe UI", FontWeight.BOLD, size));
        return label;
    }

    private TextField createTextField(String prompt, double size) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setFont(Font.font("Segoe UI", size));
        return field;
    }

    private void styleButton(Button button, String bgColor, double fontSize) {
        String baseStyle = String.format(
                "-fx-background-color: %s; -fx-text-fill: white; -fx-font-size: %.1fpx; -fx-font-weight: bold; -fx-padding: 15 35 15 35; -fx-background-radius: 10;",
                bgColor, fontSize
        );
        button.setStyle(baseStyle);

        button.setOnMouseEntered(e -> button.setStyle(baseStyle.replace(bgColor, "derive(" + bgColor + ", 20%)")));
        button.setOnMouseExited(e -> button.setStyle(baseStyle));
    }
}
