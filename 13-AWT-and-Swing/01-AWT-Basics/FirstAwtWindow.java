
/*
 * Program Name: FirstAWTWindow
 * Topic: AWT Basics
 *
 * Description:
 * This program demonstrates how to create a
 * basic desktop window using Java AWT.
 *
 * Concepts Covered:
 * 1. Frame class
 * 2. Object creation
 * 3. setTitle()
 * 4. setSize()
 * 5. setLocation()
 * 6. setVisible()
 *
 * Note:
 * WindowAdapter is used here to handle closing
 * the window. Event handling will be studied
 * in detail in a later section.
 */

import java.awt.*;
import java.awt.event.*;

public class FirstAwtWindow {

    public static void main(String[] args) {

        // Step 1: Create a Frame object
        Frame frame = new Frame();

        // Step 2: Set the window title
        frame.setTitle("My First AWT Window");

        // Step 3: Set window dimensions
        frame.setSize(500, 400);

        // Step 4: Set window position
        frame.setLocation(300, 150);

        // Step 5: Handle window closing
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                frame.dispose();
            }
        });

        // Step 6: Make the window visible
        frame.setVisible(true);
    }
}
