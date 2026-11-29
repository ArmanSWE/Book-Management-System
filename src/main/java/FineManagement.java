import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FineManagement {

    private static final ObservableList<Fine> fineList =
            FXCollections.observableArrayList();

    private static TableView<Fine> table;

    private static final String NAVY = "#142D5E";
    private static final String BLUE = "#2455A4";
    private static final String BACKGROUND = "#F1F5FB";
    private static final String LIGHT_BLUE = "#E8F0FC";

    // =========================================================
    // OPEN FINE MANAGEMENT
    // =========================================================

    public static void showFineManagement() {

        Stage stage = new Stage();

        stage.setTitle("Fine Management");

        // ================= HEADER =================

        Label title = new Label("💰 Fine Management");

        title.setStyle(
                "-fx-font-size: 27px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
                "Manage student fines and payment records"
        );

        subtitle.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #DCE7FA;"
        );

        VBox header = new VBox(
                8,
                title,
                subtitle
        );

        header.setAlignment(Pos.CENTER_LEFT);

        header.setPadding(
                new Insets(25, 30, 25, 30)
        );

        header.setStyle(
                "-fx-background-color: " + NAVY + ";" +
                "-fx-background-radius: 0 0 18 18;"
        );

        // ================= TABLE =================

        table = new TableView<>();

        table.setItems(fineList);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setPrefHeight(500);

        table.setPlaceholder(
                new Label("No fine records found.")
        );

        table.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: transparent;" +
                "-fx-font-size: 13px;"
        );

        // ================= FINE ID =================

        TableColumn<Fine, Integer> fineIdCol =
                new TableColumn<>("Fine ID");

        fineIdCol.setCellValueFactory(
                new PropertyValueFactory<>("fineId")
        );

        // ================= ISSUE ID =================

        TableColumn<Fine, Integer> issueIdCol =
                new TableColumn<>("Issue ID");

        issueIdCol.setCellValueFactory(
                new PropertyValueFactory<>("issueId")
        );

        // ================= STUDENT =================

        TableColumn<Fine, String> studentCol =
                new TableColumn<>("Student");

        studentCol.setCellValueFactory(
                new PropertyValueFactory<>("studentName")
        );

        // ================= BOOK =================

        TableColumn<Fine, String> bookCol =
                new TableColumn<>("Book");

        bookCol.setCellValueFactory(
                new PropertyValueFactory<>("bookTitle")
        );

        // ================= AMOUNT =================

        TableColumn<Fine, Double> amountCol =
                new TableColumn<>("Fine Amount");

        amountCol.setCellValueFactory(
                new PropertyValueFactory<>("amount")
        );

        amountCol.setCellFactory(column ->
                new TableCell<Fine, Double>() {

                    @Override
                    protected void updateItem(
                            Double amount,
                            boolean empty) {

                        super.updateItem(amount, empty);

                        if (empty || amount == null) {

                            setText(null);
                            setStyle("");

                        } else {

                            setText(String.format("%.2f Tk", amount));

                            setStyle(
                                    "-fx-text-fill: #2455A4;" +
                                    "-fx-font-weight: bold;" +
                                    "-fx-alignment: CENTER;"
                            );
                        }
                    }
                }
        );

        // ================= PAID STATUS =================

        TableColumn<Fine, String> statusCol =
                new TableColumn<>("Paid Status");

        statusCol.setCellValueFactory(
                new PropertyValueFactory<>("paidStatus")
        );

        statusCol.setCellFactory(column ->
                new TableCell<Fine, String>() {

                    @Override
                    protected void updateItem(
                            String status,
                            boolean empty) {

                        super.updateItem(status, empty);

                        if (empty || status == null) {

                            setText(null);
                            setStyle("");

                        } else {

                            setText(status);

                            if ("PAID".equalsIgnoreCase(status)) {

                                setStyle(
                                        "-fx-text-fill: #16834A;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-alignment: CENTER;"
                                );

                            } else {

                                setStyle(
                                        "-fx-text-fill: #D97706;" +
                                        "-fx-font-weight: bold;" +
                                        "-fx-alignment: CENTER;"
                                );
                            }
                        }
                    }
                }
        );

        // ================= ADD COLUMNS =================

        table.getColumns().addAll(
                fineIdCol,
                issueIdCol,
                studentCol,
                bookCol,
                amountCol,
                statusCol
        );

        // ================= TABLE CARD =================

        VBox tableCard = new VBox(table);

        tableCard.setPadding(
                new Insets(15)
        );

        tableCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #E0E7F1;" +
                "-fx-border-radius: 14;"
        );

        // ================= BUTTONS =================

        Button refreshButton =
                new Button("↻  Refresh");

        Button markPaidButton =
                new Button("✓  Mark as Paid");

        Button closeButton =
                new Button("Close");

        refreshButton.setPrefSize(145, 43);

        markPaidButton.setPrefSize(165, 43);

        closeButton.setPrefSize(130, 43);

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

        markPaidButton.setStyle(
                "-fx-background-color: #16834A;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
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

        // ================= REFRESH BUTTON =================

        refreshButton.setOnAction(e -> {

            loadFines();

        });

        // ================= MARK AS PAID =================

        markPaidButton.setOnAction(e -> {

            Fine selected =
                    table.getSelectionModel()
                            .getSelectedItem();

            if (selected == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Please select a fine first."
                );

                return;
            }

            if ("PAID".equalsIgnoreCase(
                    selected.getPaidStatus())) {

                showAlert(
                        Alert.AlertType.INFORMATION,
                        "This fine is already PAID."
                );

                return;
            }

            // Confirm payment

            Alert confirm =
                    new Alert(
                            Alert.AlertType.CONFIRMATION
                    );

            confirm.setTitle("Confirm Payment");

            confirm.setHeaderText(null);

            confirm.setContentText(
                    "Mark this fine as PAID?"
            );

            if (confirm.showAndWait()
                    .orElse(ButtonType.CANCEL)
                    == ButtonType.OK) {

                markFineAsPaid(
                        selected.getFineId()
                );
            }
        });

        // ================= CLOSE BUTTON =================

        closeButton.setOnAction(e -> {

            stage.close();

        });

        // ================= BUTTON BOX =================

        HBox buttons =
                new HBox(
                        15,
                        refreshButton,
                        markPaidButton,
                        closeButton
                );

        buttons.setAlignment(
                Pos.CENTER
        );

        buttons.setPadding(
                new Insets(20, 0, 5, 0)
        );

        // ================= MAIN CONTENT =================

        VBox content = new VBox(
                20,
                tableCard,
                buttons
        );

        content.setPadding(
                new Insets(25, 30, 25, 30)
        );

        content.setAlignment(
                Pos.CENTER
        );

        VBox.setVgrow(
                tableCard,
                Priority.ALWAYS
        );

        // ================= ROOT =================

        BorderPane root = new BorderPane();

        root.setTop(header);

        root.setCenter(content);

        root.setStyle(
                "-fx-background-color: " + BACKGROUND + ";"
        );

        // ================= SCENE =================

        Scene scene =
                new Scene(
                        root,
                        1100,
                        650
                );

        stage.setScene(scene);

        stage.setMinWidth(900);

        stage.setMinHeight(550);

        stage.show();

        // ================= LOAD DATA =================

        loadFines();
    }

    // =========================================================
    // SYNCHRONIZE RETURNED BOOKS WITH FINES TABLE
    // =========================================================

    private static void createMissingFines() {

        String sql =
                "INSERT INTO fines " +
                "(borrow_id, amount, paid_status) " +

                "SELECT " +
                "ib.issue_id, " +

                "GREATEST(" +
                "DATEDIFF(ib.return_date, ib.due_date), " +
                "0" +
                ") * 10.00, " +

                "'UNPAID' " +

                "FROM issue_books ib " +

                "WHERE ib.status = 'RETURNED' " +

                "AND ib.return_date IS NOT NULL " +

                "ON DUPLICATE KEY UPDATE " +

                "amount = VALUES(amount)";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.executeUpdate();

        } catch (SQLException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Could not create automatic fines:\n" +
                    e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // LOAD FINES
    // =========================================================

    private static void loadFines() {

        /*
         * First automatically create missing fine records
         * for returned books.
         */

        createMissingFines();

        fineList.clear();

        String sql =
                "SELECT " +

                "f.fine_id, " +

                "f.borrow_id, " +

                "u.name AS student_name, " +

                "b.title AS book_title, " +

                "f.amount, " +

                "f.paid_status " +

                "FROM fines f " +

                "JOIN issue_books ib " +
                "ON f.borrow_id = ib.issue_id " +

                "JOIN users u " +
                "ON ib.user_id = u.user_id " +

                "JOIN books b " +
                "ON ib.book_id = b.book_id " +

                "ORDER BY f.fine_id DESC";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                int fineId =
                        rs.getInt("fine_id");

                int issueId =
                        rs.getInt("borrow_id");

                String studentName =
                        rs.getString("student_name");

                String bookTitle =
                        rs.getString("book_title");

                double amount =
                        rs.getDouble("amount");

                String paidStatus =
                        rs.getString("paid_status");

                fineList.add(
                        new Fine(
                                fineId,
                                issueId,
                                studentName,
                                bookTitle,
                                amount,
                                paidStatus
                        )
                );
            }

        } catch (SQLException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Error loading fines:\n" +
                    e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // MARK FINE AS PAID
    // =========================================================

    private static void markFineAsPaid(
            int fineId) {

        String sql =
                "UPDATE fines " +
                "SET paid_status = 'PAID' " +
                "WHERE fine_id = ?";

        try (
                Connection con =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    fineId
            );

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                showAlert(
                        Alert.AlertType.INFORMATION,
                        "Fine marked as PAID successfully."
                );

                loadFines();

            } else {

                showAlert(
                        Alert.AlertType.ERROR,
                        "Fine could not be updated."
                );
            }

        } catch (SQLException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Error updating fine:\n" +
                    e.getMessage()
            );

            e.printStackTrace();
        }
    }

    // =========================================================
    // ALERT
    // =========================================================

    private static void showAlert(
            Alert.AlertType type,
            String message) {

        Alert alert =
                new Alert(type);

        alert.setTitle(
                "Fine Management"
        );

        alert.setHeaderText(null);

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    // =========================================================
    // FINE MODEL CLASS
    // =========================================================

    public static class Fine {

        private final int fineId;

        private final int issueId;

        private final String studentName;

        private final String bookTitle;

        private final double amount;

        private final String paidStatus;

        public Fine(
                int fineId,
                int issueId,
                String studentName,
                String bookTitle,
                double amount,
                String paidStatus) {

            this.fineId =
                    fineId;

            this.issueId =
                    issueId;

            this.studentName =
                    studentName;

            this.bookTitle =
                    bookTitle;

            this.amount =
                    amount;

            this.paidStatus =
                    paidStatus;
        }

        public int getFineId() {

            return fineId;
        }

        public int getIssueId() {

            return issueId;
        }

        public String getStudentName() {

            return studentName;
        }

        public String getBookTitle() {

            return bookTitle;
        }

        public double getAmount() {

            return amount;
        }

        public String getPaidStatus() {

            return paidStatus;
        }
    }
}