//Creating a swing application using SwingUtilities.invokeLater()
import javax.swing.*;
public class SwingUtilitiesExample{
  public static void main(String[] args){
    SwingUtilities.invokeLater(()->{
      JFrame frame = new JFrame("Swing Utilities Example");
      frame.setSize(500,350);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      JLabel label = new JLabel("Welcome to Java Swing!", SwingConstants.CENTER);
      
      frame.add(label);

      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
    });
  }
}