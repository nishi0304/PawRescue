package PawRescue.gui;

import PawRescue.dao.CaseDAO;
import PawRescue.model.Case;
import PawRescue.model.User;
import PawRescue.util.LocationFetcher;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.URI;
import java.util.List;

public class UserDashboard extends JFrame {

    private User user;

    private CardLayout cardLayout;
    private JPanel mainPanel;

    private JTextArea descriptionArea;
    private JTextField locationField;
    private JTextField latitudeField;
    private JTextField longitudeField;

    private String imagePath = "";

    private JTextArea chatArea;
    private JTextField chatField;

    public UserDashboard(User user) {

        this.user = user;

        setTitle("User Dashboard");
        setSize(420, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setIconImage(new ImageIcon("D:/precursor_corejava/PawRescue/images/paw.png").getImage());

        ImageIcon bg = new ImageIcon("D:\\precursor_corejava\\PawRescue\\images\\background.png");

        mainPanel = new JPanel(cardLayout = new CardLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), null);
            }
        };

        add(mainPanel);

        mainPanel.add(menuPanel(), "menu");
        mainPanel.add(reportPanel(), "report");
        mainPanel.add(chatPanel(), "chat");

        cardLayout.show(mainPanel, "menu");

        setVisible(true);
    }

    private void styleButton(JButton b) {
        b.setBackground(new Color(255, 105, 180));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Arial", Font.BOLD, 14));
    }

    private JPanel menuPanel() {

        JPanel panel = new JPanel(null);
        panel.setOpaque(false);

        JLabel welcome = new JLabel("Welcome " + user.getName());
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        welcome.setBounds(100, 40, 300, 30);
        panel.add(welcome);

        JButton reportBtn = new JButton("Report Case");
        JButton myCaseBtn = new JButton("My Cases");
        JButton pawbotBtn = new JButton("PawBot");
        JButton logoutBtn = new JButton("Logout");

        JButton[] buttons = {reportBtn, myCaseBtn, pawbotBtn, logoutBtn};

        int y = 120;

        for (JButton b : buttons) {
            b.setBounds(120, y, 170, 40);
            styleButton(b);
            panel.add(b);
            y += 60;
        }

        reportBtn.addActionListener(e -> cardLayout.show(mainPanel, "report"));
        pawbotBtn.addActionListener(e -> cardLayout.show(mainPanel, "chat"));
        myCaseBtn.addActionListener(e -> loadUserCases());

        logoutBtn.addActionListener(e -> {
            dispose();
            new WelcomeScreen();
        });

        return panel;
    }

    private JPanel reportPanel() {

        JPanel panel = new JPanel(null);
        panel.setOpaque(false);

        JLabel title = new JLabel("Report Animal Case");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(110, 20, 220, 30);
        panel.add(title);

        JLabel desc = new JLabel("Description:");
        desc.setBounds(20, 80, 100, 25);
        panel.add(desc);

        descriptionArea = new JTextArea();
        JScrollPane descScroll = new JScrollPane(descriptionArea);
        descScroll.setBounds(20, 110, 360, 80);
        panel.add(descScroll);

        JLabel loc = new JLabel("Location Note:");
        loc.setBounds(20, 205, 150, 25);
        panel.add(loc);

        locationField = new JTextField();
        locationField.setBounds(20, 235, 360, 30);
        panel.add(locationField);

        JLabel latLabel = new JLabel("Latitude:");
        latLabel.setBounds(20, 280, 80, 25);
        panel.add(latLabel);

        latitudeField = new JTextField();
        latitudeField.setBounds(90, 280, 110, 30);
        latitudeField.setEditable(false);
        panel.add(latitudeField);

        JLabel lonLabel = new JLabel("Longitude:");
        lonLabel.setBounds(210, 280, 80, 25);
        panel.add(lonLabel);

        longitudeField = new JTextField();
        longitudeField.setBounds(290, 280, 90, 30);
        longitudeField.setEditable(false);
        panel.add(longitudeField);

        JButton locationBtn = new JButton("Get Approx Location");
        locationBtn.setBounds(20, 325, 170, 35);
        styleButton(locationBtn);
        panel.add(locationBtn);

        JButton mapsBtn = new JButton("Open Google Maps");
        mapsBtn.setBounds(210, 325, 170, 35);
        styleButton(mapsBtn);
        panel.add(mapsBtn);

        JButton uploadBtn = new JButton("Upload Image");
        uploadBtn.setBounds(20, 380, 150, 35);
        styleButton(uploadBtn);
        panel.add(uploadBtn);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setBounds(230, 380, 150, 35);
        styleButton(submitBtn);
        panel.add(submitBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(140, 445, 120, 35);
        styleButton(backBtn);
        panel.add(backBtn);

        locationBtn.addActionListener(e -> {
            locationBtn.setEnabled(false);
            locationBtn.setText("Fetching...");

            SwingWorker<String[], Void> worker = new SwingWorker<String[], Void>() {
                @Override
                protected String[] doInBackground() {
                    return LocationFetcher.getLocation();
                }

                @Override
                protected void done() {
                    try {
                        String[] location = get();

                        if (location != null && location.length >= 4) {
                            latitudeField.setText(location[0]);
                            longitudeField.setText(location[1]);

                            String city = location[2];
                            String region = location[3];

                            if (locationField.getText().trim().isEmpty()) {
                                locationField.setText(city + ", " + region);
                            }

                            JOptionPane.showMessageDialog(null,
                                    "Approximate location fetched successfully");
                        } else {
                            JOptionPane.showMessageDialog(null, "Could not fetch location");
                        }
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Error fetching location");
                    } finally {
                        locationBtn.setEnabled(true);
                        locationBtn.setText("Get Approx Location");
                    }
                }
            };

            worker.execute();
        });

        mapsBtn.addActionListener(e -> {
            try {
                String lat = latitudeField.getText().trim();
                String lon = longitudeField.getText().trim();

                String url;
                if (!lat.isEmpty() && !lon.isEmpty()) {
                    url = "https://www.google.com/maps?q=" + lat + "," + lon;
                } else if (!locationField.getText().trim().isEmpty()) {
                    String query = locationField.getText().trim().replace(" ", "+");
                    url = "https://www.google.com/maps/search/?api=1&query=" + query;
                } else {
                    url = "https://www.google.com/maps";
                }

                Desktop.getDesktop().browse(new URI(url));

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Unable to open Google Maps");
            }
        });

        uploadBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                imagePath = file.getAbsolutePath();
                JOptionPane.showMessageDialog(null, "Image Selected");
            }
        });

        submitBtn.addActionListener(e -> {
            try {
                String description = descriptionArea.getText().trim();
                String locationNote = locationField.getText().trim();
                String latitude = latitudeField.getText().trim();
                String longitude = longitudeField.getText().trim();

                if (description.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter description");
                    return;
                }

                if (locationNote.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please enter location note");
                    return;
                }

                if (latitude.isEmpty() || longitude.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Please click 'Get Approx Location' first");
                    return;
                }

                Case c = new Case(
                        user.getId(),
                        description,
                        locationNote,
                        imagePath,
                        latitude,
                        longitude
                );

                CaseDAO dao = new CaseDAO();

                if (dao.insertCase(c)) {
                    JOptionPane.showMessageDialog(null, "Case Reported Successfully!");

                    descriptionArea.setText("");
                    locationField.setText("");
                    latitudeField.setText("");
                    longitudeField.setText("");
                    imagePath = "";
                } else {
                    JOptionPane.showMessageDialog(null, "Error Reporting Case");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error reporting case");
            }
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "menu"));

        return panel;
    }

    private void loadUserCases() {

        CaseDAO dao = new CaseDAO();
        List<Case> cases = dao.getCasesByUser(user.getId());

        JTextArea area = new JTextArea();
        area.setEditable(false);

        if (cases.size() == 0) {
            area.setText("You have not reported any cases yet.");
        } else {
            for (Case c : cases) {
                area.append(
                        "Description: " + c.getDescription() + "\n" +
                        "Location: " + c.getLocationDetails() + "\n" +
                        "Latitude: " + c.getLatitude() + "\n" +
                        "Longitude: " + c.getLongitude() + "\n" +
                        "Status: " + c.getStatus() + "\n\n"
                );
            }
        }

        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);

        panel.add(new JScrollPane(area), BorderLayout.CENTER);

        JButton back = new JButton("Back");
        styleButton(back);
        panel.add(back, BorderLayout.SOUTH);

        back.addActionListener(e -> cardLayout.show(mainPanel, "menu"));

        mainPanel.add(panel, "cases");
        cardLayout.show(mainPanel, "cases");
    }

    private JPanel chatPanel() {

        JPanel panel = new JPanel(null);
        panel.setOpaque(false);

        JLabel bot = new JLabel("PawBot");
        bot.setFont(new Font("Arial", Font.BOLD, 20));
        bot.setBounds(160, 10, 200, 30);
        panel.add(bot);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setText("PawBot: Hello. I am PawBot. Ask me about rescue, first aid, food, location, or reporting a case.\n\n");

        JScrollPane chatScroll = new JScrollPane(chatArea);
        chatScroll.setBounds(20, 60, 360, 380);
        panel.add(chatScroll);

        chatField = new JTextField();
        chatField.setBounds(20, 460, 250, 30);
        panel.add(chatField);

        JButton sendBtn = new JButton("Send");
        sendBtn.setBounds(280, 460, 100, 30);
        styleButton(sendBtn);
        panel.add(sendBtn);

        JButton clearBtn = new JButton("Clear");
        clearBtn.setBounds(20, 510, 100, 35);
        styleButton(clearBtn);
        panel.add(clearBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(150, 510, 120, 35);
        styleButton(backBtn);
        panel.add(backBtn);

        sendBtn.addActionListener(e -> {
            String msg = chatField.getText().trim().toLowerCase();

            if (msg.isEmpty()) {
                return;
            }

            chatArea.append("You: " + msg + "\n");

            String response = getSmartResponse(msg);
            chatArea.append("PawBot: " + response + "\n\n");

            chatField.setText("");
        });

        chatField.addActionListener(e -> sendBtn.doClick());

        clearBtn.addActionListener(e -> {
            chatArea.setText("PawBot: Hello. I am PawBot. Ask me about rescue, first aid, food, location, or reporting a case.\n\n");
            chatField.setText("");
        });

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "menu"));

        return panel;
    }

    private String getSmartResponse(String input) {

        input = input.toLowerCase().trim();

        if (input.contains("hi") || input.contains("hello") || input.contains("hey")) {
            return "Hello. I am PawBot. How can I help you with animal rescue today?";
        }

        else if (input.contains("who are you")) {
            return "I am PawBot, your smart animal rescue assistant. I can guide you about reporting cases, first aid, food, and emergency help.";
        }

        else if (input.contains("injured") || input.contains("hurt") || input.contains("wounded")) {
            return "If the animal is injured, keep it calm, avoid crowding, and contact a nearby vet or rescue team as soon as possible.";
        }

        else if (input.contains("bleeding") || input.contains("blood")) {
            return "Use a clean cloth and apply gentle pressure to control bleeding. Do not panic. Take the animal to a vet quickly.";
        }

        else if (input.contains("dog")) {
            return "An injured dog may feel scared. Approach slowly, avoid sudden movement, and speak softly before helping.";
        }

        else if (input.contains("cat")) {
            return "Cats may scratch or run when frightened. Use a towel or cloth carefully if rescue is needed.";
        }

        else if (input.contains("bird")) {
            return "If a bird is injured, place it gently in a ventilated box and keep it in a quiet safe place until help arrives.";
        }

        else if (input.contains("food") || input.contains("feed") || input.contains("eat")) {
            return "Give clean water if possible. Avoid spicy, oily, or junk food. Simple and safe food is better in emergencies.";
        }

        else if (input.contains("water") || input.contains("thirst")) {
            return "Yes, offering clean water can help, but do not force the animal if it is unconscious or badly injured.";
        }

        else if (input.contains("location") || input.contains("where")) {
            return "You can use 'Get Approx Location' for quick location and 'Open Google Maps' to check a more exact place.";
        }

        else if (input.contains("report") || input.contains("case")) {
            return "Go to the Report Case section, enter description, location, upload image, and submit the case.";
        }

        else if (input.contains("maps") || input.contains("google map")) {
            return "Click 'Open Google Maps' to verify the exact place and then update the location note manually.";
        }

        else if (input.contains("emergency") || input.contains("urgent") || input.contains("help")) {
            return "In an emergency, ensure your own safety first, keep the animal calm, and contact nearby veterinary or rescue support immediately.";
        }

        else if (input.contains("first aid")) {
            return "Basic first aid includes keeping the animal calm, controlling visible bleeding, and avoiding unnecessary movement until expert help arrives.";
        }

        else if (input.contains("save animal") || input.contains("rescue")) {
            return "Try to move the animal to a safer area only if it can be done safely. Then report the case or call a rescue helper.";
        }

        else if (input.contains("thank")) {
            return "You're welcome. I am always here to help animals and their rescuers.";
        }

        else if (input.contains("bye")) {
            return "Goodbye. Take care, and thank you for helping animals.";
        }

        else {
            return "I am not fully sure about that. You can ask me about injured animals, bleeding, food, rescue, report case, or location help.";
        }
    }
}