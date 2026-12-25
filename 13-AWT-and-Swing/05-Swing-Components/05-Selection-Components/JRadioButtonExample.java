//creating a gender selection form using ButtonGroup
import javax.swing.*;
import java.awt.*;

public class JRadioButtonExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Gender Selection");

            frame.setSize(400, 250);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("Select Your Gender:");

            JRadioButton male = new JRadioButton("Male");
            JRadioButton female = new JRadioButton("Female");
            JRadioButton other = new JRadioButton("Other");

            ButtonGroup group = new ButtonGroup();

            group.add(male);
            group.add(female);
            group.add(other);

            JButton submit = new JButton("Submit");

            submit.addActionListener(e -> {

                String gender = "Not Selected";

                if (male.isSelected()) {
                    gender = "Male";
                } else if (female.isSelected()) {
                    gender = "Female";
                } else if (other.isSelected()) {
                    gender = "Other";
                }

                JOptionPane.showMessageDialog(
                    frame,
                    "Selected Gender: " + gender
                );
            });

            frame.add(label);
            frame.add(male);
            frame.add(female);
            frame.add(other);
            frame.add(submit);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}