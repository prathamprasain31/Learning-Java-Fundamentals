//Creating multiple buttons with different actions 
import javax.swing.*;
import java.awt.*;

public class JButtonExample {
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {

      JFrame frame = new JFrame("Button Example");

      frame.setSize(400, 250);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setLayout(new FlowLayout());

      JButton button1 = new JButton("Click me");
      JButton button2 = new JButton("Change Text");
      JButton button3 = new JButton("Exit");

      JLabel label = new JLabel("perform an action");

      button1.addActionListener(e -> {
        JOptionPane.showMessageDialog(frame, "Button 1 Clicked!");
      });

      button2.addActionListener(e -> {
        label.setText("Text Changed successfully!");
      });

      button3.addActionListener(e -> {
        System.exit(0);
      });

      frame.add(button1);
      frame.add(button2);
      frame.add(button3);
      frame.add(label);

      frame.setLocationRelativeTo(null);
      frame.setVisible(true);

    });
  }
}