//Arrange login form components vertically.
import javax.swing.*;


public class BoxLayoutExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("BoxLayout Example");

        // Creating JPanel
        JPanel panel = new JPanel();

        // Applying BoxLayout vertically
        panel.setLayout(
            new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        // Creating components
        JLabel title = new JLabel("LOGIN FORM");
        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField(15);

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField(15);

        JButton loginButton = new JButton("Login");

        // Adding components to panel
        panel.add(title);

        panel.add(Box.createVerticalStrut(50)); //helps to creates 15 pixels of vertical spacing between components.

        panel.add(userLabel);
        panel.add(userField);

        panel.add(Box.createVerticalStrut(50));

        panel.add(passLabel);
        panel.add(passField);

        panel.add(Box.createVerticalStrut(15));

        panel.add(loginButton);

        // Adding panel to frame
        frame.add(panel);

        frame.setSize(350, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
