import java.awt.*;
public class ButtonExample{
  public static void main(String[] args){
    Frame f = new Frame("Button Example");

    //Creating three Buttons intially and named as b1, b2, b3
    Button b1 = new Button("Button 1");
    Button b2 = new Button("Button 2");
    Button b3 = new Button("Button 3");

    //Now we have to add Buttons inside the frame using add()
    f.add(b1);
    f.add(b2);
    f.add(b3);

    // setting layouts as usual/default(i.e Horizontal)
    f.setLayout(new FlowLayout());

    // setVisible helps to make components(such as Buttons) visible on the frame
    f.setVisible(true);
  }
}
