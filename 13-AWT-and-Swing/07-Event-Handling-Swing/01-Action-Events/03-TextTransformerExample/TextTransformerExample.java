// Create a text field and two buttons to convert entered text into uppercase and lowercase.
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TextTransformerExample implements ActionListener{
 JTextField txt,answer;
 JButton uppercase,lowercase;
  public TextTransformerExample(){
    JFrame frame = new JFrame();

    //Adding Frame Properties
    frame.setSize(400,300);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);
    frame.setLayout(new FlowLayout());

    //Creating text Fields
    txt = new JTextField(15);
    answer = new JTextField(15);

    //Creating Buttons
    uppercase = new JButton("UpperCase");
    lowercase = new JButton("LowerCase");

    //Adding all the components into the frame
    frame.add(txt);
    frame.add(answer);
    frame.add(uppercase);
    frame.add(lowercase);

    uppercase.addActionListener(this);
    lowercase.addActionListener(this);
    
    frame.setVisible(true);
  }
  @Override
  public void actionPerformed(ActionEvent e){
    String str = txt.getText();
    if(str.isEmpty()){
      answer.setText("Please Enter Valid Text");
      return;
    }
    else if(e.getSource()==uppercase){
    answer.setText(str.toUpperCase());
    }
    else if(e.getSource()==lowercase){
      answer.setText(str.toLowerCase());
    }
  }
public static void main(String[] args) {
  new TextTransformerExample();
}
}