/*Write a Java Program to create five buttons in five different regions of a JFrame using BorderLayout */
import javax.swing.*;
import java.awt.*;
public class BorderLayoutExample{
  public static void main(String[] args) {
    JFrame frame = new JFrame("Border Layout Examples");

    //for Setting BorderLayout With horizontal and vertical gaps we used like this
    //frame.setLayout(new BorderLayout(10,20));

    //without setting horizontal and vertical gaps
    frame.setLayout(new BorderLayout());

    //Creating five buttons with different positions names
    JButton north = new JButton("North");
    JButton south = new JButton("South");
    JButton east = new JButton("East");
    JButton west = new JButton("West");
    JButton center = new JButton("Center");
    
    //Now its time for adding button onto different five positions
    frame.add(north, BorderLayout.NORTH);
    frame.add(south, BorderLayout.SOUTH);
    frame.add(east, BorderLayout.EAST);
    frame.add(west, BorderLayout.WEST);
    frame.add(center, BorderLayout.CENTER);

    //Set Window Properties
    frame.setSize(500,300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);
  }
}

/*important Observation: Resize the JFrame. Observe how the CENTER button expands or shrinks while the other regions retain their preferred dimensions in their respective directions.
*/