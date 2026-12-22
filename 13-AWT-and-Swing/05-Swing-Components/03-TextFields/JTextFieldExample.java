//creating a text field that accepts a student's name
import javax.swing.*;
import java.awt.*;
public class JTextFieldExample{
  public static void main(String[] args){
    SwingUtilities.invokeLater(() -> {
      JFrame frame = new JFrame("Student Name Input");

      frame.setSize(400,200);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setLayout(new FlowLayout());

      JLabel label = new JLabel("Enter student Name: ");
      JTextField nameField = new JTextField(20);

      JButton submit = new JButton("Submit");
      JLabel result = new JLabel();
      
      submit.addActionListener(e ->{
        String name = nameField.getText();
        result.setText("Student Name: "+ name);
      });

      frame.add(label);
      frame.add(nameField);
      frame.add(submit);
      frame.add(result);

      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
    });
  }
}