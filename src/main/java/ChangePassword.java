import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ChangePassword {

    private static final String NAVY = "#142D5E";
    private static final String BLUE = "#2455A4";
    private static final String LIGHT_BLUE = "#E8F0FC";
    private static final String BACKGROUND = "#F1F5FB";

    public static void showChangePassword(int userId) {

        Stage stage = new Stage();
        stage.setTitle("Change Password");

        // Header
        Label title = new Label("🔐 Change Password");
        title.setStyle(
                "-fx-font-size: 27px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
                "Update your account password securely"
        );

        subtitle.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #DCE7FA;"
        );

        VBox header = new VBox(8, title, subtitle);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(25, 30, 25, 30));
        header.setStyle(
                "-fx-background-color: " + NAVY + ";" +
                "-fx-background-radius: 0 0 18 18;"
        );

        // Password Fields
        Label oldLabel = new Label("Current Password");
        oldLabel.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + NAVY + ";"
        );

        PasswordField oldPassword = new PasswordField();
        oldPassword.setPromptText("Enter current password");
        oldPassword.setMaxWidth(Double.MAX_VALUE);
        oldPassword.setPrefHeight(43);
        oldPassword.setStyle(getFieldStyle());

        Label newLabel = new Label("New Password");
        newLabel.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + NAVY + ";"
        );

        PasswordField newPassword = new PasswordField();
        newPassword.setPromptText("Enter new password");
        newPassword.setMaxWidth(Double.MAX_VALUE);
        newPassword.setPrefHeight(43);
        newPassword.setStyle(getFieldStyle());

        Label confirmLabel = new Label("Confirm New Password");
        confirmLabel.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + NAVY + ";"
        );

        PasswordField confirmPassword = new PasswordField();
        confirmPassword.setPromptText("Confirm your new password");
        confirmPassword.setMaxWidth(Double.MAX_VALUE);
        confirmPassword.setPrefHeight(43);
        confirmPassword.setStyle(getFieldStyle());

        // Buttons
        Button changeButton = new Button("Change Password");
        changeButton.setPrefHeight(44);
        changeButton.setMaxWidth(Double.MAX_VALUE);
        changeButton.setStyle(
                "-fx-background-color: " + BLUE + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        Button cancelButton = new Button("Cancel");
        cancelButton.setPrefHeight(44);
        cancelButton.setMaxWidth(Double.MAX_VALUE);
        cancelButton.setStyle(
                "-fx-background-color: " + LIGHT_BLUE + ";" +
                "-fx-text-fill: " + NAVY + ";" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #C8D7EF;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;"
        );

        // Change Password Action
        changeButton.setOnAction(e -> {

            String oldPass = oldPassword.getText();
            String newPass = newPassword.getText();
            String confirmPass = confirmPassword.getText();

            if (oldPass.isEmpty() ||
                    newPass.isEmpty() ||
                    confirmPass.isEmpty()) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Warning",
                        "Please fill in all fields."
                );
                return;
            }

            if (!newPass.equals(confirmPass)) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Password Error",
                        "New password and confirm password do not match."
                );
                return;
            }

            if (newPass.length() < 4) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Password Error",
                        "Password must contain at least 4 characters."
                );
                return;
            }

            changePassword(
                    userId,
                    oldPass,
                    newPass,
                    stage
            );
        });

        cancelButton.setOnAction(e -> stage.close());

        // Form Card
        VBox formCard = new VBox(
                10,
                oldLabel,
                oldPassword,
                newLabel,
                newPassword,
                confirmLabel,
                confirmPassword
        );

        formCard.setAlignment(Pos.CENTER_LEFT);
        formCard.setPadding(new Insets(25));
        formCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #E0E7F1;" +
                "-fx-border-radius: 14;"
        );

        VBox buttonBox = new VBox(12, changeButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(5, 0, 0, 0));

        VBox content = new VBox(20, formCard, buttonBox);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(25, 35, 30, 35));
        content.setMaxWidth(450);

        VBox root = new VBox(header, content);
        root.setStyle("-fx-background-color: " + BACKGROUND + ";");

        Scene scene = new Scene(root, 520, 620);

        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private static String getFieldStyle() {

        return
                "-fx-background-color: #F8FAFE;" +
                "-fx-border-color: #D5DFEE;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;" +
                "-fx-font-size: 13px;" +
                "-fx-padding: 10;";
    }

    private static void changePassword(
            int userId,
            String oldPassword,
            String newPassword,
            Stage stage) {

        String checkSQL =
                "SELECT password FROM users WHERE user_id = ?";

        String updateSQL =
                "UPDATE users SET password = ? WHERE user_id = ?";

        try (Connection connection =
                     DBConnection.getConnection();
             PreparedStatement checkStatement =
                     connection.prepareStatement(checkSQL)) {

            checkStatement.setInt(1, userId);

            try (ResultSet rs =
                         checkStatement.executeQuery()) {

                if (!rs.next()) {

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Error",
                            "User not found."
                    );
                    return;
                }

                String currentPassword =
                        rs.getString("password");

                if (!currentPassword.equals(oldPassword)) {

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Password Error",
                            "Current password is incorrect."
                    );
                    return;
                }
            }

            try (PreparedStatement updateStatement =
                         connection.prepareStatement(updateSQL)) {

                updateStatement.setString(1, newPassword);
                updateStatement.setInt(2, userId);

                int updated =
                        updateStatement.executeUpdate();

                if (updated > 0) {

                    showAlert(
                            Alert.AlertType.INFORMATION,
                            "Success",
                            "Password changed successfully."
                    );

                    stage.close();

                } else {

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Error",
                            "Password could not be changed."
                    );
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            showAlert(
                    Alert.AlertType.ERROR,
                    "Database Error",
                    e.getMessage()
            );
        }
    }

    private static void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}