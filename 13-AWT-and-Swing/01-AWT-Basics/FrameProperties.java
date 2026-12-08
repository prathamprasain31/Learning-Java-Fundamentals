import java.awt.*;
import java.awt.event.*;
class FrameProperties{
  public static void main(String[] args){
  Frame frame = new Frame();
  frame.setTitle("PRATHAM PRASAI");
  frame.setSize(400,400);
  frame.setLocation(20,20);
   frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });
  frame.setBackground(Color.BLUE);
  frame.setVisible(true);
}
}
