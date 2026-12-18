//Set the title, Size,location and default close Operation
import javax.swing.*;
public class JFrameProperties{
  public static void main(String[] args){
    JFrame frame = new JFrame();

    //setting window title
    frame.setTitle("JFrame Properties");

    //setting window Dimensions
    frame.setSize(600,400);

    //setting window Position
    frame.setLocation(300,150);

    //Setting Close Operation
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    //Displaying window
    frame.setVisible(true);
  }
}