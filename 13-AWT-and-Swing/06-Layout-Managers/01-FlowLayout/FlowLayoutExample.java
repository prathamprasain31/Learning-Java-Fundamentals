/*Write a Java Programs to arrange Five Buttons horizontally using FlowLayout */

import java.awt.*;
import javax.swing.*;

public class FlowLayoutExample {
public static void main(String[] args){
  JFrame frame = new JFrame();
  frame.setTitle("Flow Layout Examples");
  frame.setSize(400,400);
  
  //Creating 5 different Buttons 
  JButton button1 = new JButton("Button 1");
  JButton button2 = new JButton("Button 2");
  JButton button3 = new JButton("Button 3");
  JButton button4 = new JButton("Button 4");
  JButton button5 = new JButton("Button 5");

  //Adding Buttons into the frame
  frame.add(button1);
  frame.add(button2);
  frame.add(button3);
  frame.add(button4);
  frame.add(button5);
  
  frame.setLayout(new FlowLayout(FlowLayout.CENTER,15,20));
  /*FlowLayout.CENTER helps to align buttons in the center
   15 represents Horizontal gap between buttons(pixels)
   20 represents Vertical gap between rows(pixels)
    */

   //setLocationRelativeTo(null) helps to displays the window at the center of the screen
  frame.setLocationRelativeTo(null);
  //function to exit while clicking the X button of the window
  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  //making visible to all components
  frame.setVisible(true);

}
}
//Some tips about FlowLayout(i.e How FlowLayout calculates positions)
/*
#components are arranged from left to right 
#Each Button maintains its preferred size
#Horizontal spacing is maintained between buttons
#if the window becomes to narrow, buttons automatically moves to the next row
#By default, FlowLayout uses center alignment
 */