import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentBookSearch {

    // =========================================================
    // SHOW SEARCH PAGE
    // =========================================================

    public static void showSearchPage(int userId) {

        Stage stage = new Stage();

        // =====================================================
        // BACK BUTTON
        // =====================================================

        Button backButton =
                new Button("⬅ Back to Dashboard");

        backButton.setPrefHeight(40);

        backButton.setStyle(
                "-fx-background-color: white;" +
                "-fx-text-fill: #142D5E;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 8 15 8 15;" +
                "-fx-cursor: hand;"
        );

        backButton.setOnAction(e -> stage.close());

        // =====================================================
        // TITLE
        // =====================================================

        Label title = new Label("📚  Search Books");

        title.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
                "Find your favorite books and send a borrow request"
        );

        subtitle.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-text-fill: #DCE6F7;"
        );

        VBox titleBox = new VBox(8, title, subtitle);

        titleBox.setAlignment(Pos.CENTER_LEFT);

        // =====================================================
        // HEADER
        // =====================================================

        HBox header = new HBox(
                20,
                backButton,
                titleBox
        );

        header.setAlignment(Pos.CENTER_LEFT);

        header.setPadding(new Insets(25, 30, 25, 30));

        header.setStyle(
                "-fx-background-color: #142D5E;" +
                "-fx-background-radius: 15;"
        );

        // =====================================================
        // SEARCH FIELD
        // =====================================================

        TextField searchField = new TextField();

        searchField.setPromptText(
                "Search by book title or ISBN..."
        );

        searchField.setPrefHeight(45);

        searchField.setPrefWidth(450);

        searchField.setStyle(
                "-fx-background-color: #F8FAFD;" +
                "-fx-border-color: #D5DEEC;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-font-size: 14px;" +
                "-fx-padding: 10 15 10 15;" +
                "-fx-text-fill: #142D5E;"
        );

        // =====================================================
        // SEARCH BUTTON
        // =====================================================

        Button searchButton = new Button("🔍  Search");

        searchButton.setPrefHeight(43);

        searchButton.setPrefWidth(125);

        searchButton.setStyle(
                "-fx-background-color: #2455A4;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        // =====================================================
        // SHOW ALL BUTTON
        // =====================================================

        Button showAllButton = new Button("Show All");

        showAllButton.setPrefHeight(43);

        showAllButton.setPrefWidth(115);

        showAllButton.setStyle(
                "-fx-background-color: #E8EEF8;" +
                "-fx-text-fill: #142D5E;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #D5DEEC;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;"
        );

        // =====================================================
        // SEARCH SECTION
        // =====================================================

        Label searchLabel = new Label("SEARCH BOOKS");

        searchLabel.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #526783;"
        );

        HBox searchControls = new HBox(
                12,
                searchField,
                searchButton,
                showAllButton
        );

        searchControls.setAlignment(Pos.CENTER_LEFT);

        VBox searchContent = new VBox(
                10,
                searchLabel,
                searchControls
        );

        HBox searchBox = new HBox(searchContent);

        searchBox.setAlignment(Pos.CENTER_LEFT);

        searchBox.setPadding(new Insets(20));

        searchBox.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E1E8F2;" +
                "-fx-border-radius: 12;"
        );

        // =====================================================
        // TABLE
        // =====================================================

        TableView<Book> table = new TableView<>();

        table.setPrefHeight(450);

        // FIX: Allow table to shrink and grow with available space
        table.setMinHeight(0);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #DCE4F0;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-table-cell-border-color: #EDF1F7;" +
                "-fx-selection-bar: #DCE8FA;" +
                "-fx-selection-bar-non-focused: #E8EEF8;"
        );

        // =====================================================
        // MESSAGE
        // =====================================================

        Label message = new Label();

        message.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #2455A4;"
        );

        // =====================================================
        // BOOK ID
        // =====================================================

        TableColumn<Book, Integer> idColumn =
                new TableColumn<>("Book ID");

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("bookId")
        );

        idColumn.setPrefWidth(80);

        // =====================================================
        // TITLE
        // =====================================================

        TableColumn<Book, String> titleColumn =
                new TableColumn<>("Book Title");

        titleColumn.setCellValueFactory(
                new PropertyValueFactory<>("title")
        );

        titleColumn.setPrefWidth(250);

        // =====================================================
        // ISBN
        // =====================================================

        TableColumn<Book, String> isbnColumn =
                new TableColumn<>("ISBN");

        isbnColumn.setCellValueFactory(
                new PropertyValueFactory<>("isbn")
        );

        isbnColumn.setPrefWidth(150);

        // =====================================================
        // PUBLICATION YEAR
        // =====================================================

        TableColumn<Book, Integer> yearColumn =
                new TableColumn<>("Publication Year");

        yearColumn.setCellValueFactory(
                new PropertyValueFactory<>("publicationYear")
        );

        yearColumn.setPrefWidth(140);

        // =====================================================
        // QUANTITY
        // =====================================================

        TableColumn<Book, Integer> quantityColumn =
                new TableColumn<>("Available");

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity")
        );

        quantityColumn.setPrefWidth(100);

        // =====================================================
        // REQUEST BOOK
        // =====================================================

        TableColumn<Book, Void> requestColumn =
                new TableColumn<>("Action");

        requestColumn.setPrefWidth(160);

        requestColumn.setCellFactory(column -> {

            return new TableCell<Book, Void>() {

                private final Button requestButton =
                        new Button("📩 Request Book");

                {
                    requestButton.setStyle(
                            "-fx-background-color: #2455A4;" +
                            "-fx-text-fill: white;" +
                            "-fx-font-size: 12px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 7;" +
                            "-fx-padding: 8 12 8 12;" +
                            "-fx-cursor: hand;"
                    );

                    requestButton.setOnAction(event -> {

                        Book book =
                                getTableView()
                                        .getItems()
                                        .get(getIndex());

                        requestBook(
                                userId,
                                book,
                                table,
                                searchField.getText().trim(),
                                message
                        );
                    });
                }

                @Override
                protected void updateItem(
                        Void item,
                        boolean empty
                ) {

                    super.updateItem(item, empty);

                    if (empty) {

                        setGraphic(null);

                    } else {

                        Book book =
                                getTableView()
                                        .getItems()
                                        .get(getIndex());

                        if (book.getQuantity() <= 0) {

                            requestButton.setDisable(true);

                            requestButton.setText("Unavailable");

                            requestButton.setStyle(
                                    "-fx-background-color: #E2E6ED;" +
                                    "-fx-text-fill: #69778C;" +
                                    "-fx-font-size: 12px;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-background-radius: 7;" +
                                    "-fx-padding: 8 12 8 12;"
                            );

                        } else {

                            requestButton.setDisable(false);

                            requestButton.setText(
                                    "📩 Request Book"
                            );

                            requestButton.setStyle(
                                    "-fx-background-color: #2455A4;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-font-size: 12px;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-background-radius: 7;" +
                                    "-fx-padding: 8 12 8 12;" +
                                    "-fx-cursor: hand;"
                            );
                        }

                        setGraphic(requestButton);

                        setAlignment(Pos.CENTER);
                    }
                }
            };
        });

        // =====================================================
        // ADD COLUMNS
        // =====================================================

        table.getColumns().addAll(
                idColumn,
                titleColumn,
                isbnColumn,
                yearColumn,
                quantityColumn,
                requestColumn
        );

        // =====================================================
        // TABLE HEADING
        // =====================================================

        Label tableTitle = new Label("Available Books");

        tableTitle.setStyle(
                "-fx-font-size: 19px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #142D5E;"
        );

        Label tableSubtitle = new Label(
                "Browse the available books in the library"
        );

        tableSubtitle.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-text-fill: #78879C;"
        );

        VBox tableHeading = new VBox(
                5,
                tableTitle,
                tableSubtitle
        );

        // =====================================================
        // TABLE CARD
        // =====================================================

        VBox tableCard = new VBox(
                15,
                tableHeading,
                table,
                message
        );

        tableCard.setPadding(new Insets(22));

        tableCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E1E8F2;" +
                "-fx-border-radius: 12;"
        );

        // FIX: Table card and table use remaining available height
        tableCard.setMinHeight(0);

        VBox.setVgrow(table, Priority.ALWAYS);

        // =====================================================
        // SEARCH ACTION
        // =====================================================

        searchButton.setOnAction(e -> {

            loadBooks(
                    table,
                    searchField.getText().trim(),
                    message
            );
        });

        // =====================================================
        // SHOW ALL
        // =====================================================

        showAllButton.setOnAction(e -> {

            searchField.clear();

            loadBooks(
                    table,
                    "",
                    message
            );
        });

        // =====================================================
        // SEARCH WHILE TYPING
        // =====================================================

        searchField.textProperty()
                .addListener(
                        (observable, oldValue, newValue) -> {

                            loadBooks(
                                    table,
                                    newValue.trim(),
                                    message
                            );
                        }
                );

        // =====================================================
        // ROOT
        // =====================================================

        VBox root = new VBox(20);

        root.setAlignment(Pos.TOP_CENTER);

        root.setPadding(
                new Insets(25, 30, 25, 30)
        );

        root.getChildren().addAll(
                header,
                searchBox,
                tableCard
        );

        // FIX: Give remaining screen height to table card
        VBox.setVgrow(tableCard, Priority.ALWAYS);

        root.setStyle(
                "-fx-background-color: #F1F5FB;"
        );

        // =====================================================
        // SCENE
        // =====================================================

        Scene scene = new Scene(
                root,
                1150,
                720
        );

        stage.setTitle("Student - Search Books");

        stage.setMinWidth(950);

        stage.setMinHeight(650);

        stage.setScene(scene);

        // FIX: Open the page maximized
        stage.setMaximized(true);

        stage.show();

        // =====================================================
        // LOAD ALL BOOKS
        // =====================================================

        loadBooks(
                table,
                "",
                message
        );
    }

    // =========================================================
    // LOAD BOOKS
    // =========================================================

    private static void loadBooks(
            TableView<Book> table,
            String search,
            Label message
    ) {

        ObservableList<Book> books =
                FXCollections.observableArrayList();

        String sql;

        if (search.isEmpty()) {

            sql =
                    "SELECT book_id, title, isbn, " +
                    "publication_year, quantity, book_link " +
                    "FROM books " +
                    "ORDER BY book_id";

        } else {

            sql =
                    "SELECT book_id, title, isbn, " +
                    "publication_year, quantity, book_link " +
                    "FROM books " +
                    "WHERE title LIKE ? " +
                    "OR isbn LIKE ? " +
                    "ORDER BY book_id";
        }

        try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            if (!search.isEmpty()) {

                stmt.setString(
                        1,
                        "%" + search + "%"
                );

                stmt.setString(
                        2,
                        "%" + search + "%"
                );
            }

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("isbn"),
                        rs.getInt("publication_year"),
                        rs.getInt("quantity"),
                        rs.getString("book_link")
                );

                books.add(book);
            }

            table.setItems(books);

            if (books.isEmpty()) {

                message.setText("No books found.");

            } else {

                message.setText(
                        books.size() + " book(s) found."
                );
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            message.setText(
                    "Failed to load books: " +
                    ex.getMessage()
            );
        }
    }

    // =========================================================
    // REQUEST BOOK
    // =========================================================

    private static void requestBook(
            int userId,
            Book book,
            TableView<Book> table,
            String search,
            Label message
    ) {

        // =====================================================
        // CHECK QUANTITY
        // =====================================================

        if (book.getQuantity() <= 0) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Book Unavailable",
                    "Sorry, this book is currently unavailable."
            );

            return;
        }

        // =====================================================
        // CONFIRM REQUEST
        // =====================================================

        Alert confirm =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirm.setTitle("Request Book");

        confirm.setHeaderText("Send Book Request?");

        confirm.setContentText(
                "Book: " +
                book.getTitle() +
                "\n\n" +
                "Your request will be sent to the staff."
        );

        java.util.Optional<ButtonType> result =
                confirm.showAndWait();

        if (!result.isPresent() ||
                result.get() != ButtonType.OK) {

            return;
        }

        // =====================================================
        // DATABASE
        // =====================================================

        try (
                Connection conn =
                        DBConnection.getConnection()
        ) {

            // =================================================
            // CHECK CURRENT QUANTITY
            // =================================================

            String quantitySQL =
                    "SELECT quantity " +
                    "FROM books " +
                    "WHERE book_id = ?";

            try (
                    PreparedStatement quantityStmt =
                            conn.prepareStatement(quantitySQL)
            ) {

                quantityStmt.setInt(
                        1,
                        book.getBookId()
                );

                try (
                        ResultSet quantityRs =
                                quantityStmt.executeQuery()
                ) {

                    if (!quantityRs.next()) {

                        showAlert(
                                Alert.AlertType.ERROR,
                                "Error",
                                "Book not found."
                        );

                        return;
                    }

                    int currentQuantity =
                            quantityRs.getInt("quantity");

                    if (currentQuantity <= 0) {

                        showAlert(
                                Alert.AlertType.WARNING,
                                "Book Unavailable",
                                "Sorry, this book is currently unavailable."
                        );

                        loadBooks(
                                table,
                                search,
                                message
                        );

                        return;
                    }
                }
            }

            // =================================================
            // CHECK ALREADY BORROWED
            // =================================================

            String borrowedSQL =
                    "SELECT issue_id " +
                    "FROM issue_books " +
                    "WHERE user_id = ? " +
                    "AND book_id = ? " +
                    "AND status = 'ISSUED'";

            try (
                    PreparedStatement borrowedStmt =
                            conn.prepareStatement(borrowedSQL)
            ) {

                borrowedStmt.setInt(
                        1,
                        userId
                );

                borrowedStmt.setInt(
                        2,
                        book.getBookId()
                );

                try (
                        ResultSet borrowedRs =
                                borrowedStmt.executeQuery()
                ) {

                    if (borrowedRs.next()) {

                        showAlert(
                                Alert.AlertType.WARNING,
                                "Already Borrowed",
                                "You have already borrowed this book."
                        );

                        return;
                    }
                }
            }

            // =================================================
            // CHECK EXISTING REQUEST
            // =================================================

            String requestCheckSQL =
                    "SELECT request_id " +
                    "FROM borrow_requests " +
                    "WHERE user_id = ? " +
                    "AND book_id = ? " +
                    "AND status = 'REQUESTED'";

            try (
                    PreparedStatement requestCheckStmt =
                            conn.prepareStatement(requestCheckSQL)
            ) {

                requestCheckStmt.setInt(
                        1,
                        userId
                );

                requestCheckStmt.setInt(
                        2,
                        book.getBookId()
                );

                try (
                        ResultSet requestRs =
                                requestCheckStmt.executeQuery()
                ) {

                    if (requestRs.next()) {

                        showAlert(
                                Alert.AlertType.INFORMATION,
                                "Already Requested",
                                "You have already sent a request for this book."
                        );

                        return;
                    }
                }
            }

            // =================================================
            // INSERT REQUEST
            // =================================================

            String insertSQL =
                    "INSERT INTO borrow_requests " +
                    "(user_id, book_id, request_date, status) " +
                    "VALUES (?, ?, CURRENT_DATE, 'REQUESTED')";

            try (
                    PreparedStatement insertStmt =
                            conn.prepareStatement(insertSQL)
            ) {

                insertStmt.setInt(
                        1,
                        userId
                );

                insertStmt.setInt(
                        2,
                        book.getBookId()
                );

                insertStmt.executeUpdate();
            }

            // =================================================
            // SUCCESS
            // =================================================

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Request Sent",
                    "Book request sent successfully!\n\n" +
                    "Book: " +
                    book.getTitle() +
                    "\n\n" +
                    "Please wait for staff approval."
            );

            // =================================================
            // REFRESH TABLE
            // =================================================

            loadBooks(
                    table,
                    search,
                    message
            );

        } catch (Exception ex) {

            ex.printStackTrace();

            showAlert(
                    Alert.AlertType.ERROR,
                    "Database Error",
                    "Request failed:\n\n" +
                    ex.getMessage()
            );
        }
    }

    // =========================================================
    // ALERT
    // =========================================================

    private static void showAlert(
            Alert.AlertType type,
            String title,
            String content
    ) {

        Alert alert = new Alert(type);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(content);

        alert.showAndWait();
    }
}