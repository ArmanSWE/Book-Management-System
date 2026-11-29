import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.awt.Desktop;
import java.net.URI;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookManagement {

    private static final ObservableList<Book> bookList =
            FXCollections.observableArrayList();

    private static TableView<Book> table;

    private static TextField bookIdField;
    private static TextField titleField;
    private static TextField isbnField;
    private static TextField yearField;
    private static TextField quantityField;
    private static TextField bookLinkField;
    private static TextField searchField;

    private static Label message;

    // ==================================================
    // SHOW BOOK MANAGEMENT
    // ==================================================

    public static void showBookManagement(Stage dashboardStage) {

        Stage stage = new Stage();

        Label pageTitle = new Label("Book Management");
        pageTitle.setStyle(
                "-fx-font-size: 27px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label subtitle = new Label("Manage your library collection");
        subtitle.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #DCE8FF;"
        );

        VBox titleBox = new VBox(5, pageTitle, subtitle);
        titleBox.setAlignment(Pos.CENTER_LEFT);

        Label bookIcon = new Label("BOOKS");
        bookIcon.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;" +
                "-fx-border-color: #8FB5FF;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 10 16 10 16;"
        );

        HBox headerBar = new HBox(titleBox, bookIcon);
        headerBar.setAlignment(Pos.CENTER_LEFT);
        headerBar.setSpacing(20);
        headerBar.setPadding(new Insets(22, 28, 22, 28));

        HBox.setHgrow(titleBox, Priority.ALWAYS);

        headerBar.setStyle(
                "-fx-background-color: linear-gradient(to right, #102A56, #2457A6);" +
                "-fx-background-radius: 0 0 16 16;"
        );

        // SEARCH SECTION

        Label searchLabel = new Label("Search Books");
        searchLabel.setStyle(
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #17345F;"
        );

        searchField = new TextField();
        searchField.setPromptText("Search by book title or ISBN...");
        searchField.setPrefWidth(390);
        searchField.setPrefHeight(40);
        searchField.setStyle(fieldStyle());

        Button searchButton = new Button("Search");
        Button showAllButton = new Button("Show All");

        styleButton(searchButton, "#2457A6");

        showAllButton.setStyle(
                "-fx-background-color: #E8F0FC;" +
                "-fx-text-fill: #204B87;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 10 20 10 20;" +
                "-fx-cursor: hand;"
        );

        HBox searchControls = new HBox(
                12, searchField, searchButton, showAllButton
        );
        searchControls.setAlignment(Pos.CENTER_LEFT);

        VBox searchCard = new VBox(13, searchLabel, searchControls);
        searchCard.setPadding(new Insets(20));
        searchCard.setStyle(cardStyle());

        // TABLE

        table = new TableView<>();
        table.setPrefHeight(330);
        table.setMinHeight(250);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.getSelectionModel().setSelectionMode(
                SelectionMode.SINGLE
        );

        table.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #DCE5F1;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;"
        );

        TableColumn<Book, Number> idColumn =
                new TableColumn<>("Book ID");

        idColumn.setCellValueFactory(
                data -> data.getValue().bookIdProperty()
        );
        idColumn.setMinWidth(75);

        TableColumn<Book, String> titleColumn =
                new TableColumn<>("Book Title");

        titleColumn.setCellValueFactory(
                data -> data.getValue().titleProperty()
        );
        titleColumn.setMinWidth(170);

        TableColumn<Book, String> isbnColumn =
                new TableColumn<>("ISBN");

        isbnColumn.setCellValueFactory(
                data -> data.getValue().isbnProperty()
        );
        isbnColumn.setMinWidth(125);

        TableColumn<Book, Number> yearColumn =
                new TableColumn<>("Publication Year");

        yearColumn.setCellValueFactory(
                data -> data.getValue().publicationYearProperty()
        );
        yearColumn.setMinWidth(110);

        TableColumn<Book, Number> quantityColumn =
                new TableColumn<>("Quantity");

        quantityColumn.setCellValueFactory(
                data -> data.getValue().quantityProperty()
        );
        quantityColumn.setMinWidth(85);

        TableColumn<Book, String> linkColumn =
                new TableColumn<>("Book Link");

        linkColumn.setCellValueFactory(
                data -> data.getValue().bookLinkProperty()
        );
        linkColumn.setMinWidth(100);

        linkColumn.setCellFactory(column ->
                new TableCell<Book, String>() {

                    private final Hyperlink link =
                            new Hyperlink("Open Link");

                    {
                        link.setStyle(
                                "-fx-text-fill: #2457A6;" +
                                "-fx-font-weight: bold;"
                        );

                        link.setOnAction(event -> {

                            String item = getItem();

                            if (item == null || item.trim().isEmpty()) {
                                message.setText("No book link available.");
                                return;
                            }

                            try {

                                String finalUrl = item.trim();

                                if (!finalUrl.startsWith("http://")
                                        && !finalUrl.startsWith("https://")) {
                                    finalUrl = "https://" + finalUrl;
                                }

                                if (Desktop.isDesktopSupported()
                                        && Desktop.getDesktop().isSupported(
                                                Desktop.Action.BROWSE)) {

                                    Desktop.getDesktop().browse(
                                            new URI(finalUrl)
                                    );

                                    message.setText("Book link opened.");

                                } else {
                                    message.setText(
                                            "Desktop browser is not supported."
                                    );
                                }

                            } catch (Exception ex) {
                                ex.printStackTrace();
                                message.setText("Unable to open book link.");
                            }
                        });
                    }

                    @Override
                    protected void updateItem(String item, boolean empty) {

                        super.updateItem(item, empty);

                        if (empty || item == null || item.trim().isEmpty()) {
                            setGraphic(null);
                            setText(null);
                        } else {
                            setGraphic(link);
                            setText(null);
                        }
                    }
                }
        );

        table.getColumns().addAll(
                idColumn,
                titleColumn,
                isbnColumn,
                yearColumn,
                quantityColumn,
                linkColumn
        );

        Label tableTitle = new Label("Book Collection");
        tableTitle.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #17345F;"
        );

        VBox tableCard = new VBox(14, tableTitle, table);
        tableCard.setPadding(new Insets(20));
        tableCard.setStyle(cardStyle());

        // BOOK INFORMATION FORM

        Label formTitle = new Label("Book Information");
        formTitle.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #17345F;"
        );

        bookIdField = new TextField();
        bookIdField.setPromptText("Auto selected");
        bookIdField.setEditable(false);
        bookIdField.setStyle(fieldStyle());

        titleField = new TextField();
        titleField.setPromptText("Enter book title");
        titleField.setStyle(fieldStyle());

        isbnField = new TextField();
        isbnField.setPromptText("Enter ISBN number");
        isbnField.setStyle(fieldStyle());

        yearField = new TextField();
        yearField.setPromptText("e.g. 2024");
        yearField.setStyle(fieldStyle());

        quantityField = new TextField();
        quantityField.setPromptText("Enter quantity");
        quantityField.setStyle(fieldStyle());

        bookLinkField = new TextField();
        bookLinkField.setPromptText("https://...");
        bookLinkField.setStyle(fieldStyle());

        GridPane form = new GridPane();
        form.setHgap(18);
        form.setVgap(13);
        form.setPadding(new Insets(5, 0, 5, 0));

        ColumnConstraints labelColumn = new ColumnConstraints();
        labelColumn.setMinWidth(125);

        ColumnConstraints inputColumn = new ColumnConstraints();
        inputColumn.setHgrow(Priority.ALWAYS);
        inputColumn.setPercentWidth(38);

        ColumnConstraints labelColumn2 = new ColumnConstraints();
        labelColumn2.setMinWidth(125);

        ColumnConstraints inputColumn2 = new ColumnConstraints();
        inputColumn2.setHgrow(Priority.ALWAYS);
        inputColumn2.setPercentWidth(38);

        form.getColumnConstraints().addAll(
                labelColumn,
                inputColumn,
                labelColumn2,
                inputColumn2
        );

        Label idLabel = new Label("Book ID");
        Label titleLabel = new Label("Book Title");
        Label isbnLabel = new Label("ISBN");
        Label yearLabel = new Label("Publication Year");
        Label quantityLabel = new Label("Quantity");
        Label linkLabel = new Label("Book Link");

        for (Label label : new Label[]{
                idLabel, titleLabel, isbnLabel,
                yearLabel, quantityLabel, linkLabel
        }) {
            label.setStyle(
                    "-fx-font-size: 13px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-text-fill: #405675;"
            );
        }

        form.add(idLabel, 0, 0);
        form.add(bookIdField, 1, 0);

        form.add(titleLabel, 2, 0);
        form.add(titleField, 3, 0);

        form.add(isbnLabel, 0, 1);
        form.add(isbnField, 1, 1);

        form.add(yearLabel, 2, 1);
        form.add(yearField, 3, 1);

        form.add(quantityLabel, 0, 2);
        form.add(quantityField, 1, 2);

        form.add(linkLabel, 2, 2);
        form.add(bookLinkField, 3, 2);

        // BUTTONS

        Button addButton = new Button("Add Book");
        Button editButton = new Button("Update Book");
        Button deleteButton = new Button("Delete Book");
        Button clearButton = new Button("Clear");
        Button closeButton = new Button("Close");

        styleButton(addButton, "#2457A6");
        styleButton(editButton, "#167A68");
        styleButton(deleteButton, "#C74747");
        styleButton(clearButton, "#64748B");

        closeButton.setStyle(
                "-fx-background-color: #E8F0FC;" +
                "-fx-text-fill: #204B87;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 10 22 10 22;" +
                "-fx-cursor: hand;"
        );

        HBox buttonBox = new HBox(
                12, addButton, editButton,
                deleteButton, clearButton, closeButton
        );
        buttonBox.setAlignment(Pos.CENTER_LEFT);

        message = new Label();
        message.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #2457A6;"
        );

        VBox formCard = new VBox(
                15, formTitle, form, buttonBox, message
        );
        formCard.setPadding(new Insets(20));
        formCard.setStyle(cardStyle());

        // TABLE SELECTION

        table.getSelectionModel().selectedItemProperty().addListener(
                (ObservableValue<? extends Book> observable,
                 Book oldBook,
                 Book selectedBook) -> {

                    if (selectedBook != null) {

                        bookIdField.setText(
                                String.valueOf(selectedBook.getBookId())
                        );

                        titleField.setText(selectedBook.getTitle());
                        isbnField.setText(selectedBook.getIsbn());

                        yearField.setText(
                                String.valueOf(
                                        selectedBook.getPublicationYear()
                                )
                        );

                        quantityField.setText(
                                String.valueOf(selectedBook.getQuantity())
                        );

                        bookLinkField.setText(selectedBook.getBookLink());

                        message.setText("");
                    }
                }
        );

        // BUTTON ACTIONS

        addButton.setOnAction(event -> addBook());
        editButton.setOnAction(event -> editBook());
        deleteButton.setOnAction(event -> deleteBook());
        clearButton.setOnAction(event -> clearFields());

        closeButton.setOnAction(event -> {

            stage.close();

            if (dashboardStage != null) {
                dashboardStage.show();
                dashboardStage.toFront();
            }
        });

        searchButton.setOnAction(event -> filterBooks());

        showAllButton.setOnAction(event -> {
            searchField.clear();
            filterBooks();
            message.setText("");
        });

        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> filterBooks()
        );

        // MAIN CONTENT

        VBox content = new VBox(
                18, headerBar, searchCard, tableCard, formCard
        );

        content.setPadding(new Insets(0, 24, 24, 24));
        content.setStyle("-fx-background-color: #F3F6FC;");

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);

        scrollPane.setStyle(
                "-fx-background: #F3F6FC;" +
                "-fx-background-color: #F3F6FC;"
        );

        Scene scene = new Scene(scrollPane, 1180, 800);

        stage.setTitle("Manage Books");
        stage.setScene(scene);
        stage.setMinWidth(950);
        stage.setMinHeight(650);

        stage.setOnCloseRequest(event -> {
            if (dashboardStage != null) {
                dashboardStage.show();
                dashboardStage.toFront();
            }
        });

        stage.show();
        loadBooks();
    }

    // DASHBOARD SUPPORT

    public static void showBookManagement() {
        showBookManagement(null);
    }

    // ==================================================
    // FIELD STYLE
    // ==================================================

    private static String fieldStyle() {

        return "-fx-background-color: #FFFFFF;" +
                "-fx-border-color: #D5DFED;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;" +
                "-fx-padding: 10 12 10 12;" +
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #233B5D;";
    }

    // ==================================================
    // CARD STYLE
    // ==================================================

    private static String cardStyle() {

        return "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E1E8F2;" +
                "-fx-border-radius: 12;";
    }

    // ==================================================
    // BUTTON STYLE
    // ==================================================

    private static void styleButton(Button button, String color) {

        button.setStyle(
                "-fx-background-color: " + color + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 10 18 10 18;" +
                "-fx-cursor: hand;"
        );
    }

    // ==================================================
    // LOAD BOOKS
    // ==================================================

    private static void loadBooks() {

        bookList.clear();

        String sql =
                "SELECT book_id, title, isbn, " +
                "publication_year, quantity, book_link " +
                "FROM books ORDER BY book_id";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("isbn"),
                        rs.getInt("publication_year"),
                        rs.getInt("quantity"),
                        rs.getString("book_link")
                );

                bookList.add(book);
            }

            filterBooks();

        } catch (Exception ex) {

            ex.printStackTrace();

            if (message != null) {
                message.setText(
                        "Failed to load books: " + ex.getMessage()
                );
            }
        }
    }

    // ==================================================
    // SEARCH / FILTER
    // ==================================================

    private static void filterBooks() {

        if (table == null) {
            return;
        }

        final String searchText =
                searchField == null
                        ? ""
                        : searchField.getText().trim().toLowerCase();

        FilteredList<Book> filteredData =
                new FilteredList<>(bookList, book -> true);

        filteredData.setPredicate(book -> {

            if (searchText.isEmpty()) {
                return true;
            }

            String title = book.getTitle() == null
                    ? ""
                    : book.getTitle().toLowerCase();

            String isbn = book.getIsbn() == null
                    ? ""
                    : book.getIsbn().toLowerCase();

            return title.contains(searchText)
                    || isbn.contains(searchText);
        });

        SortedList<Book> sortedData = new SortedList<>(filteredData);

        sortedData.comparatorProperty().bind(
                table.comparatorProperty()
        );

        table.setItems(sortedData);
    }

    // ==================================================
    // ADD BOOK
    // ==================================================

    private static void addBook() {

        String title = titleField.getText().trim();
        String isbn = isbnField.getText().trim();
        String yearText = yearField.getText().trim();
        String quantityText = quantityField.getText().trim();
        String bookLink = bookLinkField.getText().trim();

        if (title.isEmpty()
                || isbn.isEmpty()
                || yearText.isEmpty()
                || quantityText.isEmpty()) {

            message.setText("Please fill all required fields.");
            return;
        }

        try {

            int year = Integer.parseInt(yearText);
            int quantity = Integer.parseInt(quantityText);

            if (year <= 0) {
                message.setText("Publication year must be valid.");
                return;
            }

            if (quantity < 0) {
                message.setText("Quantity cannot be negative.");
                return;
            }

            String sql =
                    "INSERT INTO books " +
                    "(title, isbn, publication_year, quantity, book_link) " +
                    "VALUES (?, ?, ?, ?, ?)";

            try (
                    Connection conn = DBConnection.getConnection();
                    PreparedStatement stmt = conn.prepareStatement(sql)
            ) {

                stmt.setString(1, title);
                stmt.setString(2, isbn);
                stmt.setInt(3, year);
                stmt.setInt(4, quantity);
                stmt.setString(5, bookLink);

                int result = stmt.executeUpdate();

                if (result > 0) {
                    message.setText("Book added successfully!");
                    clearFields();
                    loadBooks();
                }
            }

        } catch (NumberFormatException ex) {

            message.setText("Year and Quantity must be numbers.");

        } catch (Exception ex) {

            ex.printStackTrace();
            message.setText(
                    "Failed to add book: " + ex.getMessage()
            );
        }
    }

    // ==================================================
    // EDIT BOOK
    // ==================================================

    private static void editBook() {

        String idText = bookIdField.getText().trim();

        if (idText.isEmpty()) {
            message.setText("Please select a book first.");
            return;
        }

        String title = titleField.getText().trim();
        String isbn = isbnField.getText().trim();
        String yearText = yearField.getText().trim();
        String quantityText = quantityField.getText().trim();
        String bookLink = bookLinkField.getText().trim();

        if (title.isEmpty()
                || isbn.isEmpty()
                || yearText.isEmpty()
                || quantityText.isEmpty()) {

            message.setText("Please fill all required fields.");
            return;
        }

        try {

            int bookId = Integer.parseInt(idText);
            int year = Integer.parseInt(yearText);
            int quantity = Integer.parseInt(quantityText);

            if (year <= 0) {
                message.setText("Publication year must be valid.");
                return;
            }

            if (quantity < 0) {
                message.setText("Quantity cannot be negative.");
                return;
            }

            String sql =
                    "UPDATE books SET " +
                    "title = ?, isbn = ?, publication_year = ?, " +
                    "quantity = ?, book_link = ? " +
                    "WHERE book_id = ?";

            try (
                    Connection conn = DBConnection.getConnection();
                    PreparedStatement stmt = conn.prepareStatement(sql)
            ) {

                stmt.setString(1, title);
                stmt.setString(2, isbn);
                stmt.setInt(3, year);
                stmt.setInt(4, quantity);
                stmt.setString(5, bookLink);
                stmt.setInt(6, bookId);

                int result = stmt.executeUpdate();

                if (result > 0) {
                    message.setText("Book updated successfully!");
                    clearFields();
                    loadBooks();
                } else {
                    message.setText("Book not found.");
                }
            }

        } catch (NumberFormatException ex) {

            message.setText("Year and Quantity must be numbers.");

        } catch (Exception ex) {

            ex.printStackTrace();
            message.setText(
                    "Failed to update book: " + ex.getMessage()
            );
        }
    }

    // ==================================================
    // DELETE BOOK - PERMANENT DELETE
    // ==================================================

    private static void deleteBook() {

        String idText = bookIdField.getText().trim();

        if (idText.isEmpty()) {
            message.setText("Please select a book first.");
            return;
        }

        final int bookId;

        try {
            bookId = Integer.parseInt(idText);
        } catch (NumberFormatException ex) {
            message.setText("Invalid Book ID.");
            return;
        }

        String[] deleteQueries = {

                // Delete fines linked to issue history
                "DELETE FROM fines WHERE borrow_id IN " +
                "(SELECT issue_id FROM issue_books WHERE book_id = ?)",

                // Delete issue history
                "DELETE FROM issue_books WHERE book_id = ?",

                // Delete borrow requests
                "DELETE FROM borrow_requests WHERE book_id = ?",

                // Delete borrow records
                "DELETE FROM borrow_records WHERE book_id = ?",

                // Delete book authors
                "DELETE FROM book_authors WHERE book_id = ?",

                // Finally delete the book
                "DELETE FROM books WHERE book_id = ?"
        };

        try (Connection conn = DBConnection.getConnection()) {

            conn.setAutoCommit(false);

            try {

                int deletedBooks = 0;

                for (int i = 0; i < deleteQueries.length; i++) {

                    try (PreparedStatement stmt =
                                 conn.prepareStatement(deleteQueries[i])) {

                        stmt.setInt(1, bookId);

                        int affectedRows = stmt.executeUpdate();

                        if (i == deleteQueries.length - 1) {
                            deletedBooks = affectedRows;
                        }
                    }
                }

                if (deletedBooks == 0) {

                    conn.rollback();
                    message.setText("Book not found.");
                    return;
                }

                conn.commit();

                message.setText("Book deleted successfully!");

                clearFields();
                loadBooks();

            } catch (Exception ex) {

                conn.rollback();
                throw ex;
            }

        } catch (Exception ex) {

            ex.printStackTrace();

            message.setText(
                    "Failed to delete book: " + ex.getMessage()
            );
        }
    }

    // ==================================================
    // CLEAR FIELDS
    // ==================================================

    private static void clearFields() {

        if (bookIdField != null) {
            bookIdField.clear();
        }

        if (titleField != null) {
            titleField.clear();
        }

        if (isbnField != null) {
            isbnField.clear();
        }

        if (yearField != null) {
            yearField.clear();
        }

        if (quantityField != null) {
            quantityField.clear();
        }

        if (bookLinkField != null) {
            bookLinkField.clear();
        }

        if (table != null) {
            table.getSelectionModel().clearSelection();
        }

        if (message != null) {
            message.setText("");
        }
    }
}