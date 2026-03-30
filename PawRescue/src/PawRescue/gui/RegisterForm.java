package PawRescue.gui;

import PawRescue.dao.UserDAO;
import PawRescue.model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.SQLException;

public class RegisterForm extends JFrame {

    private JTextField nameField, emailField, locationField;
    private JPasswordField passwordField;
    private JComboBox<String> roleBox;

    public RegisterForm() {

        setTitle("PawRescue - Register");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);

        setIconImage(new ImageIcon("D:/precursor_corejava/PawRescue/images/paw.png").getImage());

        BackgroundPanel background =
                new BackgroundPanel("D:/precursor_corejava/PawRescue/images/bg.png", true);

        background.setLayout(new GridBagLayout());
        setContentPane(background);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(550, 450));
        card.setBackground(new Color(255, 255, 255, 230));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        JLabel title = new JLabel("Create Your Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(new Color(90, 50, 30));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(title);
        card.add(Box.createRigidArea(new Dimension(0, 20)));

        nameField = new JTextField(20);
        emailField = new JTextField(20);
        passwordField = new JPasswordField(20);
        locationField = new JTextField(20);

        // ✅ Make role  to match login
        roleBox = new JComboBox<>(new String[]{"USER", "NGO", "VET"});

        addField(card, "Full Name:", nameField);
        addField(card, "Email:", emailField);
        addField(card, "Password:", passwordField);
        addField(card, "Location:", locationField);
        addField(card, "Role:", roleBox);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(139, 69, 19));
        registerBtn.setForeground(Color.WHITE);

        registerBtn.addActionListener(this::onRegister);

        card.add(Box.createRigidArea(new Dimension(0, 20)));
        card.add(registerBtn);

        background.add(card);
    }

    private void addField(JPanel panel, String labelText, JComponent comp) {
        JPanel fieldPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fieldPanel.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(100, 25));

        comp.setPreferredSize(new Dimension(230, 30));

        fieldPanel.add(label);
        fieldPanel.add(comp);
        panel.add(fieldPanel);
    }

    private void onRegister(ActionEvent e) {

        try {

            UserDAO dao = new UserDAO();
            User u = new User();

            u.setName(nameField.getText().trim());
            u.setEmail(emailField.getText().trim());
            u.setPassword(new String(passwordField.getPassword()).trim());
            u.setRole(roleBox.getSelectedItem().toString().toUpperCase());
            u.setLocation(locationField.getText().trim());

            if (dao.createUser(u)) {
                JOptionPane.showMessageDialog(this, "Registered Successfully!");
                dispose();
                new LoginForm().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Registration Failed!");
            }

        } catch (Exception ex) {   // ✅ FIXED
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error!");
        }
    }

}
