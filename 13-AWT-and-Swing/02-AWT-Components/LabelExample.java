//creating a frame with three labels inside it and also demonstrating Frame properties suchas add(),setLayout(),setSize(); 
import java.awt.*;
public class LabelExample{
  public static void main(String[] args){
    Frame f = new Frame("Label Example");

    //Creating three labels with named l1,l2,l3
    Label l1 = new Label("Name: ");
    Label l2 = new Label("Address: ");
    Label l3 = new Label("Semester: ");

    //By Creating labels it wont be finished. We have to push that labels into the frame using add();
    f.add(l1);
    f.add(l2);
    f.add(l3);

    //To arrange it horizontally we use FlowLayout()
    f.setLayout(new FlowLayout());

    //making an Frame size to 300*200
    f.setSize(300,200);

    //And the last part we have to make the components to be visible in the Frame so we use setVisible(boolean). Boolean can be true or false based on the developer preferences
    f.setVisible(true);
  }
}