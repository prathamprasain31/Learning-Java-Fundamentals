//Display the selected programming language from a Choice component.
//Concepts: Choice, ItemListener, ItemEvent, itemStateChanged().

import java.awt.*;
import java.awt.event.*;
public class ItemListenerExample extends Frame implements ItemListener{
  Choice choice;
  Label lbl;
  ItemListenerExample(){
    setTitle("Item Listener Example");
    setLayout(new FlowLayout());

    choice = new Choice();
    choice.add("Java");
    choice.add("C++");
    choice.add("Python");
    choice.add("Javascript");

    lbl = new Label("Select a programming Language ");
    add(choice);
    add(lbl);
    choice.addItemListener(this);
    setSize(400,200);
    setVisible(true);
  }
  public void itemStateChanged(ItemEvent e) {
    lbl.setText("Selected: "+choice.getSelectedItem());
  }
  public static void main(String[] args) {
    new ItemListenerExample();
  }
}
//git commit -m "Add ItemListener demonstration"