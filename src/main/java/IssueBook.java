import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class IssueBook extends JFrame {

    private JTextField userIdField;
    private JTextField bookIdField;
    private JTextField dueDateField;

    private JTable table;
    private DefaultTableModel tableModel;

    private boolean returnMode;

    public IssueBook() {
        this(false);
    }

    public IssueBook(boolean returnMode) {

        this.returnMode = returnMode;

        setTitle(returnMode ? "Return Book" : "Issue Book");
        setSize(1400, 760);
        setMinimumSize(new Dimension(1050, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        Color navy = new Color(18, 48, 91);
        Color blue = new Color(27, 112, 190);
        Color background = new Color(239, 245, 253);
        Color textColor = new Color(39, 57, 82);
        Color borderColor = new Color(211, 224, 241);

        JPanel mainPanel = new JPanel(new BorderLayout(0, 22));
        mainPanel.setBackground(background);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(22, 26, 24, 26));

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(navy);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));

        JPanel headingText = new JPanel();
        headingText.setOpaque(false);
        headingText.setLayout(new BoxLayout(headingText, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(returnMode ? "RETURN BOOK" : "ISSUE BOOK");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 25));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel(
                returnMode
                        ? "Manage returned books and review return records"
                        : "Issue books to students and manage lending records"
        );

        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(207, 224, 245));

        headingText.add(titleLabel);
        headingText.add(Box.createVerticalStrut(5));
        headingText.add(subtitleLabel);

        headerPanel.add(headingText, BorderLayout.WEST);

        JLabel badge = new JLabel(
                returnMode ? "RETURN MANAGEMENT" : "LIBRARY MANAGEMENT"
        );

        badge.setFont(new Font("Segoe UI", Font.BOLD, 12));
        badge.setForeground(Color.WHITE);
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(112, 159, 211)),
                BorderFactory.createEmptyBorder(9, 13, 9, 13)
        ));

        headerPanel.add(badge, BorderLayout.EAST);

        // INPUT CARD
        JPanel formCard = new JPanel(new BorderLayout(0, 16));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(20, 22, 20, 22)
        ));

        JLabel formTitle = new JLabel("Transaction Details");
        formTitle.setFont(new Font("Segoe UI", Font.BOLD, 17));
        formTitle.setForeground(navy);

        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);

        userIdField = new JTextField();
        bookIdField = new JTextField();
        dueDateField = new JTextField();

        styleInput(userIdField, borderColor, textColor);
        styleInput(bookIdField, borderColor, textColor);
        styleInput(dueDateField, borderColor, textColor);

        userIdField.setToolTipText("Enter User ID");
        bookIdField.setToolTipText("Enter Book ID");
        dueDateField.setToolTipText("Enter date in yyyy-MM-dd format");

        JLabel userLabel = createFieldLabel("USER ID");
        JLabel bookLabel = createFieldLabel("BOOK ID");
        JLabel dueLabel = createFieldLabel("DUE DATE");

        JButton calendarButton = createActionButton(
                "Calendar", new Color(80, 105, 137)
        );

        calendarButton.addActionListener(e -> showCalendar());

        JButton actionButton;

        if (!returnMode) {
            actionButton = createActionButton("Issue Book", blue);
            actionButton.addActionListener(e -> issueBook());
        } else {
            actionButton = createActionButton(
                    "Return Book", new Color(22, 137, 112)
            );
            actionButton.addActionListener(e -> returnBook());
        }

        JButton clearButton = createActionButton(
                "Clear", new Color(93, 112, 137)
        );

        clearButton.addActionListener(e -> clearFields());

        JButton closeButton = createActionButton(
                "Close", new Color(190, 70, 78)
        );

        closeButton.addActionListener(e -> dispose());

        // FIXED GRID LAYOUT
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weighty = 0;

        gbc.gridx = 0;
        gbc.weightx = 0;
        fieldsPanel.add(userLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.ipadx = 45;
        fieldsPanel.add(userIdField, gbc);
        gbc.ipadx = 0;

        gbc.gridx = 2;
        gbc.weightx = 0;
        fieldsPanel.add(bookLabel, gbc);

        gbc.gridx = 3;
        gbc.weightx = 1;
        gbc.ipadx = 45;
        fieldsPanel.add(bookIdField, gbc);
        gbc.ipadx = 0;

        int nextColumn = 4;

        if (!returnMode) {

            gbc.gridx = nextColumn++;
            gbc.weightx = 0;
            fieldsPanel.add(dueLabel, gbc);

            gbc.gridx = nextColumn++;
            gbc.weightx = 1;
            gbc.ipadx = 35;
            fieldsPanel.add(dueDateField, gbc);
            gbc.ipadx = 0;

            gbc.gridx = nextColumn++;
            gbc.weightx = 0;
            fieldsPanel.add(calendarButton, gbc);
        }

        gbc.gridx = nextColumn++;
        gbc.weightx = 0;
        fieldsPanel.add(actionButton, gbc);

        gbc.gridx = nextColumn++;
        fieldsPanel.add(clearButton, gbc);

        gbc.gridx = nextColumn;
        fieldsPanel.add(closeButton, gbc);

        formCard.add(formTitle, BorderLayout.NORTH);
        formCard.add(fieldsPanel, BorderLayout.CENTER);

        // TABLE
        String[] columns = {
                "Issue ID", "User ID", "Student Name", "Book ID",
                "Book Title", "ISBN", "Issue Date", "Due Date",
                "Return Date", "Status", "Fine"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);

        table.setRowHeight(36);
        table.setAutoCreateRowSorter(true);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setForeground(textColor);
        table.setBackground(Color.WHITE);
        table.setSelectionBackground(new Color(218, 235, 253));
        table.setSelectionForeground(navy);
        table.setGridColor(new Color(230, 237, 246));
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);

        JTableHeader tableHeader = table.getTableHeader();

        tableHeader.setFont(new Font("Segoe UI", Font.BOLD, 13));
        tableHeader.setForeground(Color.WHITE);
        tableHeader.setBackground(navy);
        tableHeader.setPreferredSize(new Dimension(0, 43));
        tableHeader.setReorderingAllowed(false);

        int[] widths = {
                80, 80, 155, 80, 190, 135, 115, 115, 115, 100, 85
        };

        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i)
                    .setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(borderColor));
        scrollPane.getViewport().setBackground(Color.WHITE);

        JPanel tableCard = new JPanel(new BorderLayout(0, 13));
        tableCard.setBackground(Color.WHITE);
        tableCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)
        ));

        JPanel tableHeading = new JPanel(new BorderLayout());
        tableHeading.setOpaque(false);

        JLabel recordsTitle = new JLabel("Issue Records");
        recordsTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        recordsTitle.setForeground(navy);

        JLabel recordsSubtitle = new JLabel(
                "View and review book transaction details"
        );

        recordsSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        recordsSubtitle.setForeground(new Color(119, 135, 156));

        tableHeading.add(recordsTitle, BorderLayout.WEST);
        tableHeading.add(recordsSubtitle, BorderLayout.CENTER);

        tableCard.add(tableHeading, BorderLayout.NORTH);
        tableCard.add(scrollPane, BorderLayout.CENTER);

        JPanel contentPanel = new JPanel(new BorderLayout(0, 18));
        contentPanel.setOpaque(false);
        contentPanel.add(formCard, BorderLayout.NORTH);
        contentPanel.add(tableCard, BorderLayout.CENTER);

        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);

        loadIssues();
    }

    // DESIGN METHODS
    private JLabel createFieldLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 11));
        label.setForeground(new Color(77, 96, 122));

        return label;
    }

    private void styleInput(
            JTextField field,
            Color borderColor,
            Color textColor
    ) {

        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(textColor);
        field.setBackground(Color.WHITE);

        field.setPreferredSize(new Dimension(165, 40));
        field.setMinimumSize(new Dimension(145, 40));

        field.setEditable(true);
        field.setEnabled(true);
        field.setFocusable(true);
        field.setCaretColor(textColor);

        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
    }

    private JButton createActionButton(String text, Color color) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(112, 39));
        button.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        Color hoverColor = color.darker();

        button.addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(hoverColor);
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    // CALENDAR
    private void showCalendar() {

        JSpinner dateSpinner =
                new JSpinner(
                        new SpinnerDateModel(
                                new Date(),
                                null,
                                null,
                                Calendar.DAY_OF_MONTH
                        )
                );

        JSpinner.DateEditor dateEditor =
                new JSpinner.DateEditor(
                        dateSpinner,
                        "yyyy-MM-dd"
                );

        dateSpinner.setEditor(dateEditor);

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        dateSpinner,
                        "Select Due Date",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

        if (result == JOptionPane.OK_OPTION) {

            Date selectedDate =
                    (Date) dateSpinner.getValue();

            SimpleDateFormat sdf =
                    new SimpleDateFormat("yyyy-MM-dd");

            dueDateField.setText(sdf.format(selectedDate));
        }
    }

    // ISSUE BOOK
    private void issueBook() {

        String userText = userIdField.getText().trim();
        String bookText = bookIdField.getText().trim();
        String dueText = dueDateField.getText().trim();

        if (userText.isEmpty()
                || bookText.isEmpty()
                || dueText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill User ID, Book ID and Due Date.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int userId;
        int bookId;

        try {

            userId = Integer.parseInt(userText);
            bookId = Integer.parseInt(bookText);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "User ID and Book ID must be numbers.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        java.sql.Date dueDate;

        try {

            SimpleDateFormat sdf =
                    new SimpleDateFormat("yyyy-MM-dd");

            sdf.setLenient(false);

            Date parsedDate = sdf.parse(dueText);

            dueDate = new java.sql.Date(parsedDate.getTime());

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Due Date.\n\nUse format: yyyy-MM-dd",
                    "Date Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        java.sql.Date today =
                new java.sql.Date(System.currentTimeMillis());

        if (dueDate.before(today)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Due Date cannot be before today.",
                    "Date Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            String userSQL =
                    "SELECT user_id FROM users WHERE user_id=?";

            PreparedStatement userStmt =
                    con.prepareStatement(userSQL);

            userStmt.setInt(1, userId);

            ResultSet userRs = userStmt.executeQuery();

            if (!userRs.next()) {

                userRs.close();
                userStmt.close();
                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "User ID not found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            userRs.close();
            userStmt.close();

            String bookSQL =
                    "SELECT book_id, title, quantity " +
                    "FROM books WHERE book_id=? FOR UPDATE";

            PreparedStatement bookStmt =
                    con.prepareStatement(bookSQL);

            bookStmt.setInt(1, bookId);

            ResultSet bookRs = bookStmt.executeQuery();

            if (!bookRs.next()) {

                bookRs.close();
                bookStmt.close();
                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "Book ID not found.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            int quantity = bookRs.getInt("quantity");
            String title = bookRs.getString("title");

            bookRs.close();
            bookStmt.close();

            if (quantity <= 0) {

                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "This book is not available.",
                        "Book Unavailable",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            String duplicateSQL =
                    "SELECT issue_id FROM issue_books " +
                    "WHERE user_id=? AND book_id=? " +
                    "AND status='ISSUED' LIMIT 1";

            PreparedStatement duplicateStmt =
                    con.prepareStatement(duplicateSQL);

            duplicateStmt.setInt(1, userId);
            duplicateStmt.setInt(2, bookId);

            ResultSet duplicateRs =
                    duplicateStmt.executeQuery();

            if (duplicateRs.next()) {

                duplicateRs.close();
                duplicateStmt.close();
                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "This user already has this book issued.",
                        "Duplicate Issue",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            duplicateRs.close();
            duplicateStmt.close();

            String issueSQL =
                    "INSERT INTO issue_books " +
                    "(user_id, book_id, issue_date, due_date, status) " +
                    "VALUES (?, ?, CURRENT_DATE, ?, 'ISSUED')";

            PreparedStatement issueStmt =
                    con.prepareStatement(issueSQL);

            issueStmt.setInt(1, userId);
            issueStmt.setInt(2, bookId);
            issueStmt.setDate(3, dueDate);

            issueStmt.executeUpdate();
            issueStmt.close();

            String quantitySQL =
                    "UPDATE books SET quantity = quantity - 1 " +
                    "WHERE book_id=?";

            PreparedStatement quantityStmt =
                    con.prepareStatement(quantitySQL);

            quantityStmt.setInt(1, bookId);

            quantityStmt.executeUpdate();
            quantityStmt.close();

            con.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "Book issued successfully!\n\n" +
                    "Book: " + title +
                    "\nUser ID: " + userId +
                    "\nBook ID: " + bookId +
                    "\nDue Date: " + dueText,
                    "Issue Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();
            loadIssues();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Error issuing book:\n\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // RETURN BOOK
    private void returnBook() {

        String userText = userIdField.getText().trim();
        String bookText = bookIdField.getText().trim();

        if (userText.isEmpty() || bookText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter User ID and Book ID.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int userId;
        int bookId;

        try {

            userId = Integer.parseInt(userText);
            bookId = Integer.parseInt(bookText);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "User ID and Book ID must be numbers.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        Connection con = null;

        try {

            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            String findSQL =
                    "SELECT issue_id, due_date " +
                    "FROM issue_books " +
                    "WHERE user_id=? AND book_id=? " +
                    "AND status='ISSUED' " +
                    "ORDER BY issue_id DESC LIMIT 1 FOR UPDATE";

            PreparedStatement findStmt =
                    con.prepareStatement(findSQL);

            findStmt.setInt(1, userId);
            findStmt.setInt(2, bookId);

            ResultSet rs = findStmt.executeQuery();

            if (!rs.next()) {

                rs.close();
                findStmt.close();
                con.rollback();

                JOptionPane.showMessageDialog(
                        this,
                        "No active issue found for this User ID and Book ID.",
                        "Return Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int issueId = rs.getInt("issue_id");
            java.sql.Date dueDate = rs.getDate("due_date");

            rs.close();
            findStmt.close();

            java.sql.Date returnDate =
                    new java.sql.Date(System.currentTimeMillis());

            long difference =
                    returnDate.getTime() - dueDate.getTime();

            long overdueDays =
                    difference / (1000L * 60L * 60L * 24L);

            if (overdueDays < 0) {
                overdueDays = 0;
            }

            double fineAmount = overdueDays * 10.00;

            String updateIssueSQL =
                    "UPDATE issue_books " +
                    "SET return_date=?, status='RETURNED' " +
                    "WHERE issue_id=?";

            PreparedStatement updateIssueStmt =
                    con.prepareStatement(updateIssueSQL);

            updateIssueStmt.setDate(1, returnDate);
            updateIssueStmt.setInt(2, issueId);

            updateIssueStmt.executeUpdate();
            updateIssueStmt.close();

            String updateBookSQL =
                    "UPDATE books SET quantity = quantity + 1 " +
                    "WHERE book_id=?";

            PreparedStatement updateBookStmt =
                    con.prepareStatement(updateBookSQL);

            updateBookStmt.setInt(1, bookId);

            updateBookStmt.executeUpdate();
            updateBookStmt.close();

            String fineSQL =
                    "INSERT INTO fines " +
                    "(borrow_id, amount, paid_status) " +
                    "VALUES (?, ?, 'UNPAID') " +
                    "ON DUPLICATE KEY UPDATE " +
                    "amount = VALUES(amount), " +
                    "paid_status = 'UNPAID'";

            PreparedStatement fineStmt =
                    con.prepareStatement(fineSQL);

            fineStmt.setInt(1, issueId);
            fineStmt.setDouble(2, fineAmount);

            fineStmt.executeUpdate();
            fineStmt.close();

            con.commit();

            String message =
                    "Book returned successfully!\n\n" +
                    "Issue ID: " + issueId +
                    "\nDue Date: " + dueDate +
                    "\nReturn Date: " + returnDate +
                    "\nLate Days: " + overdueDays +
                    "\nFine: " + String.format("%.2f", fineAmount) +
                    " Taka";

            JOptionPane.showMessageDialog(
                    this,
                    message,
                    "Return Successful",
                    JOptionPane.INFORMATION_MESSAGE
            );

            clearFields();
            loadIssues();

        } catch (Exception e) {

            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Error returning book:\n\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();

        } finally {

            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    // LOAD ISSUES / RETURNED BOOKS
    private void loadIssues() {

        tableModel.setRowCount(0);

        String status = returnMode ? "RETURNED" : "ISSUED";

        String sql =
                "SELECT " +
                "i.issue_id, " +
                "i.user_id, " +
                "u.name AS student_name, " +
                "i.book_id, " +
                "b.title AS book_title, " +
                "b.isbn, " +
                "i.issue_date, " +
                "i.due_date, " +
                "i.return_date, " +
                "i.status, " +
                "COALESCE(" +
                "f.amount, " +
                "CASE " +
                "WHEN i.return_date IS NOT NULL " +
                "AND i.return_date > i.due_date " +
                "THEN DATEDIFF(i.return_date, i.due_date) * 10.00 " +
                "ELSE 0.00 " +
                "END" +
                ") AS fine " +
                "FROM issue_books i " +
                "JOIN users u ON i.user_id = u.user_id " +
                "JOIN books b ON i.book_id = b.book_id " +
                "LEFT JOIN fines f ON i.issue_id = f.borrow_id " +
                "WHERE i.status=? " +
                "ORDER BY i.issue_id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement stmt = con.prepareStatement(sql)
        ) {

            stmt.setString(1, status);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Object[] row = {
                        rs.getInt("issue_id"),
                        rs.getInt("user_id"),
                        rs.getString("student_name"),
                        rs.getInt("book_id"),
                        rs.getString("book_title"),
                        rs.getString("isbn"),
                        rs.getDate("issue_date"),
                        rs.getDate("due_date"),
                        rs.getDate("return_date"),
                        rs.getString("status"),
                        String.format("%.2f", rs.getDouble("fine"))
                };

                tableModel.addRow(row);
            }

            rs.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error loading records:\n\n" + e.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );

            e.printStackTrace();
        }
    }

    // CLEAR
    private void clearFields() {

        userIdField.setText("");
        bookIdField.setText("");
        dueDateField.setText("");
    }

    // OPEN ISSUE BOOK WINDOW
    public static void showIssueBook() {

        IssueBook window = new IssueBook(false);
        window.setVisible(true);
    }

    // OPEN RETURN BOOK WINDOW
    public static void showReturnBook() {

        IssueBook window = new IssueBook(true);
        window.setVisible(true);
    }

    // MAIN
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            IssueBook window = new IssueBook(false);
            window.setVisible(true);
        });
    }
}