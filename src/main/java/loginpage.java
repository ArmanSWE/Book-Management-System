import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class loginpage {

    public static void showLoginPage() {

        Stage stage = new Stage();

        // =====================================
        // LEFT PANEL - IMAGE AND BRANDING
        // =====================================

        StackPane leftPanel = new StackPane();
        leftPanel.setPrefWidth(580);
        leftPanel.setMinWidth(400);
        leftPanel.setStyle("-fx-background-color: #082b59;");

        try {
            var imageURL = loginpage.class.getResource(
                    "/images/book.png.jpeg"
            );

            if (imageURL == null) {
                throw new IllegalStateException(
                        "Image not found: /images/book.png.jpeg"
                );
            }

            Image backgroundImage =
                    new Image(imageURL.toExternalForm());

            ImageView imageView = new ImageView(backgroundImage);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            imageView.setMouseTransparent(true);

            imageView.fitWidthProperty().bind(
                    leftPanel.widthProperty()
            );

            imageView.fitHeightProperty().bind(
                    leftPanel.heightProperty()
            );

            StackPane imageContainer = new StackPane();
            imageContainer.setStyle(
                    "-fx-background-color: #082b59;"
            );

            imageContainer.getChildren().add(imageView);

            Region overlay = new Region();
            overlay.setStyle(
                    "-fx-background-color: rgba(0, 15, 40, 0.38);"
            );
            overlay.setMouseTransparent(true);

            VBox branding = new VBox(18);
            branding.setAlignment(Pos.CENTER);
            branding.setPadding(new Insets(35));
            branding.setMouseTransparent(true);

            Label brandTitle = new Label("BOOK MANAGEMENT");
            brandTitle.setFont(Font.font("Arial", 34));
            brandTitle.setStyle(
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;"
            );
            brandTitle.setWrapText(true);
            brandTitle.setAlignment(Pos.CENTER);

            Label systemTitle = new Label("SYSTEM");
            systemTitle.setFont(Font.font("Arial", 45));
            systemTitle.setStyle(
                    "-fx-text-fill: #facc15;" +
                    "-fx-font-weight: bold;"
            );

            Label line = new Label(
                    "━━━━━━━━━━━━━━━━━━━━"
            );
            line.setTextFill(Color.WHITE);
            line.setFont(Font.font(18));

            Label features = new Label(
                    "READ   •   BORROW   •   LEARN   •   GROW"
            );
            features.setFont(Font.font("Arial", 16));
            features.setStyle(
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;"
            );
            features.setWrapText(true);
            features.setAlignment(Pos.CENTER);

            Label quote = new Label(
                    "\"A Good Book is a Good Friend\""
            );
            quote.setFont(Font.font("Arial", 19));
            quote.setStyle(
                    "-fx-text-fill: white;" +
                    "-fx-font-style: italic;"
            );
            quote.setWrapText(true);
            quote.setAlignment(Pos.CENTER);

            Label footer = new Label(
                    "YOUR DIGITAL LIBRARY EXPERIENCE"
            );
            footer.setFont(Font.font("Arial", 13));
            footer.setStyle("-fx-text-fill: white;");

            branding.getChildren().addAll(
                    brandTitle,
                    systemTitle,
                    line,
                    features,
                    quote,
                    footer
            );

            imageContainer.getChildren().addAll(
                    overlay,
                    branding
            );

            leftPanel.getChildren().add(imageContainer);

        } catch (Exception ex) {
            ex.printStackTrace();
            leftPanel.setStyle(
                    "-fx-background-color: #082b59;"
            );
        }

        // =====================================
        // RIGHT PANEL - LOGIN FORM
        // =====================================

        VBox rightPanel = new VBox();
        rightPanel.setAlignment(Pos.CENTER);
        rightPanel.setPadding(new Insets(35));
        rightPanel.setStyle(
                "-fx-background-color: linear-gradient(" +
                "to bottom right, #eff6ff, #eef2ff, #f5f3ff);"
        );

        VBox card = new VBox(17);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(38, 40, 38, 40));
        card.setMaxWidth(450);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 25;" +
                "-fx-effect: dropshadow(gaussian, " +
                "rgba(15, 40, 100, 0.20), 28, 0.2, 0, 10);"
        );

        Label userIcon = new Label("●");
        userIcon.setFont(Font.font("Arial", 58));
        userIcon.setStyle("-fx-text-fill: #0756c9;");

        Label loginTitle = new Label("Login");
        loginTitle.setFont(Font.font("Arial", 36));
        loginTitle.setStyle(
                "-fx-text-fill: #0756c9;" +
                "-fx-font-weight: bold;"
        );

        Label welcome = new Label("Welcome Back!");
        welcome.setFont(Font.font("Arial", 23));
        welcome.setStyle(
                "-fx-text-fill: #172554;" +
                "-fx-font-weight: bold;"
        );

        Label description = new Label(
                "Access your library account"
        );
        description.setFont(Font.font("Arial", 14));
        description.setStyle("-fx-text-fill: #64748b;");

        // EMAIL FIELD
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        emailField.setPrefHeight(48);
        emailField.setMaxWidth(Double.MAX_VALUE);
        emailField.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-background-color: #f8fafc;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #93c5fd;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 10;"
        );

        // PASSWORD FIELD
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.setPrefHeight(48);
        passwordField.setMaxWidth(Double.MAX_VALUE);
        passwordField.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-background-color: #f8fafc;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #93c5fd;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 10;"
        );

        // MESSAGE
        Label message = new Label();
        message.setWrapText(true);
        message.setStyle(
                "-fx-text-fill: #dc2626;" +
                "-fx-font-size: 13px;"
        );

        // LOGIN BUTTON
        Button loginButton = new Button("➜  LOGIN");
        loginButton.setPrefHeight(50);
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setStyle(
                "-fx-background-color: linear-gradient(" +
                "to right, #0284c7, #1d4ed8);" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand;"
        );

        loginButton.setOnMouseEntered(e ->
                loginButton.setOpacity(0.85)
        );

        loginButton.setOnMouseExited(e ->
                loginButton.setOpacity(1.0)
        );

        // REGISTER
        Label registerText = new Label(
                "Don't have an account?"
        );
        registerText.setStyle(
                "-fx-text-fill: #64748b;" +
                "-fx-font-size: 13px;"
        );

        Button registerButton =
                new Button("✚  Register Here");

        registerButton.setPrefHeight(45);
        registerButton.setMaxWidth(Double.MAX_VALUE);
        registerButton.setStyle(
                "-fx-background-color: white;" +
                "-fx-text-fill: #6d28d9;" +
                "-fx-border-color: #7c3aed;" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;"
        );

        // =====================================
        // BACK TO WELCOME BUTTON
        // =====================================

        Button backButton = new Button("←  Back to Welcome");

        backButton.setPrefHeight(42);
        backButton.setMaxWidth(Double.MAX_VALUE);

        backButton.setStyle(
                "-fx-background-color: #eff6ff;" +
                "-fx-text-fill: #0756c9;" +
                "-fx-border-color: #93c5fd;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;"
        );

        backButton.setOnMouseEntered(e ->
                backButton.setStyle(
                        "-fx-background-color: #dbeafe;" +
                        "-fx-text-fill: #0756c9;" +
                        "-fx-border-color: #60a5fa;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
                )
        );

        backButton.setOnMouseExited(e ->
                backButton.setStyle(
                        "-fx-background-color: #eff6ff;" +
                        "-fx-text-fill: #0756c9;" +
                        "-fx-border-color: #93c5fd;" +
                        "-fx-border-radius: 12;" +
                        "-fx-background-radius: 12;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
                )
        );

        // Return to the existing Welcome Page
        backButton.setOnAction(e -> {
            stage.close();
        });

        Label bottomText = new Label(
                "📖  Book Management System"
        );
        bottomText.setStyle(
                "-fx-text-fill: #64748b;" +
                "-fx-font-size: 12px;"
        );

        card.getChildren().addAll(
                userIcon,
                loginTitle,
                welcome,
                description,
                emailField,
                passwordField,
                message,
                loginButton,
                registerText,
                registerButton,
                backButton,
                bottomText
        );

        rightPanel.getChildren().add(card);

        // =====================================
        // LOGIN FUNCTION - MYSQL
        // =====================================

        loginButton.setOnAction(e -> {

            String email = emailField.getText().trim();
            String password = passwordField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                message.setText(
                        "Please enter email and password."
                );
                return;
            }

            String sql =
                    "SELECT user_id, name, role " +
                    "FROM users " +
                    "WHERE email = ? AND password = ?";

            try (
                    Connection conn = DBConnection.getConnection();
                    PreparedStatement stmt =
                            conn.prepareStatement(sql)
            ) {

                stmt.setString(1, email);
                stmt.setString(2, password);

                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {

                        int userId = rs.getInt("user_id");
                        String name = rs.getString("name");
                        String role = rs.getString("role");

                        stage.close();

                        Dashboard.showDashboard(
                                stage,
                                userId,
                                name,
                                role
                        );

                    } else {

                        message.setText(
                                "Invalid Email or Password!"
                        );
                    }
                }

            } catch (SQLException ex) {

                ex.printStackTrace();

                message.setText(
                        "Database connection error!"
                );
            }
        });

        // =====================================
        // REGISTER FUNCTION
        // =====================================

        registerButton.setOnAction(e -> {

            stage.close();

            StudentRegistration.showRegistrationPage();
        });

        // =====================================
        // MAIN LAYOUT
        // =====================================

        HBox root = new HBox();

        root.getChildren().addAll(
                leftPanel,
                rightPanel
        );

        HBox.setHgrow(leftPanel, Priority.ALWAYS);
        HBox.setHgrow(rightPanel, Priority.ALWAYS);

        leftPanel.prefWidthProperty().bind(
                root.widthProperty().multiply(0.52)
        );

        rightPanel.prefWidthProperty().bind(
                root.widthProperty().multiply(0.48)
        );

        Scene scene = new Scene(root, 1150, 720);

        stage.setTitle("Book Management System");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setScene(scene);
        stage.show();
    }
}