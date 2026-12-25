//Creating  a dropdown menu for semester selection.
import javax.swing.*;
import java.awt.*;

public class JComboBoxExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Semester Selection");

            frame.setSize(400, 200);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("Select Semester:");

            String[] semesters = {
                "First Semester",
                "Second Semester",
                "Third Semester",
                "Fourth Semester",
                "Fifth Semester",
                "Sixth Semester",
                "Seventh Semester",
                "Eighth Semester"
            };

            JComboBox<String> semesterBox = new JComboBox<>(semesters);

            JButton submit = new JButton("Submit");

            submit.addActionListener(e -> {

                String semester =
                    (String) semesterBox.getSelectedItem();

                JOptionPane.showMessageDialog(
                    frame,
                    "Selected: " + semester
                );
            });

            frame.add(label);
            frame.add(semesterBox);
            frame.add(submit);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}