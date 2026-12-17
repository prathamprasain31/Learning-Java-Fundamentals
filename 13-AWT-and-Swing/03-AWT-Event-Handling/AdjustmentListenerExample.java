//Displaying the scrollbar Value whenever it changes
//Concepts used: Scrollbar, AdjustmentListener, AdjustmentEvent, adjustmentValueChanged()
import java.awt.*;
import java.awt.event.*;

public class AdjustmentListenerExample extends Frame implements AdjustmentListener {

    Scrollbar sb;
    Label lbl;

    AdjustmentListenerExample() {
        setTitle("Adjustment Listener Example");
        setLayout(new FlowLayout());

        sb = new Scrollbar(Scrollbar.HORIZONTAL, 50, 10, 0, 110);

        lbl = new Label("Scrollbar Value: 50");

        add(sb);
        add(lbl);

        sb.addAdjustmentListener(this);

        setSize(450, 200);
        setVisible(true);
    }

    public void adjustmentValueChanged(AdjustmentEvent e) {
        lbl.setText("Scrollbar Value: " + e.getValue());
    }

    public static void main(String[] args) {
        new AdjustmentListenerExample();
    }
}