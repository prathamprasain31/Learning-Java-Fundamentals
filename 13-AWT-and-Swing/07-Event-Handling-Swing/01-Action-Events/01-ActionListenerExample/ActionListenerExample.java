//create a button and change a JLabel when the button is clicked
import javax.swing.*;
import java.awt.*;

public class ActionListenerExample{
  public static void main(String[] args){
    //creating a new Frame
    JFrame frame = new JFrame();

    //Creating a button with name Click Me!
    JButton button = new JButton("Click Me!");

    //creating a label inside the frame
    JLabel label = new JLabel("Waiting For Click...");

    //Adding the Components inside the frame
    frame.add(button);
    frame.add(label);

    //Adding frame properties
    frame.setLayout(new FlowLayout());
    frame.setSize(400,300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);

    //Adding action Listener in button
    button.addActionListener(e->{
      label.setText("Button is Clicked");
    });
    
    //Making visible to the frame on the screen
    frame.setVisible(true);

  }
}