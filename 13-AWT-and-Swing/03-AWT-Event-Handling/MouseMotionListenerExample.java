
/*
Display the current mouse coordinates while moving the mouse inside a frame.

Concepts: MouseMotionListener, MouseEvent, mouseMoved(), mouseDragged().
*/

import java.awt.*;
import java.awt.event.*;

public class MouseMotionListenerExample extends Frame implements MouseMotionListener {

    Label lbl;

    MouseMotionListenerExample() {
        setTitle("Mouse Motion Listener Example");
        setLayout(new FlowLayout());

        lbl = new Label("Move your mouse inside the Frame");

        add(lbl);
        addMouseMotionListener(this);

        setSize(500, 300);
        setVisible(true);
        addWindowListener(new WindowAdapter() {
    public void windowClosing(WindowEvent e) {
        dispose();
        System.exit(0);
    }
});
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        lbl.setText("Mouse Coordinates: X = " + e.getX()
                    + " Y = " + e.getY());
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        lbl.setText("Dragging: X = " + e.getX()
                    + " Y = " + e.getY());
    }

    public static void main(String[] args) {
        new MouseMotionListenerExample();
    }
}
