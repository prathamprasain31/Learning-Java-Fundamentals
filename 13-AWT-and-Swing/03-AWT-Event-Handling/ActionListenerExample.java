//Create a button that displays a message when clicked.
//Concepts: Button, ActionListener, ActionEvent, actionPerformed().

import java.awt.*;
import java.awt.event.*;
public class ActionListenerExample extends Frame implements ActionListener{
  Button btn;
  Label lbl;
  ActionListenerExample(){
    setTitle("Action Listener Example");
    setLayout(new FlowLayout());

    btn = new Button("Click Me");
    lbl = new Label("Waiting for action.....");

    add(btn);
    add(lbl);

    btn.addActionListener(this);

    setSize(400,200);
    setVisible(true);
  }
  public void actionPerformed(ActionEvent e){
    lbl.setText("Button Clicked Successfully!");
  }
  public static void main(String[] args){
    new ActionListenerExample();
  }
}
//git commit -m "Add ActionListener demonstration"