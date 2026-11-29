import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;
import java.time.LocalDate;

public class MyBorrowedBooks {

    private static final ObservableList<BorrowedBook> borrowedBooks =
            FXCollections.observableArrayList();

    private static TableView<BorrowedBook> table;
    private static int loggedInUserId;

    public static void showBorrowedBooks(int userId) {

        loggedInUserId = userId;

        Stage stage = new Stage();
        stage.setTitle("My Borrowed Books");

        // =========================
        // HEADER
        // =========================

        Label title = new Label("📚 My Borrowed Books");

        title.setStyle(
                "-fx-font-size: 27px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
                "View and manage your borrowed books"
        );

        subtitle.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #DCE6F7;"
        );

        VBox titleBox = new VBox(7, title, subtitle);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        HBox header = new HBox(titleBox);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(22, 30, 22, 30));

        header.setStyle(
                "-fx-background-color: #142D5E;"
        );

        // =========================
        // TABLE
        // =========================

        table = new TableView<>();
        table.setItems(borrowedBooks);

        table.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #DCE4F0;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;"
        );

        table.setPlaceholder(
                new Label("No borrowed books found.")
        );

        // =========================
        // ISSUE ID
        // =========================

        TableColumn<BorrowedBook, Integer> issueIdCol =
                new TableColumn<>("Issue ID");

        issueIdCol.setCellValueFactory(
                data -> data.getValue()
                        .issueIdProperty()
                        .asObject()
        );

        // =========================
        // BOOK ID
        // =========================

        TableColumn<BorrowedBook, Integer> bookIdCol =
                new TableColumn<>("Book ID");

        bookIdCol.setCellValueFactory(
                data -> data.getValue()
                        .bookIdProperty()
                        .asObject()
        );

        // =========================
        // BOOK TITLE
        // =========================

        TableColumn<BorrowedBook, String> titleCol =
                new TableColumn<>("Book Title");

        titleCol.setCellValueFactory(
                data -> data.getValue()
                        .titleProperty()
        );

        // =========================
        // ISBN
        // =========================

        TableColumn<BorrowedBook, String> isbnCol =
                new TableColumn<>("ISBN");

        isbnCol.setCellValueFactory(
                data -> data.getValue()
                        .isbnProperty()
        );

        // =========================
        // ISSUE DATE
        // =========================

        TableColumn<BorrowedBook, Date> issueDateCol =
                new TableColumn<>("Issue Date");

        issueDateCol.setCellValueFactory(
                data -> data.getValue()
                        .issueDateProperty()
        );

        // =========================
        // DUE DATE
        // =========================

        TableColumn<BorrowedBook, Date> dueDateCol =
                new TableColumn<>("Due Date");

        dueDateCol.setCellValueFactory(
                data -> data.getValue()
                        .dueDateProperty()
        );

        // =========================
        // RETURN DATE
        // =========================

        TableColumn<BorrowedBook, Date> returnDateCol =
                new TableColumn<>("Return Date");

        returnDateCol.setCellValueFactory(
                data -> data.getValue()
                        .returnDateProperty()
        );

        // =========================
        // STATUS
        // =========================

        TableColumn<BorrowedBook, String> statusCol =
                new TableColumn<>("Status");

        statusCol.setCellValueFactory(
                data -> data.getValue()
                        .statusProperty()
        );

        // =========================
        // RETURN BUTTON
        // =========================

        TableColumn<BorrowedBook, Void> actionCol =
                new TableColumn<>("Action");

        actionCol.setCellFactory(col -> new TableCell<BorrowedBook, Void>() {

            private final Button returnButton =
                    new Button("↩ Return Book");

            {
                returnButton.setStyle(
                        "-fx-background-color: #2455A4;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 11px;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 8 12 8 12;" +
                        "-fx-cursor: hand;"
                );

                returnButton.setOnAction(e -> {

                    BorrowedBook book =
                            getTableView()
                                    .getItems()
                                    .get(getIndex());

                    returnBook(
                            book.getIssueId(),
                            book.getBookId()
                    );
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {

                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(returnButton);
                    setAlignment(Pos.CENTER);
                }
            }
        });

        // =========================
        // ADD COLUMNS
        // =========================

        table.getColumns().addAll(
                issueIdCol,
                bookIdCol,
                titleCol,
                isbnCol,
                issueDateCol,
                dueDateCol,
                returnDateCol,
                statusCol,
                actionCol
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setPrefHeight(450);

        // =========================
        // REFRESH BUTTON
        // =========================

        Button refreshButton =
                new Button("🔄 Refresh");

        refreshButton.setStyle(
                "-fx-background-color: #2455A4;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 7;" +
                "-fx-padding: 11 22 11 22;" +
                "-fx-cursor: hand;"
        );

        refreshButton.setOnAction(
                e -> loadBorrowedBooks()
        );

        HBox buttons = new HBox(refreshButton);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        // =========================
        // TABLE CARD
        // =========================

        VBox tableCard = new VBox(15, table, buttons);

        tableCard.setPadding(new Insets(20));

        tableCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E0E7F1;" +
                "-fx-border-radius: 12;"
        );

        // =========================
        // CONTENT
        // =========================

        VBox content = new VBox(tableCard);

        content.setPadding(
                new Insets(25, 30, 25, 30)
        );

        content.setStyle(
                "-fx-background-color: #F1F5FB;"
        );

        // =========================
        // ROOT
        // =========================

        BorderPane root = new BorderPane();

        root.setTop(header);
        root.setCenter(content);

        root.setStyle(
                "-fx-background-color: #F1F5FB;"
        );

        // =========================
        // SCENE
        // =========================

        Scene scene = new Scene(root, 1200, 650);

        stage.setScene(scene);
        stage.show();

        // =========================
        // LOAD DATA
        // =========================

        loadBorrowedBooks();
    }


    // =========================================================
    // LOAD BORROWED BOOKS
    // =========================================================

    private static void loadBorrowedBooks() {

        borrowedBooks.clear();

        String sql =
                "SELECT " +
                "i.issue_id, " +
                "b.book_id, " +
                "b.title, " +
                "b.isbn, " +
                "i.issue_date, " +
                "i.due_date, " +
                "i.return_date, " +
                "i.status " +
                "FROM issue_books i " +
                "JOIN books b " +
                "ON i.book_id = b.book_id " +
                "WHERE i.user_id = ? " +
                "AND i.status = 'ISSUED' " +
                "ORDER BY i.issue_id DESC";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    loggedInUserId
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                borrowedBooks.add(
                        new BorrowedBook(

                                rs.getInt("issue_id"),

                                rs.getInt("book_id"),

                                rs.getString("title"),

                                rs.getString("isbn"),

                                rs.getDate("issue_date"),

                                rs.getDate("due_date"),

                                rs.getDate("return_date"),

                                rs.getString("status")
                        )
                );
            }

        } catch (SQLException e) {

            e.printStackTrace();

            showAlert(
                    Alert.AlertType.ERROR,
                    "Database Error",
                    e.getMessage()
            );
        }
    }


    // =========================================================
    // RETURN BOOK
    // =========================================================

    private static void returnBook(
            int issueId,
            int bookId
    ) {

        Alert confirmation =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirmation.setTitle("Return Book");

        confirmation.setHeaderText("Return this book?");

        confirmation.setContentText(
                "Are you sure you want to return this book?"
        );

        if (
                confirmation
                        .showAndWait()
                        .orElse(ButtonType.CANCEL)
                        != ButtonType.OK
        ) {

            return;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            // CHECK ISSUE

            String checkSql =
                    "SELECT issue_id " +
                    "FROM issue_books " +
                    "WHERE issue_id = ? " +
                    "AND user_id = ? " +
                    "AND status = 'ISSUED' " +
                    "FOR UPDATE";

            try (
                    PreparedStatement checkPs =
                            con.prepareStatement(checkSql)
            ) {

                checkPs.setInt(1, issueId);

                checkPs.setInt(2, loggedInUserId);

                ResultSet rs =
                        checkPs.executeQuery();

                if (!rs.next()) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.WARNING,
                            "Return Failed",
                            "This book has already been returned."
                    );

                    loadBorrowedBooks();

                    return;
                }
            }

            // UPDATE ISSUE BOOK

            String updateIssueSql =
                    "UPDATE issue_books " +
                    "SET return_date = ?, " +
                    "status = 'RETURNED' " +
                    "WHERE issue_id = ? " +
                    "AND user_id = ? " +
                    "AND status = 'ISSUED'";

            try (
                    PreparedStatement ps =
                            con.prepareStatement(updateIssueSql)
            ) {

                ps.setDate(
                        1,
                        Date.valueOf(LocalDate.now())
                );

                ps.setInt(2, issueId);

                ps.setInt(3, loggedInUserId);

                int updated = ps.executeUpdate();

                if (updated == 0) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.WARNING,
                            "Return Failed",
                            "Book return could not be completed."
                    );

                    return;
                }
            }

            // INCREASE BOOK QUANTITY

            String updateBookSql =
                    "UPDATE books " +
                    "SET quantity = quantity + 1 " +
                    "WHERE book_id = ?";

            try (
                    PreparedStatement ps =
                            con.prepareStatement(updateBookSql)
            ) {

                ps.setInt(1, bookId);

                int updated = ps.executeUpdate();

                if (updated == 0) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Return Failed",
                            "Book quantity could not be updated."
                    );

                    return;
                }
            }

            // COMMIT

            con.commit();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Success",
                    "Book returned successfully!"
            );

            loadBorrowedBooks();

        } catch (SQLException e) {

            e.printStackTrace();

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException rollbackError) {

                rollbackError.printStackTrace();
            }

            showAlert(
                    Alert.AlertType.ERROR,
                    "Database Error",
                    e.getMessage()
            );

        } finally {

            try {

                if (con != null) {

                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException closeError) {

                closeError.printStackTrace();
            }
        }
    }


    // =========================================================
    // ALERT
    // =========================================================

    private static void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }


    // =========================================================
    // BORROWED BOOK MODEL
    // =========================================================

    public static class BorrowedBook {

        private final javafx.beans.property.SimpleIntegerProperty issueId;

        private final javafx.beans.property.SimpleIntegerProperty bookId;

        private final javafx.beans.property.SimpleStringProperty title;

        private final javafx.beans.property.SimpleStringProperty isbn;

        private final javafx.beans.property.SimpleObjectProperty<Date> issueDate;

        private final javafx.beans.property.SimpleObjectProperty<Date> dueDate;

        private final javafx.beans.property.SimpleObjectProperty<Date> returnDate;

        private final javafx.beans.property.SimpleStringProperty status;


        public BorrowedBook(
                int issueId,
                int bookId,
                String title,
                String isbn,
                Date issueDate,
                Date dueDate,
                Date returnDate,
                String status
        ) {

            this.issueId =
                    new javafx.beans.property.SimpleIntegerProperty(issueId);

            this.bookId =
                    new javafx.beans.property.SimpleIntegerProperty(bookId);

            this.title =
                    new javafx.beans.property.SimpleStringProperty(title);

            this.isbn =
                    new javafx.beans.property.SimpleStringProperty(isbn);

            this.issueDate =
                    new javafx.beans.property.SimpleObjectProperty<>(issueDate);

            this.dueDate =
                    new javafx.beans.property.SimpleObjectProperty<>(dueDate);

            this.returnDate =
                    new javafx.beans.property.SimpleObjectProperty<>(returnDate);

            this.status =
                    new javafx.beans.property.SimpleStringProperty(status);
        }


        public int getIssueId() {
            return issueId.get();
        }

        public javafx.beans.property.IntegerProperty issueIdProperty() {
            return issueId;
        }


        public int getBookId() {
            return bookId.get();
        }

        public javafx.beans.property.IntegerProperty bookIdProperty() {
            return bookId;
        }


        public String getTitle() {
            return title.get();
        }

        public javafx.beans.property.StringProperty titleProperty() {
            return title;
        }


        public String getIsbn() {
            return isbn.get();
        }

        public javafx.beans.property.StringProperty isbnProperty() {
            return isbn;
        }


        public Date getIssueDate() {
            return issueDate.get();
        }

        public javafx.beans.property.ObjectProperty<Date> issueDateProperty() {
            return issueDate;
        }


        public Date getDueDate() {
            return dueDate.get();
        }

        public javafx.beans.property.ObjectProperty<Date> dueDateProperty() {
            return dueDate;
        }


        public Date getReturnDate() {
            return returnDate.get();
        }

        public javafx.beans.property.ObjectProperty<Date> returnDateProperty() {
            return returnDate;
        }


        public String getStatus() {
            return status.get();
        }

        public javafx.beans.property.StringProperty statusProperty() {
            return status;
        }
    }
}