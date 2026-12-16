//Displaying the Key Pressed by the user Inside a frame
//Concepts used: KeyListener, KeyEvent, keyPressed(), keyReleased(), KeyTyped()
import java.awt.*;
import java.awt.event.*;
public class KeyListenerExample extends Frame implements KeyListener{
  Label lbl;
  KeyListenerExample(){
    setTitle("Key listener Example");
    setLayout(new FlowLayout());
    
    lbl = new Label("Click inside the frame and press any Key");
    add(lbl);

    addKeyListener(this);
    setSize(500,300);
    setVisible(true);

    requestFocus();

  }
  @Override
  public void keyPressed(KeyEvent e){
    lbl.setText("Key Pressed: "+KeyEvent.getKeyText(e.getKeyCode()));
  }
  @Override
  public void keyReleased(KeyEvent e){
    lbl.setText("Key Released: "+KeyEvent.getKeyText(e.getKeyCode()));
  }
  @Override
  public void keyTyped(KeyEvent e){
    lbl.setText("Key Typed: "+e.getKeyChar());
  }
  public static void main(String[] args){
    new KeyListenerExample();
  }
}