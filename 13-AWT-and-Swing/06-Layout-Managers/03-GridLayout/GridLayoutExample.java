//Write a java program to create 4 X 4 Calculator Button layout using GridLayout

import javax.swing.*;
import java.awt.*;
public class GridLayoutExample {
  public static void main(String[] args) {
    JFrame frame = new JFrame("Calculator GridLayout");

    //set Grid Layout with 4 rows and 4 column and gaps
    frame.setLayout(new GridLayout(4,4,5,10));

    //creating calculator Buttons
    String buttons[] = {
      "7", "8","9","/",
      "4","5","6","X",
      "1","2","3","-",
      "0","C","=","+"
    };

    //Add buttons to the JFrame
    for(int i = 0; i<buttons.length; i++){
      JButton btn = new JButton(buttons[i]);
      frame.add(btn);
    }

    //Set Window Properties
    frame.setSize(250,250);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);

    //Display the window
    frame.setVisible(true);

  }
}

//Important experiment: Resize the JFrame and observe that all 16 buttons maintain equal dimensions.


/*
# Additional information about GridLayout:

1. GridLayout gives all components equal dimensions.
2. Components cannot independently control their cell sizes.
3. The number of components determines how many cells are occupied.
4. If there are more components than the specified grid capacity, GridLayout can adjust the effective number of rows or columns according to its constructor settings.
5. GridLayout is suitable for calculators, keypads and Tic-Tac-Toe games.
 */

