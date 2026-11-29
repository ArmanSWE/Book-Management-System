import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Dashboard {

    // =========================
    // COMMON DASHBOARD
    // DESIGN
    // =========================

    private static VBox createRoot(
            Label title,
            Label welcome,
            GridPane grid) {

        Label brand = new Label("📚 BOOK MANAGEMENT SYSTEM");

        brand.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        title.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #123D78;"
        );

        welcome.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #1686D9;"
        );

        VBox card = new VBox(
                22,
                title,
                welcome,
                grid
        );

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(40));

        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.94);" +
                "-fx-background-radius: 22px;" +
                "-fx-border-color: #C5DDF8;" +
                "-fx-border-radius: 22px;" +
                "-fx-border-width: 1.5px;"
        );

        VBox root = new VBox(
                25,
                brand,
                card
        );

        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        root.setStyle(
                "-fx-background-color: linear-gradient(" +
                "to bottom right, #DCEBFF, #F5F8FF, #C7E1FF);"
        );

        return root;
    }

    // =========================
    // SHOW DASHBOARD
    // =========================

    public static void showDashboard(
            Stage stage,
            int userId,
            String name,
            String role) {

        if (role == null || role.trim().isEmpty()) {
            role = "STUDENT";
        }

        role = role.toUpperCase();

        if (role.equals("ADMIN")) {
            createAdminDashboard(stage, userId, name);
        }

        else if (role.equals("STAFF")) {
            createStaffDashboard(stage, userId, name);
        }

        else {
            createStudentDashboard(stage, userId, name);
        }
    }

    // =========================
    // ADMIN DASHBOARD
    // =========================

    private static void createAdminDashboard(
            Stage stage,
            int userId,
            String name) {

        Label title = new Label("Admin Dashboard");

        Label welcome = new Label(
                "Welcome, " + name
        );

        Button manageBooks =
                createButton("📚 Manage Books");

        Button manageUsers =
                createButton("👥 Manage Users");

        Button statistics =
                createButton("📊 Statistics");

        Button issuedBooks =
                createButton("📖 Issued Books");

        Button logout =
                createButton("🚪 Logout");

        // Existing Actions - Unchanged

        manageBooks.setOnAction(e ->
                BookManagement.showBookManagement(stage)
        );

        manageUsers.setOnAction(e ->
                new UserManagement().setVisible(true)
        );

        statistics.setOnAction(e ->
                new Statistics().setVisible(true)
        );

        issuedBooks.setOnAction(e ->
                IssueBook.showIssueBook()
        );

        logout.setOnAction(e ->
                logout(stage)
        );

        GridPane grid = createGrid();

        grid.add(manageBooks, 0, 0);
        grid.add(manageUsers, 1, 0);

        grid.add(statistics, 0, 1);
        grid.add(issuedBooks, 1, 1);

        grid.add(logout, 0, 2);

        VBox root = createRoot(
                title,
                welcome,
                grid
        );

        Scene scene = new Scene(root, 850, 600);

        stage.setTitle("Admin Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    // =========================
    // STAFF DASHBOARD
    // =========================

    private static void createStaffDashboard(
            Stage stage,
            int userId,
            String name) {

        Label title = new Label("Staff Dashboard");

        Label welcome = new Label(
                "Welcome, " + name
        );

        Button bookRequests =
                createButton("📩 Book Requests");

        Button manualIssue =
                createButton("📚 Manual Issue Book");

        Button returnBooks =
                createButton("↩ Return Books");

        Button viewBooks =
                createButton("🔎 View Books");

        Button fineManagement =
                createButton("💰 Fine Management");

        Button logout =
                createButton("🚪 Logout");

        // Existing Actions - Unchanged

        bookRequests.setOnAction(e ->
                BookRequests.showBookRequests()
        );

        manualIssue.setOnAction(e ->
                IssueBook.showIssueBook()
        );

        returnBooks.setOnAction(e ->
                IssueBook.showReturnBook()
        );

        viewBooks.setOnAction(e ->
                StudentBookSearch.showSearchPage(userId)
        );

        fineManagement.setOnAction(e ->
                FineManagement.showFineManagement()
        );

        logout.setOnAction(e ->
                logout(stage)
        );

        GridPane grid = createGrid();

        grid.add(bookRequests, 0, 0);
        grid.add(manualIssue, 1, 0);

        grid.add(returnBooks, 0, 1);
        grid.add(viewBooks, 1, 1);

        grid.add(fineManagement, 0, 2);
        grid.add(logout, 1, 2);

        VBox root = createRoot(
                title,
                welcome,
                grid
        );

        Scene scene = new Scene(root, 850, 600);

        stage.setTitle("Staff Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    // =========================
    // STUDENT DASHBOARD
    // =========================

    private static void createStudentDashboard(
            Stage stage,
            int userId,
            String name) {

        Label title = new Label("Student Dashboard");

        Label welcome = new Label(
                "Welcome, " + name
        );

        Button searchBooks =
                createButton("📚 Search Books");

        Button borrowedBooks =
                createButton("📖 My Borrowed Books");

        Button readBooks =
                createButton("📕 Read Books");

        Button changePassword =
                createButton("🔐 Change Password");

        Button logout =
                createButton("🚪 Logout");

        // Existing Actions - Unchanged

        searchBooks.setOnAction(e ->
                StudentBookSearch.showSearchPage(userId)
        );

        borrowedBooks.setOnAction(e ->
                MyBorrowedBooks.showBorrowedBooks(userId)
        );

        readBooks.setOnAction(e ->
                ReadBooks.showReadBooks(userId)
        );

        changePassword.setOnAction(e ->
                ChangePassword.showChangePassword(userId)
        );

        logout.setOnAction(e ->
                logout(stage)
        );

        GridPane grid = createGrid();

        grid.add(searchBooks, 0, 0);
        grid.add(borrowedBooks, 1, 0);

        grid.add(readBooks, 0, 1);
        grid.add(changePassword, 1, 1);

        grid.add(logout, 0, 2);

        VBox root = createRoot(
                title,
                welcome,
                grid
        );

        Scene scene = new Scene(root, 850, 600);

        stage.setTitle("Student Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    // =========================
    // BUTTON DESIGN
    // =========================

    private static Button createButton(String text) {

        Button button = new Button(text);

        button.setPrefWidth(250);
        button.setPrefHeight(58);

        button.setStyle(
                "-fx-background-color: linear-gradient(" +
                "to right, #087DD1, #1765C0);" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12px;" +
                "-fx-border-radius: 12px;" +
                "-fx-border-color: #75B9F5;" +
                "-fx-border-width: 1px;" +
                "-fx-cursor: hand;"
        );

        return button;
    }

    // =========================
    // GRID DESIGN
    // =========================

    private static GridPane createGrid() {

        GridPane grid = new GridPane();

        grid.setHgap(20);
        grid.setVgap(20);

        grid.setAlignment(Pos.CENTER);

        return grid;
    }

    // =========================
    // LOGOUT
    // =========================

    private static void logout(Stage stage) {

        Alert alert = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        alert.setTitle("Logout");
        alert.setHeaderText(null);

        alert.setContentText(
                "Are you sure you want to logout?"
        );

        alert.showAndWait().ifPresent(response -> {

            if (response.getButtonData().isDefaultButton()) {

                stage.close();

                loginpage.showLoginPage();
            }
        });
    }
}