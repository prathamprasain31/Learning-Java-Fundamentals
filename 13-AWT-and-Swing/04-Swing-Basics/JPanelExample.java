import javax.swing.*;
import java.awt.*;
public class JPanelExample{
  public static void main(String[] args){
    JFrame frame = new JFrame("Three JPanel Example");

    frame.setSize(600,400);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    //creating three panels
    JPanel panel1 = new JPanel();
    JPanel panel2 = new JPanel();
    JPanel panel3 = new JPanel();

    //setting background Colors
    panel1.setBackground(Color.RED);
    panel2.setBackground(Color.GREEN);
    panel3.setBackground(Color.BLUE);

    //setting layout of JFrame
    frame.setLayout(new GridLayout(3,1));

    //Ading panels to JFrame
    frame.add(panel1);
    frame.add(panel2);
    frame.add(panel3);

    frame.setVisible(true);
  }
}