import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentRegistration {

    public static void showRegistrationPage() {

        Stage stage = new Stage();

        Label title = new Label(
                "Student Registration"
        );

        TextField nameField = new TextField();
        nameField.setPromptText("Name");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        PasswordField passwordField =
                new PasswordField();
        passwordField.setPromptText("Password");

        PasswordField confirmPasswordField =
                new PasswordField();
        confirmPasswordField.setPromptText(
                "Confirm Password"
        );

        Button registerButton =
                new Button("Register");

        Button clearButton =
                new Button("Clear");

        Label message =
                new Label();

        registerButton.setOnAction(e -> {

            String name =
                    nameField.getText().trim();

            String username =
                    usernameField.getText().trim();

            String email =
                    emailField.getText().trim();

            String password =
                    passwordField.getText();

            String confirmPassword =
                    confirmPasswordField.getText();

            if (name.isEmpty() ||
                    username.isEmpty() ||
                    email.isEmpty() ||
                    password.isEmpty() ||
                    confirmPassword.isEmpty()) {

                message.setText(
                        "Please fill all fields."
                );

                return;
            }

            if (!password.equals(confirmPassword)) {

                message.setText(
                        "Passwords do not match."
                );

                return;
            }

            String sql =
                    "INSERT INTO users " +
                    "(name, username, email, password, role) " +
                    "VALUES (?, ?, ?, ?, 'STUDENT')";

            try (
                    Connection conn =
                            DBConnection.getConnection();

                    PreparedStatement stmt =
                            conn.prepareStatement(sql)
            ) {

                stmt.setString(1, name);
                stmt.setString(2, username);
                stmt.setString(3, email);
                stmt.setString(4, password);

                stmt.executeUpdate();

                message.setText(
                        "Registration Successful!"
                );

                nameField.clear();
                usernameField.clear();
                emailField.clear();
                passwordField.clear();
                confirmPasswordField.clear();

            } catch (SQLException ex) {

                ex.printStackTrace();

                message.setText(
                        "Registration failed. " +
                        "Username or Email may already exist."
                );
            }
        });

        clearButton.setOnAction(e -> {

            nameField.clear();
            usernameField.clear();
            emailField.clear();
            passwordField.clear();
            confirmPasswordField.clear();
            message.setText("");
        });

        VBox root =
                new VBox(12);

        root.setAlignment(
                Pos.CENTER
        );

        root.setPadding(
                new Insets(30)
        );

        root.getChildren().addAll(
                title,
                nameField,
                usernameField,
                emailField,
                passwordField,
                confirmPasswordField,
                registerButton,
                clearButton,
                message
        );

        Scene scene =
                new Scene(
                        root,
                        450,
                        500
                );

        stage.setTitle(
                "Student Registration"
        );

        stage.setScene(scene);

        stage.show();
    }
}
