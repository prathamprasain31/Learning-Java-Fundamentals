//Create a form that accepts a username and password
import java.awt.*;

public class TextAreaExample {
  public static void main(String[] args){
    //creating frame with the title Feedback form
    Frame f = new Frame("FeedBack Form");

    // creating a label mentioning Enter your feedback
    Label l1 = new Label("Enter Your Feedback: ");

    //Creating a multiline Text Area(5 rows, 30 columns)
    TextArea t = new TextArea(5,30);
    Button b = new Button("Submit");

    //Adding Components into the frame
    f.add(l1);
    f.add(t);
    f.add(b);

    f.setLayout(new FlowLayout());
    f.setSize(350,250);
    f.setVisible(true);

  }
}
