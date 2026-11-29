import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // LEFT SIDE DESIGN
        VBox leftPanel = new VBox(25);
        leftPanel.setAlignment(Pos.CENTER);
        leftPanel.setPadding(new Insets(35));

        leftPanel.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #092B65, #0878D1);"
        );

        Label bookIcon = new Label("📚");
        bookIcon.setStyle("-fx-font-size: 65px;");

        Label systemTitle = new Label("BOOK MANAGEMENT");
        systemTitle.setStyle(
            "-fx-font-size: 27px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );

        Label systemTitle2 = new Label("SYSTEM");
        systemTitle2.setStyle(
            "-fx-font-size: 42px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #FFD43B;"
        );

        Label line = new Label(
            "________________________________"
        );
        line.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 18px;"
        );

        Label tagline = new Label(
            "Read  •  Borrow  •  Learn  •  Grow"
        );
        tagline.setStyle(
            "-fx-font-size: 17px;" +
            "-fx-text-fill: white;" +
            "-fx-font-style: italic;"
        );

        leftPanel.getChildren().addAll(
            bookIcon,
            systemTitle,
            systemTitle2,
            line,
            tagline
        );

        // RIGHT SIDE DESIGN
        VBox rightPanel = new VBox(22);
        rightPanel.setAlignment(Pos.CENTER);
        rightPanel.setPadding(new Insets(40));

        rightPanel.setStyle(
            "-fx-background-color: #F5F7FF;"
        );

        Label welcomeIcon = new Label("📖");
        welcomeIcon.setStyle("-fx-font-size: 55px;");

        Label welcomeTitle = new Label("Welcome to");
        welcomeTitle.setStyle(
            "-fx-font-size: 34px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #0866B5;"
        );

        Label subTitle = new Label(
            "Book Management System"
        );
        subTitle.setStyle(
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #123D70;"
        );

        Label description = new Label(
            "Manage your library with ease."
        );
        description.setStyle(
            "-fx-font-size: 16px;" +
            "-fx-text-fill: #526579;"
        );

        // LOGIN BUTTON
        Button loginButton = new Button("➜  LOGIN");

        loginButton.setPrefSize(350, 55);
        loginButton.setStyle(
            "-fx-background-color: #087DD1;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 12px;" +
            "-fx-cursor: hand;"
        );

        loginButton.setOnAction(e -> {
            loginpage.showLoginPage();
        });

        // EXIT BUTTON
        Button exitButton = new Button("EXIT");

        exitButton.setPrefSize(350, 55);
        exitButton.setStyle(
            "-fx-background-color: #E4EBF5;" +
            "-fx-text-fill: #123D70;" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 12px;" +
            "-fx-border-color: #C4D3E5;" +
            "-fx-border-radius: 12px;" +
            "-fx-cursor: hand;"
        );

        exitButton.setOnAction(e -> {
            stage.close();
        });

        rightPanel.getChildren().addAll(
            welcomeIcon,
            welcomeTitle,
            subTitle,
            description,
            loginButton,
            exitButton
        );

        // MAIN LAYOUT
        HBox root = new HBox();

        root.getChildren().addAll(
            leftPanel,
            rightPanel
        );

        HBox.setHgrow(rightPanel, Priority.ALWAYS);
        leftPanel.setPrefWidth(430);
        rightPanel.setPrefWidth(470);

        Scene scene = new Scene(root, 900, 560);

        stage.setTitle("Book Management System");
        stage.setMinWidth(750);
        stage.setMinHeight(480);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}