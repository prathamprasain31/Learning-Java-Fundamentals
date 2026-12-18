import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.*;
public class JFrameVsFrame{
  public static void main(String[] args){

    //AWT frame
    Frame awtFrame = new Frame("AWT Frame");

    awtFrame.setSize(400,300);
    awtFrame.setLocation(100,100);

    awtFrame.addWindowListener(new WindowAdapter() {
      public void windowClosing(WindowEvent e){
        awtFrame.dispose();
      }
    });
    awtFrame.setVisible(true);
    
    //swing JFrame
    JFrame swingFrame = new JFrame("Swing JFrame");

    swingFrame.setSize(400,300);
    swingFrame.setLocation(550,100);

    swingFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    swingFrame.setVisible(true);
  }
}