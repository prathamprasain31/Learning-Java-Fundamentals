import java.awt.*;
import java.awt.event.*;
public class FrameClosing {
  public static void main(String[] args){
    Frame frame = new Frame("New Frame");
    frame.setSize(200, 200);
    frame.setLocation(100, 100);
     frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
        frame.setVisible(true);
  }
}

