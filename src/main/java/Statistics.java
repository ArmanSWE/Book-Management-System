import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Statistics extends JFrame {

    JLabel totalBooks;
    JLabel totalUsers;
    JLabel totalStudents;
    JLabel totalStaff;
    JLabel totalAdmins;

    private static final Color NAVY =
            new Color(18, 55, 105);

    private static final Color BLUE =
            new Color(24, 115, 195);

    private static final Color BACKGROUND =
            new Color(240, 246, 255);

    private static final Color TEXT =
            new Color(35, 65, 105);

    public Statistics() {

        setTitle("AS Library - Statistics");
        setSize(1100, 750);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(null);
        mainPanel.setBackground(BACKGROUND);

        // HEADER
        JPanel header = new JPanel(null);
        header.setBackground(NAVY);
        header.setBounds(0, 0, 1100, 110);

        JLabel title = new JLabel("LIBRARY STATISTICS");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBounds(35, 20, 500, 40);

        JLabel subtitle = new JLabel(
                "Overview of books, users and library records"
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(new Color(210, 225, 245));
        subtitle.setBounds(37, 65, 600, 25);

        JLabel headerBadge = new JLabel("AS LIBRARY");
        headerBadge.setFont(new Font("Arial", Font.BOLD, 16));
        headerBadge.setForeground(Color.WHITE);
        headerBadge.setHorizontalAlignment(SwingConstants.CENTER);

        headerBadge.setBorder(
                BorderFactory.createLineBorder(
                        new Color(130, 170, 215), 1
                )
        );

        headerBadge.setBounds(870, 30, 180, 45);

        header.add(title);
        header.add(subtitle);
        header.add(headerBadge);

        mainPanel.add(header);

        // CONTENT CARD
        JPanel contentCard = new JPanel(null);
        contentCard.setBackground(Color.WHITE);
        contentCard.setBounds(30, 135, 1020, 550);

        contentCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(213, 228, 245)
                        ),
                        BorderFactory.createEmptyBorder(
                                10, 10, 10, 10
                        )
                )
        );

        JLabel sectionTitle = new JLabel("Statistics Overview");
        sectionTitle.setFont(new Font("Arial", Font.BOLD, 22));
        sectionTitle.setForeground(NAVY);
        sectionTitle.setBounds(25, 20, 400, 35);

        JLabel sectionSubtitle = new JLabel(
                "Current library information and user details"
        );

        sectionSubtitle.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        sectionSubtitle.setForeground(
                new Color(125, 145, 170)
        );

        sectionSubtitle.setBounds(25, 55, 500, 25);

        contentCard.add(sectionTitle);
        contentCard.add(sectionSubtitle);

        // STATISTICS LABELS
        totalBooks = createValueLabel("Total Books: 0");
        totalUsers = createValueLabel("Total Users: 0");
        totalStudents = createValueLabel("Total Students: 0");
        totalStaff = createValueLabel("Total Staff: 0");
        totalAdmins = createValueLabel("Total Admins: 0");

        // STATISTICS CARDS
        JPanel statisticsPanel = new JPanel(new GridBagLayout());
        statisticsPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        // FIRST ROW
        gbc.gridx = 0;
        gbc.gridy = 0;

        statisticsPanel.add(
                createStatCard("TOTAL BOOKS", totalBooks,
                        new Color(24, 115, 195)),
                gbc
        );

        gbc.gridx = 1;

        statisticsPanel.add(
                createStatCard("TOTAL USERS", totalUsers,
                        new Color(35, 145, 125)),
                gbc
        );

        gbc.gridx = 2;

        statisticsPanel.add(
                createStatCard("TOTAL STUDENTS", totalStudents,
                        new Color(125, 95, 190)),
                gbc
        );

        // SECOND ROW
        gbc.gridx = 0;
        gbc.gridy = 1;

        statisticsPanel.add(
                createStatCard("TOTAL STAFF", totalStaff,
                        new Color(220, 145, 45)),
                gbc
        );

        gbc.gridx = 2;

        statisticsPanel.add(
                createStatCard("TOTAL ADMINS", totalAdmins,
                        new Color(195, 75, 85)),
                gbc
        );

        statisticsPanel.setBounds(25, 100, 950, 410);

        contentCard.add(statisticsPanel);

        mainPanel.add(contentCard);

        add(mainPanel);

        loadStatistics();

        setVisible(true);
    }

    // CREATE VALUE LABEL
    private JLabel createValueLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 23));
        label.setForeground(NAVY);
        label.setHorizontalAlignment(SwingConstants.CENTER);

        return label;
    }

    // CREATE STATISTICS CARD
    private JPanel createStatCard(
            String heading,
            JLabel valueLabel,
            Color accentColor) {

        JPanel card = new JPanel(null);
        card.setBackground(Color.WHITE);

        card.setPreferredSize(new Dimension(285, 175));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(210, 225, 245)
                        ),
                        BorderFactory.createEmptyBorder(
                                5, 5, 5, 5
                        )
                )
        );

        // TOP COLOR LINE
        JPanel topLine = new JPanel();
        topLine.setBackground(accentColor);
        topLine.setBounds(0, 0, 285, 7);

        card.add(topLine);

        // HEADING
        JLabel headingLabel = new JLabel(heading);
        headingLabel.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        headingLabel.setForeground(
                new Color(105, 125, 150)
        );

        headingLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        headingLabel.setBounds(10, 35, 265, 30);

        card.add(headingLabel);

        // VALUE
        valueLabel.setBounds(10, 80, 265, 55);

        card.add(valueLabel);

        return card;
    }

    // LOAD STATISTICS
    private void loadStatistics() {

        try {

            Connection con =
                    DBConnection.getConnection();

            // TOTAL USERS
            String userSQL =
                    "SELECT COUNT(*) FROM users";

            PreparedStatement pst =
                    con.prepareStatement(userSQL);

            ResultSet rs =
                    pst.executeQuery();

            if (rs.next()) {

                totalUsers.setText(
                        "Total Users: " + rs.getInt(1)
                );
            }

            // TOTAL STUDENTS
            pst = con.prepareStatement(
                    "SELECT COUNT(*) FROM users WHERE role='STUDENT'"
            );

            rs = pst.executeQuery();

            if (rs.next()) {

                totalStudents.setText(
                        "Total Students: " + rs.getInt(1)
                );
            }

            // TOTAL STAFF
            pst = con.prepareStatement(
                    "SELECT COUNT(*) FROM users WHERE role='STAFF'"
            );

            rs = pst.executeQuery();

            if (rs.next()) {

                totalStaff.setText(
                        "Total Staff: " + rs.getInt(1)
                );
            }

            // TOTAL ADMINS
            pst = con.prepareStatement(
                    "SELECT COUNT(*) FROM users WHERE role='ADMIN'"
            );

            rs = pst.executeQuery();

            if (rs.next()) {

                totalAdmins.setText(
                        "Total Admins: " + rs.getInt(1)
                );
            }

            // TOTAL BOOKS
            pst = con.prepareStatement(
                    "SELECT COUNT(*) FROM books"
            );

            rs = pst.executeQuery();

            if (rs.next()) {

                totalBooks.setText(
                        "Total Books: " + rs.getInt(1)
                );
            }

            rs.close();
            pst.close();
            con.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + e.getMessage()
            );
        }
    }

    // OPEN STATISTICS
    public static void showStatistics() {

        SwingUtilities.invokeLater(() -> {
            new Statistics();
        });
    }

    public static void main(String[] args) {

        showStatistics();
    }
}