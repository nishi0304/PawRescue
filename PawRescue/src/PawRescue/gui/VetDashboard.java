package PawRescue.gui;

import PawRescue.model.User;

import javax.swing.*;
import java.awt.*;

public class VetDashboard extends JFrame {

    public VetDashboard(User user) {

        setTitle("Vet Dashboard");
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel background =
                new BackgroundPanel("D:/precursor_corejava/PawRescue/images/bg.jpg", true);

        background.setLayout(new GridBagLayout());
        setContentPane(background);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(700, 450));
        card.setBackground(new Color(255, 255, 255, 230));

        JLabel label = new JLabel("Welcome Dr. " + user.getName());
        label.setFont(new Font("Segoe UI", Font.BOLD, 24));

        card.add(label);
        background.add(card);
    }
}
