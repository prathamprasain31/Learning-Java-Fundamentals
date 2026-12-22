//Displaying student informations
import java.awt.*;
import javax.swing.*;
public class JLabelExample{
  public static void main(String[] args){
    SwingUtilities.invokeLater(()->{
      JFrame frame = new JFrame("Student Information");
      frame.setSize(400,300);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setLayout(new GridLayout(4,1));

      JLabel title = new JLabel("Student Information",SwingConstants.CENTER);
      JLabel name = new JLabel("Name: Pratham Prasai");
      JLabel college = new JLabel("College: Ncit");
      JLabel course = new JLabel("Course: Software Engineering");

      title.setFont(new Font("Arial",Font.BOLD,20));
      title.setForeground(Color.BLUE);

      frame.add(title);
      frame.add(name);
      frame.add(college);
      frame.add(course);

      frame.setLocationRelativeTo(null);
      frame.setVisible(true);
    });
  }
}