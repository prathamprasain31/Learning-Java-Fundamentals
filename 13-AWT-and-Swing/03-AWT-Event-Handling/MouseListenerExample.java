//Display messages when the mouse enters, exits, clicks, presses or releases on a frame.

//Concepts: MouseListener, MouseEvent, mouseClicked(), mouseEntered(), mouseExited().
import java.awt.*;
import java.awt.event.*;
public class MouseListenerExample extends Frame implements MouseListener{
Label lbl;
MouseListenerExample(){
  setTitle("Mouse Listener Example");
  setLayout(new FlowLayout());

  lbl = new Label("Perform mouse Action Inside the frame");

  add(lbl);
  addMouseListener(this);
  setSize(500,300);
  setVisible(true);
}
@Override
public void mouseClicked(MouseEvent e){
  lbl.setText("Mouse Clicked");
}
@Override
public void mouseEntered(MouseEvent e){}
@Override
public void mouseExited(MouseEvent e){}
@Override
public void mousePressed(MouseEvent e){}
@Override
public void mouseReleased(MouseEvent e){}
public static void main(String[] args) {
  new MouseListenerExample();
}
}
//git commit -m "Add MouseListener demonstration"