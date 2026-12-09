//Demonstrates creating multiple AWT frames with different sizes, locations, and background colors.
import java.awt.*;
public class MultipleFrame {
  public static void main(String[] args){
    //Creating first objects of Frame
    Frame frame1 = new Frame();
    //frame1 properties
    frame1.setSize(100, 100);
    frame1.setLocation(50, 50);
    frame1.setVisible(true);
    frame1.setBackground(Color.RED);

    //Creating another objects Of Frame 
    Frame frame2 = new Frame();
    //frame2 properties 
    frame2.setSize(200, 200);
    frame2.setLocation(150, 150);
    frame2.setBackground(Color.blue);
     frame2.setVisible(true);

  }
}
