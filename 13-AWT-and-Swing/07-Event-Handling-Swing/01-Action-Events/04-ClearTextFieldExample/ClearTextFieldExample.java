//Create a text field and a button to clear its contents when clicked.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ClearTextFieldExample extends JFrame {

    JTextField textField;
    JButton clearButton;

    ClearTextFieldExample() {

        setTitle("Clear Text Field");
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        textField = new JTextField(20);
        clearButton = new JButton("Clear");

        add(textField);
        add(clearButton);

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                textField.setText("");
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ClearTextFieldExample();
    }
}
