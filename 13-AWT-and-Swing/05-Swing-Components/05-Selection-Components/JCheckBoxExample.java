//creating a form for selecting multiple subjects
import javax.swing.*;
import java.awt.*;

public class JCheckBoxExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Subject Selection");

            frame.setSize(400, 300);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("Select Your Subjects:");

            JCheckBox java = new JCheckBox("Java");
            JCheckBox cpp = new JCheckBox("C++");
            JCheckBox dbms = new JCheckBox("DBMS");
            JCheckBox dsa = new JCheckBox("DSA");

            JButton submit = new JButton("Submit");

            submit.addActionListener(e -> {

                String selected = "Selected Subjects: ";

                if (java.isSelected()) {
                    selected += "\nJava";
                }

                if (cpp.isSelected()) {
                    selected += "\nC++";
                }

                if (dbms.isSelected()) {
                    selected += "\nDBMS";
                }

                if (dsa.isSelected()) {
                    selected += "\nDSA";
                }

                JOptionPane.showMessageDialog(frame, selected);
            });

            frame.add(label);
            frame.add(java);
            frame.add(cpp);
            frame.add(dbms);
            frame.add(dsa);
            frame.add(submit);

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}