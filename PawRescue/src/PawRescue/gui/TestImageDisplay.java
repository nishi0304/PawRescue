package PawRescue.gui;
import javax.swing.*;
import java.awt.*;

public class TestImageDisplay extends JFrame {
    private Image img;

    public TestImageDisplay() {
        setTitle("Test Image Display");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ✅ Use your full path here
        img = new ImageIcon("C:\\Users\\nishi\\OneDrive\\Pictures\\Dog-backgrounds-pictures-images.jpg").getImage();

        // Just test if image loaded
        System.out.println("Image loaded? " + (img != null));

        setContentPane(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (img != null) {
                    g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
                } else {
                    g.setColor(Color.RED);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TestImageDisplay().setVisible(true));
    }
}
