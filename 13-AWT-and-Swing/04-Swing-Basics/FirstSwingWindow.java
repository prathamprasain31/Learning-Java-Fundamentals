//Creating first Swing window using JFrame
import javax.swing.*;
class FirstSwingWindow{
public static void main(String[] args){
  //creating a JFrame
  JFrame frame = new JFrame("My first Swing Window");

  //setting window dimensions
  frame.setSize(500,400);

  //Setting close operations
  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

  frame.setVisible(true);
}
}