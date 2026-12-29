//Create two screens and switch between them using buttons.
import javax.swing.*;
import java.awt.*;


public class CardLayoutExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("CardLayout Example");

        // Creating CardLayout
        CardLayout card = new CardLayout();

        // Main panel using CardLayout
        JPanel mainPanel = new JPanel(card);

        // First Screen
        JPanel panel1 = new JPanel();
        panel1.setLayout(new FlowLayout());

        JLabel label1 = new JLabel("Welcome to Screen 1");
        JButton nextButton = new JButton("Next");

        panel1.add(label1);
        panel1.add(nextButton);

        // Second Screen
        JPanel panel2 = new JPanel();
        panel2.setLayout(new FlowLayout());

        JLabel label2 = new JLabel("Welcome to Screen 2");
        JButton backButton = new JButton("Back");

        panel2.add(label2);
        panel2.add(backButton);

        // Adding screens to CardLayout panel
        mainPanel.add(panel1, "Screen1");
        mainPanel.add(panel2, "Screen2");

        // Next button action
        nextButton.addActionListener(e -> {
            card.show(mainPanel, "Screen2");
        });

        // Back button action
        backButton.addActionListener(e -> {
            card.show(mainPanel, "Screen1");
        });

        // Adding main panel to frame
        frame.add(mainPanel);

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
