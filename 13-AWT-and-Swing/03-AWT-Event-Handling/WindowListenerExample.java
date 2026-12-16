//Displaying messages when a window opens or closes
//Concepts used: WindowListener, WindowEvent, WindowAdapter,windowOpened(), windowClosing()

import java.awt.*;
import java.awt.event.*;
public class WindowListenerExample extends Frame{
  WindowListenerExample(){
    setTitle("Window Listener Example");
    setLayout(new FlowLayout());

    add(new Label("Observe the console when the window opens or closes."));

    addWindowListener(new WindowAdapter() {
      public void windowOpened(WindowEvent e){
        System.out.println("Window Opened");
      }
      public void windowClosing(WindowEvent e){
        System.out.println("Window Closing");
        dispose();
      }
      public void windowClosed(WindowEvent e){
        System.out.println("Window Closed");
      }
    });
    setSize(450,200);
    setVisible(true);
  }
  public static void main(String[] args) {
    new WindowListenerExample();
  }
}