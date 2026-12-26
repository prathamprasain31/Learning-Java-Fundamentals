//Displaying a list of available courses.
import javax.swing.*;
import java.awt.*;

public class JListExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Available Courses");

            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("Select Available Courses:");

            String[] courses = {
                "Java Programming",
                "Python Programming",
                "C++ Programming",
                "Web Development",
                "Database Management",
                "Data Structures"
            };

            JList<String> courseList = new JList<>(courses);

            courseList.setSelectionMode(
                ListSelectionModel.MULTIPLE_INTERVAL_SELECTION
            );

            JScrollPane scrollPane = new JScrollPane(courseList);

            scrollPane.setPreferredSize(new Dimension(250, 130));

            JButton submit = new JButton("Submit");

            submit.addActionListener(e -> {

                java.util.List<String> selected =
                    courseList.getSelectedValuesList();

                JOptionPane.showMessageDialog(
                    frame,
                    "Selected Courses:\n" + selected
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