//Creating a form that accepts username and password
import java.awt.*;
public class TextFieldExample{
  public static void main(String[] args){
    Frame f = new Frame("Login Form");

    //Creating labels for username and passwords
    Label username = new Label("Username: ");
    Label password = new Label("Password: ");

    //Creating Text fields for taking username and password
    TextField t1 = new TextField(15); //15 refers to the widths interms of column

    TextField t2 = new TextField(15);
 
    //Hiding password
    t2.setEchoChar('*');
    //Creating button for login
    Button b = new Button("Login");
    f.add(username);
    f.add(t1);
    f.add(password);
    f.add(t2);
    f.add(b);

    // setting all the components horizontally using FlowLayout()
    f.setLayout(new FlowLayout());
    f.setSize(300,200);
    f.setVisible(true);
  }
  
}