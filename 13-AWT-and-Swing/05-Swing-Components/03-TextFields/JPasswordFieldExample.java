//Creating a password input fields
import javax.swing.*;
import java.awt.*;

public class JPasswordFieldExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Password Input");

            frame.setSize(400, 200);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("Enter Password:");

            JPasswordField passwordField = new JPasswordField(20);

            JButton submit = new JButton("Submit");

            JLabel result = new JLabel();

            submit.addActionListener(e -> {

                char[] password = passwordField.getPassword();

                if (password.length > 0) {
                    result.setText("Password Entered Successfully!");
                } else {
                    result.setText("Please Enter Password!");
                }

                java.util.Arrays.fill(password, ' ');
            });

            frame.add(label);
            frame.add(passwordField);
            frame.add(submit);
            frame.add(result);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}