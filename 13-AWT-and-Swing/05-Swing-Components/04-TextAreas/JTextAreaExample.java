//Creating multiline feedback form
import javax.swing.*;
import java.awt.*;

public class JTextAreaExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Feedback Form");

            frame.setSize(450, 350);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("Enter Your Feedback:");

            JTextArea feedback = new JTextArea(8, 30);

            feedback.setLineWrap(true);
            feedback.setWrapStyleWord(true);

            JScrollPane scrollPane = new JScrollPane(feedback);

            JButton submit = new JButton("Submit");

            submit.addActionListener(e -> {

                String text = feedback.getText();

                JOptionPane.showMessageDialog(
                    frame,
                    "Your Feedback:\n" + text
                );
            });

            frame.add(label);
            frame.add(scrollPane);
            frame.add(submit);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}