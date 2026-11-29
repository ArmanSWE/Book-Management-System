import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.sql.*;

public class UserManagement extends JFrame {

    JTextField idField;
    JTextField nameField;
    JTextField usernameField;
    JTextField emailField;
    JTextField passwordField;
    JTextField searchField;

    JComboBox<String> roleBox;
    JTable userTable;
    DefaultTableModel tableModel;

    private static final Color NAVY =
            new Color(18, 55, 105);

    private static final Color BLUE =
            new Color(24, 115, 195);

    private static final Color BACKGROUND =
            new Color(240, 246, 255);

    public UserManagement() {

        setTitle("AS Library - User Management");
        setSize(1100, 750);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(null);
        panel.setBackground(BACKGROUND);

        JPanel header = new JPanel(null);
        header.setBackground(NAVY);
        header.setBounds(0, 0, 1100, 75);

        JLabel title = new JLabel("USER MANAGEMENT");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(Color.WHITE);
        title.setBounds(35, 15, 450, 45);

        header.add(title);
        panel.add(header);

        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);
        card.setBounds(30, 100, 1020, 580);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(213, 228, 245)),
                        BorderFactory.createEmptyBorder(5, 5, 5, 5)
                )
        );

        idField = new JTextField();
        nameField = new JTextField();
        usernameField = new JTextField();
        emailField = new JTextField();
        passwordField = new JTextField();
        searchField = new JTextField();

        addField(card, "User ID:", idField, 35, 35);
        addField(card, "Name:", nameField, 35, 95);
        addField(card, "Username:", usernameField, 35, 155);
        addField(card, "Email:", emailField, 520, 35);
        addField(card, "Password:", passwordField, 520, 95);

        // USER ID FIELD FIX
        idField.setEditable(true);
        idField.setEnabled(true);
        idField.setFocusable(true);
        idField.setCursor(new Cursor(Cursor.TEXT_CURSOR));

        JLabel roleLabel = createLabel("Role:");
        roleLabel.setBounds(520, 155, 120, 30);
        card.add(roleLabel);

        roleBox = new JComboBox<>(
                new String[]{"ADMIN", "STAFF", "STUDENT"});

        roleBox.setBounds(640, 155, 300, 38);
        roleBox.setFont(new Font("Arial", Font.PLAIN, 15));

        card.add(roleBox);

        JButton addButton = createStyledButton("Add User");
        JButton updateButton = createStyledButton("Update");
        JButton deleteButton = createStyledButton("Delete");
        JButton clearButton = createStyledButton("Clear");

        addButton.setBounds(35, 220, 135, 42);
        updateButton.setBounds(185, 220, 135, 42);
        deleteButton.setBounds(335, 220, 135, 42);
        clearButton.setBounds(485, 220, 135, 42);

        card.add(addButton);
        card.add(updateButton);
        card.add(deleteButton);
        card.add(clearButton);

        JLabel searchLabel = createLabel("Search:");
        searchLabel.setBounds(640, 220, 75, 40);
        card.add(searchLabel);

        searchField.setBounds(710, 220, 190, 40);
        styleTextField(searchField);
        card.add(searchField);

        JButton searchButton = createStyledButton("Search");
        searchButton.setBounds(910, 220, 90, 40);
        card.add(searchButton);

        String[] columns = {
                "User ID", "Name", "Username", "Email", "Role"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        userTable = new JTable(tableModel);

        userTable.setRowHeight(35);
        userTable.setFont(new Font("Arial", Font.PLAIN, 14));
        userTable.setForeground(new Color(40, 55, 75));
        userTable.setBackground(Color.WHITE);

        userTable.setSelectionBackground(
                new Color(207, 229, 255));

        userTable.setSelectionForeground(NAVY);
        userTable.setShowVerticalLines(false);
        userTable.setGridColor(new Color(225, 235, 247));
        userTable.setFillsViewportHeight(true);

        JTableHeader tableHeader = userTable.getTableHeader();

        tableHeader.setBackground(
                new Color(18, 92, 165));

        tableHeader.setForeground(Color.WHITE);
        tableHeader.setFont(new Font("Arial", Font.BOLD, 14));
        tableHeader.setPreferredSize(new Dimension(0, 42));

        JScrollPane scrollPane = new JScrollPane(userTable);

        scrollPane.setBounds(35, 285, 950, 265);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(210, 225, 245))
        );

        card.add(scrollPane);
        panel.add(card);

        // BUTTON ACTIONS
        addButton.addActionListener(e -> addUser());
        updateButton.addActionListener(e -> updateUser());
        deleteButton.addActionListener(e -> deleteUser());
        searchButton.addActionListener(e -> searchUser());
        clearButton.addActionListener(e -> clearFields());

        searchField.addActionListener(e -> searchUser());

        // TABLE SELECTION
        userTable.getSelectionModel().addListSelectionListener(e -> {

            if (e.getValueIsAdjusting()) {
                return;
            }

            int selectedRow = userTable.getSelectedRow();

            if (selectedRow >= 0) {

                int row = userTable.convertRowIndexToModel(selectedRow);

                idField.setText(
                        tableModel.getValueAt(row, 0).toString());

                nameField.setText(
                        tableModel.getValueAt(row, 1).toString());

                usernameField.setText(
                        tableModel.getValueAt(row, 2).toString());

                emailField.setText(
                        tableModel.getValueAt(row, 3).toString());

                roleBox.setSelectedItem(
                        tableModel.getValueAt(row, 4).toString());

                loadPassword();
            }
        });

        add(panel);

        loadUsers();
        setVisible(true);
    }

    // ADD FIELD
    private void addField(
            JPanel panel,
            String text,
            JTextField field,
            int x,
            int y) {

        JLabel label = createLabel(text);

        label.setBounds(x, y, 120, 30);
        panel.add(label);

        field.setBounds(x + 120, y, 300, 38);

        styleTextField(field);
        panel.add(field);
    }

    // CREATE LABEL
    private JLabel createLabel(String text) {

        JLabel label = new JLabel(text);

        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(new Color(35, 65, 105));

        return label;
    }

    // STYLE TEXT FIELD
    private void styleTextField(JTextField field) {

        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setForeground(new Color(35, 55, 80));
        field.setBackground(new Color(248, 251, 255));

        field.setEditable(true);
        field.setEnabled(true);
        field.setFocusable(true);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(195, 215, 240)),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                )
        );
    }

    // CREATE BUTTON
    private JButton createStyledButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(Color.WHITE);
        button.setBackground(BLUE);

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createEmptyBorder(8, 12, 8, 12));

        button.addMouseListener(
                new java.awt.event.MouseAdapter() {

            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(new Color(16, 79, 148));
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(BLUE);
            }
        });

        return button;
    }

    // LOAD USERS
    private void loadUsers() {

        tableModel.setRowCount(0);

        String sql =
                "SELECT user_id, name, username, email, role FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                tableModel.addRow(new Object[]{
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("username"),
                        rs.getString("email"),
                        rs.getString("role")
                });
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this, "Database Error: " + e.getMessage());
        }
    }

    // ADD USER
    private void addUser() {

        if (nameField.getText().trim().isEmpty()
                || usernameField.getText().trim().isEmpty()
                || emailField.getText().trim().isEmpty()
                || passwordField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Please fill all fields.");

            return;
        }

        String sql =
                "INSERT INTO users (name, username, email, password, role) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, nameField.getText().trim());
            pst.setString(2, usernameField.getText().trim());
            pst.setString(3, emailField.getText().trim());
            pst.setString(4, passwordField.getText());
            pst.setString(5, roleBox.getSelectedItem().toString());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this, "User Added Successfully!");

            loadUsers();
            clearFieldsWithoutReload();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this, "Error: " + e.getMessage());
        }
    }

    // UPDATE USER
    private void updateUser() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Select a user first.");

            return;
        }

        String sql =
                "UPDATE users SET name=?, username=?, email=?, password=?, role=? " +
                "WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, nameField.getText().trim());
            pst.setString(2, usernameField.getText().trim());
            pst.setString(3, emailField.getText().trim());
            pst.setString(4, passwordField.getText());
            pst.setString(5, roleBox.getSelectedItem().toString());
            pst.setInt(6, Integer.parseInt(idField.getText().trim()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this, "User Updated Successfully!");

            loadUsers();
            clearFieldsWithoutReload();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this, "Error: " + e.getMessage());
        }
    }

    // DELETE USER
    private void deleteUser() {

        if (idField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Select a user first.");

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this user?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String sql =
                "DELETE FROM users WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(
                    1, Integer.parseInt(idField.getText().trim()));

            pst.executeUpdate();

            JOptionPane.showMessageDialog(
                    this, "User Deleted Successfully!");

            loadUsers();
            clearFieldsWithoutReload();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this, "Error: " + e.getMessage());
        }
    }

    // SEARCH USER
    private void searchUser() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            loadUsers();
            return;
        }

        tableModel.setRowCount(0);

        String sql =
                "SELECT user_id, name, username, email, role FROM users " +
                "WHERE CAST(user_id AS CHAR) LIKE ? " +
                "OR name LIKE ? OR username LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            String value = "%" + search + "%";

            pst.setString(1, value);
            pst.setString(2, value);
            pst.setString(3, value);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    tableModel.addRow(new Object[]{
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("username"),
                            rs.getString("email"),
                            rs.getString("role")
                    });
                }
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this, "Error: " + e.getMessage());
        }
    }

    // LOAD PASSWORD
    private void loadPassword() {

        String sql =
                "SELECT password FROM users WHERE user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(
                    1, Integer.parseInt(idField.getText().trim()));

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {
                    passwordField.setText(
                            rs.getString("password"));
                }
            }

        } catch (Exception e) {

            passwordField.setText("");
        }
    }

    // CLEAR FIELDS
    private void clearFieldsWithoutReload() {

        idField.setText("");
        nameField.setText("");
        usernameField.setText("");
        emailField.setText("");
        passwordField.setText("");
        searchField.setText("");

        roleBox.setSelectedIndex(0);
        userTable.clearSelection();
    }

    private void clearFields() {

        clearFieldsWithoutReload();
        loadUsers();
    }

    // OPEN USER MANAGEMENT WINDOW
    public static void showUserManagement() {

        SwingUtilities.invokeLater(() -> {

            UserManagement window = new UserManagement();

            window.setVisible(true);
            window.toFront();
            window.requestFocus();
        });
    }

    public static void main(String[] args) {
        showUserManagement();
    }
}