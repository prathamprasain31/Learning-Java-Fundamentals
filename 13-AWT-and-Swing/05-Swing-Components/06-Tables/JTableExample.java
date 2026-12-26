//Display student Records in tabular formats
import javax.swing.*;
import java.awt.*;

public class JTableExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Student Records");

            frame.setSize(500, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            String[] columns = {
                "ID", "Name", "Semester", "Department"
            };

            Object[][] data = {
                {1, "Pratham", "Second", "Software Engineering"},
                {2, "Ram", "Third", "Computer Engineering"},
                {3, "Hari", "Fourth", "Software Engineering"},
                {4, "Sita", "Second", "Computer Engineering"}
            };

            JTable table = new JTable(data, columns);

            JScrollPane scrollPane = new JScrollPane(table);

            frame.add(scrollPane, BorderLayout.CENTER);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}