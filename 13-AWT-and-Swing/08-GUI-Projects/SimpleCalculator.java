//Creating a simple calculators with small UI using java awt and swing even with eventhandling 
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class SimpleCalculator extends JFrame implements ActionListener {

    JButton add, subtraction,clear;
    JTextField firstNum, secondNum, result;

    public SimpleCalculator() {

        // Creating text fields
        firstNum = new JTextField(15);
        secondNum = new JTextField(15);
        result = new JTextField(15);

        // Result should not be editable
        result.setEditable(false);

        // Creating buttons
        add = new JButton("Add");
        subtraction = new JButton("Subtraction");
        clear = new JButton("Clear");

        // Setting layout
        setLayout(new FlowLayout());

        // Adding components
        add(firstNum);
        add(secondNum);
        add(result);
        add(add);
        add(subtraction);
        add(clear);

        // Registering ActionListeners
        add.addActionListener(this);
        subtraction.addActionListener(this);
        clear.addActionListener(this);

        // JFrame properties
        setTitle("Simple Calculator");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        try {

            // Getting values from text fields
            int num1 = Integer.parseInt(firstNum.getText());
            int num2 = Integer.parseInt(secondNum.getText());

            // Addition operation
            if (e.getSource() == add) {

                int sum = num1 + num2;
                result.setText(""+sum);

            }

            // Subtraction operation
            else if (e.getSource() == subtraction) {

                int difference = num1 - num2;
                result.setText(""+difference);

            }
            else{
              int reset = 0;
              result.setText(String.valueOf(reset));
            }

        } catch (NumberFormatException ex) {

            result.setText("Invalid Input!");
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}
