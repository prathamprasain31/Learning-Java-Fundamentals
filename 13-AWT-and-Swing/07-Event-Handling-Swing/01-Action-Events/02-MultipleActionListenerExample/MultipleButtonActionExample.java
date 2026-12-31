//Create a multiple buttons and Performs different Actions depending on which button is clicked
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MultipleButtonActionExample implements ActionListener{
    JFrame frame;
    JButton red,blue,green;
  public MultipleButtonActionExample(){
    
//Creating a frame
 frame = new JFrame("Multiple Button Action Example");

//creating multiple button with different names
 red = new JButton("Red");
 blue = new JButton("Blue");
 green = new JButton("Green");

 //Adding Layouts
 frame.setLayout(new FlowLayout());

 //Adding components into the Frame
 frame.add(red);
 frame.add(blue);
 frame.add(green);

//Adding ActionListener
red.addActionListener(this);
blue.addActionListener(this);
green.addActionListener(this);

//frame Properties
frame.setSize(400,300);
frame.setLocationRelativeTo(null);
frame.setVisible(true);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

  }
@Override
public void actionPerformed(ActionEvent e){
  if(e.getSource()==red){
    frame.getContentPane().setBackground(Color.RED);
  }else if(e.getSource()==blue){
    frame.getContentPane().setBackground(Color.BLUE);
  }else{
    frame.getContentPane().setBackground(Color.GREEN);
  }
}

  public static void main(String[] args) {
    new MultipleButtonActionExample();
  }
}
