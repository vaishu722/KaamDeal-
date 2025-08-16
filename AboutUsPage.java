package com.runtime.view;

import javafx.animation.FadeTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class AboutUsPage {

    private Runnable backCallback;

    public void setBackCallback(Runnable backCallback) {
        this.backCallback = backCallback;
    }

    public Node getView() {
        // 🔹 Title
        Text title = new Text("About Us");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 32));
        title.setStyle("-fx-fill: #333;");

        // 🔹 Shashi Sir Image
        Image shashiSirImage = new Image(getClass().getResourceAsStream("/Assets/Images/shashisir.jpg"));
        ImageView shashiSirImageView = new ImageView(shashiSirImage);
        shashiSirImageView.setPreserveRatio(true);
        shashiSirImageView.setFitWidth(200);

        // 🔹 About Core2Web
        Text core2WebInfo = new Text(
                "Core2Web is an advanced IT career acceleration and training platform focused on preparing students for real-world software development careers. " +
                "It is known for practical training in Java, Python, Web Development, Full Stack, and industry-grade projects, guided by experienced mentors.\n\n" +
                "Their training modules are based on strong logic building, data structures, and hands-on assignments that simulate professional work environments."
        );
        core2WebInfo.setWrappingWidth(400);
        core2WebInfo.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        // 🔹 Top Box
        HBox topBox = new HBox(30, shashiSirImageView, core2WebInfo);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(20));

        // 🔹 Additional Faculty
        Text facultyTitle = new Text("Also Guided By:");
        facultyTitle.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        Text facultyNames = new Text(
            "- Sachin Sir\n" +
                "- Pramod Sir\n" +
                "- Akshay Sir\n" +
                "- Subodh Sir\n" +
                "- Shiv Sir\n" 
                
        );
        facultyNames.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        VBox facultyBox = new VBox(10, facultyTitle, facultyNames);
        facultyBox.setAlignment(Pos.CENTER);
        facultyBox.setPadding(new Insets(10));

        // 🔹 Mentor Info
        Text mentorInfo = new Text("Mentor: Punam");
        mentorInfo.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        mentorInfo.setStyle("-fx-fill: #444;");
        VBox mentorBox = new VBox(mentorInfo);
        mentorBox.setAlignment(Pos.CENTER);

        // 🔹 Project Info
        Text projectInfo = new Text(
                "KaamDeal is a job-matching platform designed to connect Malaks (work providers) with Kamgars (work seekers).\n\n" +
                "Key Features:\n" +
                "- Seamless registration and role-based dashboard (Malak/Kamgar).\n" +
                "- Malaks can post job listings; Kamgars can view and apply.\n" +
                "- Two-way confirmation before job engagement.\n" +
                "- Payment processing and post-job feedback mechanism.\n\n" +
                "This system ensures secure communication and promotes structured employment opportunities in local communities."
        );
        projectInfo.setWrappingWidth(400);
        projectInfo.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        Image KDLogo = new Image(getClass().getResourceAsStream("/Assets/Images/KD logo1.jpg"));
        ImageView KDLogoView = new ImageView(KDLogo);
        KDLogoView.setPreserveRatio(true);
        KDLogoView.setFitWidth(250);

        HBox middleBox = new HBox(30, projectInfo, KDLogoView);
        middleBox.setAlignment(Pos.CENTER);
        middleBox.setPadding(new Insets(20));

        // 🔹 Team Info
        Text teamTitle = new Text("Our Team");
        teamTitle.setFont(Font.font("Arial", FontWeight.BOLD, 25));

        Text members = new Text(
                "Group Members:\n" +
                "- Mrudula Prashant Narkhede\n" +
                "- Vaishnavi Baban Gawali\n" +
                "- Rajlaxmi Dhanajay Lagad\n" +
                "- Sonali Shivaji Gaikwad"
        );
        members.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        VBox teamBox = new VBox(10, teamTitle, members);
        teamBox.setAlignment(Pos.CENTER);
        teamBox.setPadding(new Insets(20));

        // 🔹 Back Button with Animation
        Button backButton = new Button("⟵ Back");
        backButton.setStyle("""
            -fx-background-color: linear-gradient(to right, #4169E1, #1E90FF);
            -fx-text-fill: white;
            -fx-font-size: 16px;
            -fx-font-weight: bold;
            -fx-padding: 8 20 8 20;
            -fx-background-radius: 12;
            -fx-cursor: hand;
        """);

        backButton.setOnMouseEntered(e -> {
            backButton.setScaleX(1.05);
            backButton.setScaleY(1.05);
        });

        backButton.setOnMouseExited(e -> {
            backButton.setScaleX(1.0);
            backButton.setScaleY(1.0);
        });

        backButton.setOnMousePressed(e -> {
            backButton.setScaleX(0.95);
            backButton.setScaleY(0.95);
        });

        backButton.setOnMouseReleased(e -> {
            backButton.setScaleX(1.0);
            backButton.setScaleY(1.0);
        });

        backButton.setOnAction(e -> {
            if (backCallback != null) backCallback.run();
        });

        VBox content = new VBox(30,
                title, topBox, facultyBox, mentorBox,
                middleBox, teamBox, backButton
        );
        content.setPadding(new Insets(30));
        content.setAlignment(Pos.TOP_CENTER);
        content.setStyle("-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.2), 15, 0, 0, 5);");

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        // 🔹 Fade-In Animation
        FadeTransition fadeIn = new FadeTransition(Duration.millis(800), content);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(1);
        fadeIn.play();

        // 🔹 Background (optional - currently empty path)
        ImageView backgroundImage = new ImageView(new Image(getClass().getResourceAsStream("")));
        backgroundImage.setFitWidth(1280);
        backgroundImage.setFitHeight(800);
        backgroundImage.setPreserveRatio(false);
        backgroundImage.setOpacity(0.15);

        StackPane root = new StackPane(backgroundImage, scrollPane);
        StackPane.setAlignment(scrollPane, Pos.CENTER);

        return root;
    }
}
