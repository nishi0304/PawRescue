package PawRescue.gui;

import PawRescue.dao.UserDAO;
import PawRescue.model.User;

import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JComboBox<String> roleCombo;
    private JCheckBox showPassword;

    public LoginForm() {

        setTitle("PawRescue - Login");
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setIconImage(new ImageIcon("D:/precursor_corejava/PawRescue/images/paw.png").getImage());

        BackgroundPanel background = new BackgroundPanel(
                "D:/precursor_corejava/PawRescue/images/bg.png", true);
        background.setLayout(new GridBagLayout());
        add(background);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(380, 380));
        card.setBackground(new Color(255, 255, 255, 210));
        card.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("Login");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        card.add(lblTitle, gbc);

        gbc.gridwidth = 1;

        // Email
        gbc.gridx = 0;
        gbc.gridy = 1;
        card.add(new JLabel("Email:"), gbc);

        gbc.gridx = 1;
        txtEmail = new JTextField(15);
        card.add(txtEmail, gbc);

        // Password
        gbc.gridx = 0;
        gbc.gridy = 2;
        card.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        txtPassword = new JPasswordField(15);
        card.add(txtPassword, gbc);

        // Show Password
        gbc.gridx = 1;
        gbc.gridy = 3;
        showPassword = new JCheckBox("Show Password");
        showPassword.setOpaque(false);

        showPassword.addActionListener(e -> {
            if (showPassword.isSelected()) {
                txtPassword.setEchoChar((char) 0);
            } else {
                txtPassword.setEchoChar('•');
            }
        });

        card.add(showPassword, gbc);

        // Role Selection
        gbc.gridx = 0;
        gbc.gridy = 4;
        card.add(new JLabel("Login As:"), gbc);

        gbc.gridx = 1;
        roleCombo = new JComboBox<>(new String[]{"USER", "NGO", "VET"});
        card.add(roleCombo, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;

        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);

        JButton btnLogin = new JButton("Login");
        JButton btnBack = new JButton("Back");

        styleButton(btnLogin);
        styleButton(btnBack);

        buttonPanel.add(btnLogin);
        buttonPanel.add(btnBack);

        card.add(buttonPanel, gbc);

        background.add(card);

        // Button Actions
        btnLogin.addActionListener(e -> onLogin());

        btnBack.addActionListener(e -> {
            dispose();
            new WelcomeScreen().setVisible(true);
        });
    }

    // Button Styling
    private void styleButton(JButton b) {
        b.setPreferredSize(new Dimension(100, 35));
        b.setBackground(new Color(251, 96, 127));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    // Login Logic
    private void onLogin() {

        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();
        String selectedRole = roleCombo.getSelectedItem().toString().trim();

        try {

            // Since login method is static
            User user = UserDAO.login(email, password);

            if (user != null) {

                String dbRole = user.getRole().trim();

                if (!dbRole.equalsIgnoreCase(selectedRole)) {
                    JOptionPane.showMessageDialog(this,
                            "Selected role does not match your account role!");
                    return;
                }

                JOptionPane.showMessageDialog(this, "Login Successful!");

                if (dbRole.equalsIgnoreCase("USER")) {
                    new UserDashboard(user);
                }
                else if (dbRole.equalsIgnoreCase("NGO")) {
                    new NGODashboard(user);
                }
                else if (dbRole.equalsIgnoreCase("VET")) {
                    JOptionPane.showMessageDialog(this,
                            "VET Dashboard not implemented yet.");
                }

                this.dispose();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid Email or Password!");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
