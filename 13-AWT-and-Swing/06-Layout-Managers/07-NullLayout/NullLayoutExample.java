//Positioning components manually and understand absolute positioning.
import javax.swing.*;
public class NullLayoutExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Null Layout Example");

        // Creating JPanel
        JPanel panel = new JPanel();

        // Disabling automatic layout management
        panel.setLayout(null);

        // Creating components
        JLabel title = new JLabel("LOGIN FORM");

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        // Setting component positions and dimensions
        title.setBounds(130, 20, 120, 30);

        userLabel.setBounds(40, 80, 100, 30);
        userField.setBounds(140, 80, 150, 30);

        passLabel.setBounds(40, 130, 100, 30);
        passField.setBounds(140, 130, 150, 30);

        loginButton.setBounds(140, 190, 100, 30);

        // Adding components to panel
        panel.add(title);

        panel.add(userLabel);
        panel.add(userField);

        panel.add(passLabel);
        panel.add(passField);

        panel.add(loginButton);

        // Adding panel to frame
        frame.add(panel);

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
