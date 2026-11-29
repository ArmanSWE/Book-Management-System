import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ReadBooks {

    public static void showReadBooks(int userId) {

        Stage stage = new Stage();
        stage.setTitle("Read Books");

        // =========================
        // HEADER TITLE
        // =========================

        Label title = new Label("📕  Read Books");

        title.setStyle(
                "-fx-font-size: 27px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label info = new Label(
                "Only books accepted by staff and currently borrowed can be read."
        );

        info.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #DCE6F7;"
        );

        VBox titleBox = new VBox(
                7,
                title,
                info
        );

        titleBox.setAlignment(Pos.CENTER_LEFT);

        HBox header = new HBox(titleBox);

        header.setAlignment(Pos.CENTER_LEFT);

        header.setPadding(
                new Insets(22, 30, 22, 30)
        );

        header.setStyle(
                "-fx-background-color: #142D5E;"
        );

        // =========================
        // SEARCH FIELD
        // =========================

        TextField searchField = new TextField();

        searchField.setPromptText(
                "Search by title or ISBN..."
        );

        searchField.setPrefWidth(350);
        searchField.setPrefHeight(40);

        searchField.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #D6E0EF;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;" +
                "-fx-font-size: 13px;" +
                "-fx-padding: 8 12 8 12;"
        );

        // =========================
        // SEARCH BUTTON
        // =========================

        Button searchButton = new Button("🔍 Search");

        searchButton.setPrefHeight(40);

        searchButton.setStyle(
                "-fx-background-color: #2455A4;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;" +
                "-fx-background-radius: 7;" +
                "-fx-padding: 8 20 8 20;" +
                "-fx-cursor: hand;"
        );

        // =========================
        // REFRESH BUTTON
        // =========================

        Button refreshButton = new Button("🔄 Refresh");

        refreshButton.setPrefHeight(40);

        refreshButton.setStyle(
                "-fx-background-color: #E8EEF8;" +
                "-fx-text-fill: #142D5E;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;" +
                "-fx-background-radius: 7;" +
                "-fx-padding: 8 20 8 20;" +
                "-fx-cursor: hand;"
        );

        HBox searchBox = new HBox(
                12,
                searchField,
                searchButton,
                refreshButton
        );

        searchBox.setAlignment(Pos.CENTER_LEFT);

        // =========================
        // TABLE
        // =========================

        TableView<ReadBook> table = new TableView<>();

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
        // BOOK ID COLUMN
        // =========================

        TableColumn<ReadBook, Integer> idColumn =
                new TableColumn<>("Book ID");

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("bookId")
        );

        // =========================
        // TITLE COLUMN
        // =========================

        TableColumn<ReadBook, String> titleColumn =
                new TableColumn<>("Title");

        titleColumn.setCellValueFactory(
                new PropertyValueFactory<>("title")
        );

        // =========================
        // ISBN COLUMN
        // =========================

        TableColumn<ReadBook, String> isbnColumn =
                new TableColumn<>("ISBN");

        isbnColumn.setCellValueFactory(
                new PropertyValueFactory<>("isbn")
        );

        // =========================
        // PUBLICATION YEAR
        // =========================

        TableColumn<ReadBook, Integer> yearColumn =
                new TableColumn<>("Publication Year");

        yearColumn.setCellValueFactory(
                new PropertyValueFactory<>("publicationYear")
        );

        // =========================
        // ISSUE DATE
        // =========================

        TableColumn<ReadBook, String> issueDateColumn =
                new TableColumn<>("Issue Date");

        issueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("issueDate")
        );

        // =========================
        // DUE DATE
        // =========================

        TableColumn<ReadBook, String> dueDateColumn =
                new TableColumn<>("Due Date");

        dueDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("dueDate")
        );

        // =========================
        // ACTION COLUMN
        // =========================

        TableColumn<ReadBook, String> actionColumn =
                new TableColumn<>("Action");

        actionColumn.setCellFactory(column ->
                new TableCell<ReadBook, String>() {

                    private final Button readButton =
                            new Button("📖 Read");

                    {
                        readButton.setStyle(
                                "-fx-background-color: #2455A4;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-weight: bold;" +
                                "-fx-font-size: 12px;" +
                                "-fx-background-radius: 6;" +
                                "-fx-padding: 8 18 8 18;" +
                                "-fx-cursor: hand;"
                        );

                        readButton.setOnAction(event -> {

                            ReadBook book =
                                    getTableView()
                                            .getItems()
                                            .get(getIndex());

                            openBook(book.getBookLink());
                        });
                    }

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty) {

                        super.updateItem(item, empty);

                        if (empty) {

                            setGraphic(null);

                        } else {

                            ReadBook book =
                                    getTableView()
                                            .getItems()
                                            .get(getIndex());

                            if (book.getBookLink() == null ||
                                    book.getBookLink()
                                            .trim()
                                            .isEmpty()) {

                                readButton.setDisable(true);
                                readButton.setText("No Link");

                            } else {

                                readButton.setDisable(false);
                                readButton.setText("📖 Read");
                            }

                            setGraphic(readButton);

                            setAlignment(Pos.CENTER);
                        }
                    }
                }
        );

        // =========================
        // ADD TABLE COLUMNS
        // =========================

        table.getColumns().addAll(
                idColumn,
                titleColumn,
                isbnColumn,
                yearColumn,
                issueDateColumn,
                dueDateColumn,
                actionColumn
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setPrefHeight(450);

        // =========================
        // SEARCH ACTION
        // =========================

        searchButton.setOnAction(e ->
                loadBooks(
                        table,
                        userId,
                        searchField.getText().trim()
                )
        );

        // =========================
        // REFRESH ACTION
        // =========================

        refreshButton.setOnAction(e -> {

            searchField.clear();

            loadBooks(
                    table,
                    userId,
                    ""
            );
        });

        // =========================
        // INITIAL LOAD
        // =========================

        loadBooks(table, userId, "");

        // =========================
        // CLOSE BUTTON
        // =========================

        Button closeButton = new Button("✖ Close");

        closeButton.setStyle(
                "-fx-background-color: #E8EEF8;" +
                "-fx-text-fill: #142D5E;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;" +
                "-fx-background-radius: 7;" +
                "-fx-padding: 10 22 10 22;" +
                "-fx-cursor: hand;"
        );

        closeButton.setOnAction(e ->
                stage.close()
        );

        HBox bottomBox = new HBox(closeButton);

        bottomBox.setAlignment(Pos.CENTER_RIGHT);

        // =========================
        // SEARCH CARD
        // =========================

        VBox searchCard = new VBox(
                15,
                searchBox
        );

        searchCard.setPadding(
                new Insets(18)
        );

        searchCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E0E7F1;" +
                "-fx-border-radius: 12;"
        );

        // =========================
        // TABLE CARD
        // =========================

        VBox tableCard = new VBox(table);

        tableCard.setPadding(
                new Insets(18)
        );

        tableCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E0E7F1;" +
                "-fx-border-radius: 12;"
        );

        // =========================
        // MAIN CONTENT
        // =========================

        VBox content = new VBox(
                18,
                searchCard,
                tableCard,
                bottomBox
        );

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

        Scene scene = new Scene(
                root,
                1100,
                650
        );

        stage.setScene(scene);
        stage.show();
    }


    // =====================================================
    // LOAD ONLY CURRENTLY ISSUED BOOKS
    // =====================================================

    private static void loadBooks(
            TableView<ReadBook> table,
            int userId,
            String search) {

        ObservableList<ReadBook> books =
                FXCollections.observableArrayList();

        String sql;

        if (search == null || search.isEmpty()) {

            sql = """
                    SELECT
                        i.issue_id,
                        i.issue_date,
                        i.due_date,
                        b.book_id,
                        b.title,
                        b.isbn,
                        b.publication_year,
                        b.book_link
                    FROM issue_books i
                    JOIN books b
                        ON i.book_id = b.book_id
                    WHERE i.user_id = ?
                      AND i.status = 'ISSUED'
                    ORDER BY i.issue_id DESC
                    """;

        } else {

            sql = """
                    SELECT
                        i.issue_id,
                        i.issue_date,
                        i.due_date,
                        b.book_id,
                        b.title,
                        b.isbn,
                        b.publication_year,
                        b.book_link
                    FROM issue_books i
                    JOIN books b
                        ON i.book_id = b.book_id
                    WHERE i.user_id = ?
                      AND i.status = 'ISSUED'
                      AND (
                            b.title LIKE ?
                            OR b.isbn LIKE ?
                          )
                    ORDER BY i.issue_id DESC
                    """;
        }

        try (Connection connection =
                     DBConnection.getConnection();

             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setInt(1, userId);

            if (search != null &&
                    !search.isEmpty()) {

                String keyword =
                        "%" + search + "%";

                ps.setString(2, keyword);
                ps.setString(3, keyword);
            }

            try (ResultSet rs =
                         ps.executeQuery()) {

                while (rs.next()) {

                    String issueDate =
                            rs.getDate("issue_date") != null
                                    ? rs.getDate("issue_date")
                                            .toString()
                                    : "";

                    String dueDate =
                            rs.getDate("due_date") != null
                                    ? rs.getDate("due_date")
                                            .toString()
                                    : "";

                    books.add(
                            new ReadBook(
                                    rs.getInt("book_id"),
                                    rs.getString("title"),
                                    rs.getString("isbn"),
                                    rs.getInt("publication_year"),
                                    rs.getString("book_link"),
                                    issueDate,
                                    dueDate
                            )
                    );
                }
            }

            table.setItems(books);

        } catch (Exception e) {

            e.printStackTrace();

            Alert alert =
                    new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");

            alert.setHeaderText(
                    "Could not load borrowed books"
            );

            alert.setContentText(
                    e.getMessage()
            );

            alert.showAndWait();
        }
    }


    // =====================================================
    // OPEN ONLINE BOOK
    // =====================================================

    private static void openBook(String link) {

        if (link == null ||
                link.trim().isEmpty()) {

            Alert alert =
                    new Alert(Alert.AlertType.WARNING);

            alert.setTitle("No Book Link");

            alert.setHeaderText(
                    "Online reading link is not available."
            );

            alert.setContentText(
                    "This book does not have an online reading link."
            );

            alert.showAndWait();

            return;
        }

        try {

            java.awt.Desktop.getDesktop()
                    .browse(
                            new java.net.URI(
                                    link.trim()
                            )
                    );

        } catch (Exception e) {

            e.printStackTrace();

            Alert alert =
                    new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Error");

            alert.setHeaderText(
                    "Could not open the book."
            );

            alert.setContentText(
                    "Please check the book link."
            );

            alert.showAndWait();
        }
    }


    // =====================================================
    // READ BOOK MODEL
    // =====================================================

    public static class ReadBook {

        private final int bookId;
        private final String title;
        private final String isbn;
        private final int publicationYear;
        private final String bookLink;
        private final String issueDate;
        private final String dueDate;

        public ReadBook(
                int bookId,
                String title,
                String isbn,
                int publicationYear,
                String bookLink,
                String issueDate,
                String dueDate) {

            this.bookId = bookId;
            this.title = title;
            this.isbn = isbn;
            this.publicationYear = publicationYear;
            this.bookLink = bookLink;
            this.issueDate = issueDate;
            this.dueDate = dueDate;
        }

        public int getBookId() {
            return bookId;
        }

        public String getTitle() {
            return title;
        }

        public String getIsbn() {
            return isbn;
        }

        public int getPublicationYear() {
            return publicationYear;
        }

        public String getBookLink() {
            return bookLink;
        }

        public String getIssueDate() {
            return issueDate;
        }

        public String getDueDate() {
            return dueDate;
        }
    }
}