package PawRescue.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChatBotFrame extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    public ChatBotFrame() {
        setTitle("PawRescue AI Chatbot");
        setSize(400, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });
    }

    private void sendMessage() {
        String userText = inputField.getText();
        chatArea.append("You: " + userText + "\n");

        String response = getBotResponse(userText);
        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    private String getBotResponse(String input) {
        input = input.toLowerCase();

        if (input.contains("dog injured")) {
            return "Keep the dog calm and avoid crowd. Contact nearby vet immediately.";
        } else if (input.contains("bleeding")) {
            return "Apply gentle pressure using clean cloth to stop bleeding.";
        } else if (input.contains("cat")) {
            return "Handle carefully. Cats may scratch when in pain.";
        } else if (input.contains("help")) {
            return "You can report the case and contact emergency services.";
        } else {
            return "Sorry, I didn't understand. Please try again.";
        }
    }
}