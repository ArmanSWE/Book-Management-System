import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class BookRequests {

    private static TableView<RequestData> table;
    private static ObservableList<RequestData> requestList;

    private static final String NAVY = "#142D5E";
    private static final String BLUE = "#2455A4";
    private static final String BACKGROUND = "#F1F5FB";
    private static final String LIGHT_BLUE = "#E8F0FC";

    public static void showBookRequests() {

        Stage stage = new Stage();
        stage.setTitle("Book Requests");

        // ================= HEADER =================

        Label title = new Label("📚 Book Requests");

        title.setStyle(
                "-fx-font-size: 27px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
                "Manage student book borrowing requests"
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

        // ================= TABLE =================

        table = new TableView<>();
        requestList = FXCollections.observableArrayList();

        TableColumn<RequestData, Integer> requestIdCol =
                new TableColumn<>("Request ID");

        requestIdCol.setCellValueFactory(
                new PropertyValueFactory<>("requestId")
        );

        TableColumn<RequestData, Integer> userIdCol =
                new TableColumn<>("User ID");

        userIdCol.setCellValueFactory(
                new PropertyValueFactory<>("userId")
        );

        TableColumn<RequestData, String> studentNameCol =
                new TableColumn<>("Student Name");

        studentNameCol.setCellValueFactory(
                new PropertyValueFactory<>("studentName")
        );

        TableColumn<RequestData, Integer> bookIdCol =
                new TableColumn<>("Book ID");

        bookIdCol.setCellValueFactory(
                new PropertyValueFactory<>("bookId")
        );

        TableColumn<RequestData, String> bookTitleCol =
                new TableColumn<>("Book Title");

        bookTitleCol.setCellValueFactory(
                new PropertyValueFactory<>("bookTitle")
        );

        TableColumn<RequestData, String> requestDateCol =
                new TableColumn<>("Request Date");

        requestDateCol.setCellValueFactory(
                new PropertyValueFactory<>("requestDate")
        );

        TableColumn<RequestData, String> statusCol =
                new TableColumn<>("Status");

        statusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        table.getColumns().addAll(
                requestIdCol,
                userIdCol,
                studentNameCol,
                bookIdCol,
                bookTitleCol,
                requestDateCol,
                statusCol
        );

        table.setItems(requestList);

        table.setPrefHeight(450);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setPlaceholder(
                new Label("No pending book requests found.")
        );

        table.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: transparent;" +
                "-fx-font-size: 13px;"
        );

        // ================= TABLE CARD =================

        VBox tableCard = new VBox(table);

        tableCard.setPadding(new Insets(15));

        tableCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #E0E7F1;" +
                "-fx-border-radius: 14;"
        );

        // ================= BUTTONS =================

        Button acceptButton = new Button("✓  Accept");
        Button rejectButton = new Button("✕  Reject");
        Button refreshButton = new Button("↻  Refresh");
        Button closeButton = new Button("Close");

        acceptButton.setPrefSize(140, 43);
        rejectButton.setPrefSize(140, 43);
        refreshButton.setPrefSize(140, 43);
        closeButton.setPrefSize(140, 43);

        acceptButton.setStyle(
                "-fx-background-color: #2455A4;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        rejectButton.setStyle(
                "-fx-background-color: #D9534F;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        refreshButton.setStyle(
                "-fx-background-color: " + LIGHT_BLUE + ";" +
                "-fx-text-fill: " + NAVY + ";" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #C8D7EF;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;"
        );

        closeButton.setStyle(
                "-fx-background-color: #F1F5FB;" +
                "-fx-text-fill: " + NAVY + ";" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #D5DFEE;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;"
        );

        acceptButton.setOnAction(
                e -> acceptRequest()
        );

        rejectButton.setOnAction(
                e -> rejectRequest()
        );

        refreshButton.setOnAction(
                e -> loadRequests()
        );

        closeButton.setOnAction(
                e -> stage.close()
        );

        HBox buttons = new HBox(
                15,
                acceptButton,
                rejectButton,
                refreshButton,
                closeButton
        );

        buttons.setAlignment(Pos.CENTER);
        buttons.setPadding(new Insets(20, 0, 5, 0));

        // ================= MAIN LAYOUT =================

        VBox content = new VBox(
                20,
                tableCard,
                buttons
        );

        content.setPadding(new Insets(25, 30, 25, 30));
        content.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();

        root.setTop(header);
        root.setCenter(content);

        root.setStyle(
                "-fx-background-color: " + BACKGROUND + ";"
        );

        Scene scene = new Scene(root, 1100, 650);

        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(550);
        stage.show();

        loadRequests();
    }


    // =========================================================
    // LOAD REQUESTS
    // =========================================================

    private static void loadRequests() {

        requestList.clear();

        String sql =
                "SELECT br.request_id, " +
                "br.user_id, " +
                "u.name AS student_name, " +
                "br.book_id, " +
                "b.title AS book_title, " +
                "br.request_date, " +
                "br.status " +
                "FROM borrow_requests br " +
                "JOIN users u ON br.user_id = u.user_id " +
                "JOIN books b ON br.book_id = b.book_id " +
                "WHERE br.status = 'REQUESTED' " +
                "ORDER BY br.request_id DESC";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                RequestData data =
                        new RequestData(
                                rs.getInt("request_id"),
                                rs.getInt("user_id"),
                                rs.getString("student_name"),
                                rs.getInt("book_id"),
                                rs.getString("book_title"),
                                rs.getString("request_date"),
                                rs.getString("status")
                        );

                requestList.add(data);
            }

        } catch (SQLException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Database Error",
                    e.getMessage()
            );
        }
    }


    // =========================================================
    // ACCEPT REQUEST
    // =========================================================

    private static void acceptRequest() {

        RequestData selected =
                table.getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "No Request Selected",
                    "Please select a request first."
            );

            return;
        }

        DatePicker dueDatePicker =
                new DatePicker(
                        LocalDate.now().plusDays(7)
                );

        VBox box = new VBox(
                10,
                new Label("Select Due Date:"),
                dueDatePicker
        );

        box.setPadding(new Insets(10));

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle("Accept Request");

        alert.setHeaderText(
                "Accept request #" +
                selected.getRequestId()
        );

        alert.getDialogPane()
                .setContent(box);

        ButtonType acceptType =
                new ButtonType(
                        "Accept",
                        ButtonBar.ButtonData.OK_DONE
                );

        ButtonType cancelType =
                new ButtonType(
                        "Cancel",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        alert.getButtonTypes().setAll(
                acceptType,
                cancelType
        );

        alert.showAndWait()
                .ifPresent(result -> {

                    if (result == acceptType) {

                        LocalDate dueDate =
                                dueDatePicker.getValue();

                        if (dueDate == null) {

                            showAlert(
                                    Alert.AlertType.WARNING,
                                    "Invalid Date",
                                    "Please select a due date."
                            );

                            return;
                        }

                        processAccept(
                                selected,
                                dueDate
                        );
                    }
                });
    }


    // =========================================================
    // PROCESS ACCEPT
    // =========================================================

    private static void processAccept(
            RequestData selected,
            LocalDate dueDate
    ) {

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            con.setAutoCommit(false);

            // 1. CHECK BOOK AVAILABILITY

            String checkBookSql =
                    "SELECT quantity " +
                    "FROM books " +
                    "WHERE book_id = ? " +
                    "FOR UPDATE";

            int quantity;

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    checkBookSql
                            )
            ) {

                ps.setInt(
                        1,
                        selected.getBookId()
                );

                ResultSet rs =
                        ps.executeQuery();

                if (!rs.next()) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Book Not Found",
                            "The requested book was not found."
                    );

                    return;
                }

                quantity =
                        rs.getInt("quantity");
            }


            // 2. CHECK QUANTITY

            if (quantity <= 0) {

                con.rollback();

                updateUnavailableRequest(
                        selected.getRequestId()
                );

                showAlert(
                        Alert.AlertType.WARNING,
                        "Book Unavailable",
                        "This book is currently unavailable."
                );

                loadRequests();

                return;
            }


            // 3. CHECK REQUEST IS STILL REQUESTED

            String checkRequestSql =
                    "SELECT request_id " +
                    "FROM borrow_requests " +
                    "WHERE request_id = ? " +
                    "AND status = 'REQUESTED' " +
                    "FOR UPDATE";

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    checkRequestSql
                            )
            ) {

                ps.setInt(
                        1,
                        selected.getRequestId()
                );

                ResultSet rs =
                        ps.executeQuery();

                if (!rs.next()) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.WARNING,
                            "Request Changed",
                            "This request is no longer available."
                    );

                    loadRequests();

                    return;
                }
            }


            // 4. CHECK ALREADY BORROWED

            String checkIssueSql =
                    "SELECT issue_id " +
                    "FROM issue_books " +
                    "WHERE user_id = ? " +
                    "AND book_id = ? " +
                    "AND status = 'ISSUED' " +
                    "FOR UPDATE";

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    checkIssueSql
                            )
            ) {

                ps.setInt(
                        1,
                        selected.getUserId()
                );

                ps.setInt(
                        2,
                        selected.getBookId()
                );

                ResultSet rs =
                        ps.executeQuery();

                if (rs.next()) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.WARNING,
                            "Already Borrowed",
                            "This student already has this book."
                    );

                    return;
                }
            }


            // 5. CREATE ISSUE RECORD

            String insertIssueSql =
                    "INSERT INTO issue_books " +
                    "(user_id, book_id, issue_date, due_date, status) " +
                    "VALUES (?, ?, ?, ?, 'ISSUED')";

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    insertIssueSql
                            )
            ) {

                ps.setInt(
                        1,
                        selected.getUserId()
                );

                ps.setInt(
                        2,
                        selected.getBookId()
                );

                ps.setDate(
                        3,
                        java.sql.Date.valueOf(
                                LocalDate.now()
                        )
                );

                ps.setDate(
                        4,
                        java.sql.Date.valueOf(
                                dueDate
                        )
                );

                ps.executeUpdate();
            }


            // 6. DECREASE BOOK QUANTITY

            String updateBookSql =
                    "UPDATE books " +
                    "SET quantity = quantity - 1 " +
                    "WHERE book_id = ? " +
                    "AND quantity > 0";

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    updateBookSql
                            )
            ) {

                ps.setInt(
                        1,
                        selected.getBookId()
                );

                int updated =
                        ps.executeUpdate();

                if (updated == 0) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Issue Failed",
                            "Book quantity could not be updated."
                    );

                    return;
                }
            }


            // 7. UPDATE REQUEST STATUS

            String updateRequestSql =
                    "UPDATE borrow_requests " +
                    "SET status = 'ACCEPTED' " +
                    "WHERE request_id = ? " +
                    "AND status = 'REQUESTED'";

            try (
                    PreparedStatement ps =
                            con.prepareStatement(
                                    updateRequestSql
                            )
            ) {

                ps.setInt(
                        1,
                        selected.getRequestId()
                );

                int updated =
                        ps.executeUpdate();

                if (updated == 0) {

                    con.rollback();

                    showAlert(
                            Alert.AlertType.ERROR,
                            "Accept Failed",
                            "Request status could not be updated."
                    );

                    return;
                }
            }


            // 8. COMMIT

            con.commit();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Success",
                    "Book request accepted.\n" +
                    "The book has been issued to the student."
            );

            loadRequests();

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
    // UNAVAILABLE REQUEST
    // =========================================================

    private static void updateUnavailableRequest(
            int requestId
    ) {

        String sql =
                "UPDATE borrow_requests " +
                "SET status = 'UNAVAILABLE' " +
                "WHERE request_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    requestId
            );

            ps.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }


    // =========================================================
    // REJECT REQUEST
    // =========================================================

    private static void rejectRequest() {

        RequestData selected =
                table.getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "No Request Selected",
                    "Please select a request first."
            );

            return;
        }

        Alert confirm =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        confirm.setTitle("Reject Request");

        confirm.setHeaderText(
                "Reject request #" +
                selected.getRequestId()
        );

        confirm.setContentText(
                "Are you sure you want to reject this book request?"
        );

        ButtonType rejectType =
                new ButtonType(
                        "Reject",
                        ButtonBar.ButtonData.OK_DONE
                );

        ButtonType cancelType =
                new ButtonType(
                        "Cancel",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        confirm.getButtonTypes().setAll(
                rejectType,
                cancelType
        );

        confirm.showAndWait()
                .ifPresent(result -> {

                    if (result == rejectType) {

                        updateRejectedRequest(
                                selected.getRequestId()
                        );

                        loadRequests();
                    }
                });
    }


    // =========================================================
    // UPDATE REJECTED REQUEST
    // =========================================================

    private static void updateRejectedRequest(
            int requestId
    ) {

        String sql =
                "UPDATE borrow_requests " +
                "SET status = 'REJECTED' " +
                "WHERE request_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    requestId
            );

            int result =
                    ps.executeUpdate();

            if (result > 0) {

                showAlert(
                        Alert.AlertType.INFORMATION,
                        "Rejected",
                        "Book request rejected successfully."
                );
            }

        } catch (SQLException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Database Error",
                    e.getMessage()
            );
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

        Alert alert =
                new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}