package PawRescue.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;


public class WelcomeScreen extends JFrame {
    public WelcomeScreen() {
        setTitle("PawRescue - Welcome");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 560);
        setLocationRelativeTo(null);

       
        setIconImage(new ImageIcon("D:/precursor_corejava/PawRescue/images/paw.png").getImage());

        
        BackgroundPanel background = new BackgroundPanel("D:/precursor_corejava/PawRescue/images/bg.png", true);
        background.setLayout(new GridBagLayout()); 
        add(background);

        
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(480, 400));
        card.setBackground(new Color(255, 255, 255, 230)); 
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        card.setOpaque(true);

        
        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        titlePanel.setOpaque(false);
        JLabel pawIcon = new JLabel(new ImageIcon(
                new ImageIcon("D:/precursor_corejava/PawRescue/images/paw.png")
                        .getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH)));
        JLabel title = new JLabel("Welcome to PawRescue");
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(new Color(90, 50, 30));
        titlePanel.add(pawIcon);
        titlePanel.add(title);
        card.add(titlePanel);

        
        JLabel subtitle = new JLabel("Rescue. Care. Adopt.", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 18));
        subtitle.setForeground(new Color(110, 70, 50));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(Box.createRigidArea(new Dimension(0, 25)));
        card.add(subtitle);
        card.add(Box.createRigidArea(new Dimension(0, 45)));

       
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        
        styleButton(loginBtn);
        styleButton(registerBtn);
        
        
        loginBtn.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });
        
        
        registerBtn.addActionListener(e -> {
            dispose();
            new RegisterForm().setVisible(true);
        });

     
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 25, 10));
        btnPanel.setOpaque(false);
        btnPanel.add(loginBtn);
        btnPanel.add(registerBtn);
       
        card.add(btnPanel);

        
        background.add(card);
    }

 
    private void styleButton(JButton b) {
        b.setPreferredSize(new Dimension(140, 38));
        b.setFont(new Font("Segoe UI", Font.BOLD, 15));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setOpaque(true);
        b.setBackground(new Color(251, 96, 127)); // 
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(251, 96, 127));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                b.setBackground(new Color(251, 96, 127));
            }
        });
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomeScreen().setVisible(true));
    }
}