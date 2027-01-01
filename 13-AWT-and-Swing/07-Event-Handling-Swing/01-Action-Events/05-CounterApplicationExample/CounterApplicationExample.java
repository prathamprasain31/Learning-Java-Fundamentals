//Create increment and decrement buttons to increase or decrease a counter.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CounterApplicationExample extends JFrame {

    int count = 0;

    JLabel counterLabel;
    JButton incrementButton;
    JButton decrementButton;

    CounterApplicationExample() {

        setTitle("Counter Application");
        setSize(350, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        counterLabel = new JLabel("Count: 0");

        incrementButton = new JButton("Increment");
        decrementButton = new JButton("Decrement");

        add(counterLabel);
        add(incrementButton);
        add(decrementButton);

        incrementButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                count++;
                counterLabel.setText("Count: " + count);
            }
        });

        decrementButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                count--;
                counterLabel.setText("Count: " + count);
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CounterApplicationExample();
    }
}

