//Enable or disable a button when another button is clicked.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ButtonEnableDisableExample extends JFrame {

    JButton targetButton;
    JButton enableButton;
    JButton disableButton;

    ButtonEnableDisableExample() {

        setTitle("Button Enable Disable");
        setSize(400, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        targetButton = new JButton("Target Button");
        enableButton = new JButton("Enable");
        disableButton = new JButton("Disable");

        add(targetButton);
        add(enableButton);
        add(disableButton);

        enableButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                targetButton.setEnabled(true);
            }
        });

        disableButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                targetButton.setEnabled(false);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ButtonEnableDisableExample();
    }
}

