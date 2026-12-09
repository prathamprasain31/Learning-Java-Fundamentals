//Demonstrates Java AWT Frame visibility, size, and screen positioning using setVisible(), setSize(), and setLocation().
import java.awt.*;
public class FrameVisibility {
  public static void main(String[] args){
    Frame myFrame = new Frame();
    myFrame.setSize(50,50);
    myFrame.setLocation(200, 300);
    myFrame.setVisible(true);
    myFrame.setBackground(Color.BLUE);
 
  }
}
