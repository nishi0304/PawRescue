package PawRescue.gui;

import PawRescue.model.User;
import PawRescue.util.DBUtil;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.net.URI;

public class NGODashboard extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private User user;
    private boolean showingMyCases = false;

    public NGODashboard(User user) {

        this.user = user;

        setTitle("NGO Dashboard");
        setSize(1000, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setIconImage(new ImageIcon("D:/precursor_corejava/PawRescue/images/paw.png").getImage());

        
        ImageIcon bg = new ImageIcon("D:\\precursor_corejava\\PawRescue\\images\\background.png");
        JLabel background = new JLabel(bg);
        background.setLayout(new BorderLayout());
        setContentPane(background);

        
        JLabel welcomeLabel = new JLabel(
                "Welcome " + user.getName() + " (NGO Dashboard)",
                SwingConstants.CENTER
        );
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        welcomeLabel.setForeground(Color.BLACK);
        welcomeLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(welcomeLabel, BorderLayout.NORTH);

       
        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Case ID");
        model.addColumn("Description");
        model.addColumn("Location");
        model.addColumn("Latitude");
        model.addColumn("Longitude");
        model.addColumn("Status");
        model.addColumn("Reported At");

        loadPendingCases();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);

        table.setOpaque(false);

        add(scrollPane, BorderLayout.CENTER);

        
        JPanel bottomPanel = new JPanel();
        bottomPanel.setOpaque(false);

        JButton pendingBtn = new JButton("Pending Cases");
        JButton myCasesBtn = new JButton("My Cases");
        JButton refreshBtn = new JButton("Refresh");
        JButton acceptBtn = new JButton("Accept Selected");
        JButton mapBtn = new JButton("Open in Google Maps");
        JButton logoutBtn = new JButton("Logout");

        bottomPanel.add(pendingBtn);
        bottomPanel.add(myCasesBtn);
        bottomPanel.add(refreshBtn);
        bottomPanel.add(acceptBtn);
        bottomPanel.add(mapBtn);
        bottomPanel.add(logoutBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        
        Color themeColor = new Color(255, 102, 102); 
        Color textColor = Color.WHITE;

        JButton[] buttons = {
                pendingBtn, myCasesBtn, refreshBtn,
                acceptBtn, mapBtn, logoutBtn
        };

        for (JButton btn : buttons) {
            btn.setBackground(themeColor);
            btn.setForeground(textColor);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        }

       
        pendingBtn.addActionListener(e -> {
            showingMyCases = false;
            refreshTable();
        });

        myCasesBtn.addActionListener(e -> {
            showingMyCases = true;
            refreshTable();
        });

        refreshBtn.addActionListener(e -> refreshTable());

        acceptBtn.addActionListener(e -> acceptSelectedCase());

        mapBtn.addActionListener(e -> openSelectedLocation());

        logoutBtn.addActionListener(e -> {
            dispose();
            JOptionPane.showMessageDialog(null, "Logged out successfully!");
        });

        setVisible(true);
    }

    
    private void refreshTable() {
        model.setRowCount(0);

        if (showingMyCases) {
            loadMyCases();
        } else {
            loadPendingCases();
        }
    }

  
    private void loadPendingCases() {

        try (Connection con = DBUtil.openConnection()) {

            String query = "SELECT * FROM cases " +
                    "WHERE status = 'PENDING' " +
                    "ORDER BY report_date DESC";

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                addRowToTable(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   
    private void loadMyCases() {

        try (Connection con = DBUtil.openConnection()) {

            String query = "SELECT * FROM cases " +
                    "WHERE status = 'ASSIGNED' AND assigned_partner_id = ? " +
                    "ORDER BY report_date DESC";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, user.getId());
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                addRowToTable(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

   
    private void addRowToTable(ResultSet rs) throws SQLException {
        model.addRow(new Object[]{
                rs.getInt("case_id"),
                rs.getString("description"),
                rs.getString("location_details"),
                rs.getString("latitude"),
                rs.getString("longitude"),
                rs.getString("status"),
                rs.getTimestamp("report_date")
        });
    }

  
    private void acceptSelectedCase() {

        if (showingMyCases) {
            JOptionPane.showMessageDialog(this,
                    "You can only accept from Pending Cases!");
            return;
        }

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a case first!");
            return;
        }

        int caseId = (int) model.getValueAt(selectedRow, 0);

        try (Connection con = DBUtil.openConnection()) {

            String query = "UPDATE cases " +
                    "SET status = 'ASSIGNED', assigned_partner_id = ? " +
                    "WHERE case_id = ?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, user.getId());
            pst.setInt(2, caseId);
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Case accepted successfully!");

            refreshTable();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    private void openSelectedLocation() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a case first!");
            return;
        }

        String latitude = (String) model.getValueAt(selectedRow, 3);
        String longitude = (String) model.getValueAt(selectedRow, 4);

        try {
            String url = "https://www.google.com/maps/search/?api=1&query="
                    + latitude + "," + longitude;

            Desktop.getDesktop().browse(new URI(url));

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}