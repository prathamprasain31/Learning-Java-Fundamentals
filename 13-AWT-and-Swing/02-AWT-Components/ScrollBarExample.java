//creating a scrollbar that changes a components value
import java.awt.*;
import java.awt.event.*;

public class ScrollBarExample extends Frame {

    ScrollBarExample() {

        setTitle("Scrollbar Example");
        setSize(400, 250);
        setLayout(new FlowLayout());

        Label heading = new Label("Adjust the Scrollbar:");

        Label valueLabel = new Label("Current Value: 50");

        Scrollbar scrollbar = new Scrollbar(
            Scrollbar.HORIZONTAL, 50, 10, 0, 110  // Here Value = 50, Visible = 10, Minimum = 0, Maximum = 100;
        );

        scrollbar.addAdjustmentListener(e -> {
            int value = scrollbar.getValue();

            valueLabel.setText("Current Value: " + value);
        });

        add(heading);
        add(scrollbar);
        add(valueLabel);

      //This methods is written to close through the X button of the frame. By default it wont be closed
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ScrollBarExample();
    }
}
