//Creating checkbox to select mutliple programming languages 
import java.awt.*;

public class CheckBoxExample extends Frame {

  public CheckBoxExample() {
    
    //setting the titles name as Programming language
    setTitle("Programming Language");

    //defining the size of the Frame
    setSize(400, 300);

    setLayout(new FlowLayout());
    Label heading = new Label("Select Your Programming Languages: ");
    add(heading);
    
    //Creating checkbox of different names
    Checkbox java = new Checkbox("Java");
    Checkbox cpp = new Checkbox("C++");
    Checkbox python = new Checkbox("Python");
    Checkbox Javascript = new Checkbox("Javascript");
    Checkbox c = new Checkbox("C");
    
    //adding those created checkboxes into the frame 
    add(java);
    add(cpp);
    add(python);
    add(Javascript);
    add(c);

    //lastly making visible to all those components inside the frame
    setVisible(true);
    
  }

  public static void main(String[] args) {
    new CheckBoxExample();

  }
}