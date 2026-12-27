//Create a slider that controls a numerical values
import javax.swing.*;
import java.awt.*;

public class JSliderExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Slider Example");

            frame.setSize(450, 250);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout());

            JLabel label = new JLabel("Select a Value:");

            JSlider slider = new JSlider(0, 100, 50);

            slider.setPreferredSize(new Dimension(350, 80));

            slider.setMajorTickSpacing(20);
            slider.setMinorTickSpacing(5);

            slider.setPaintTicks(true);
            slider.setPaintLabels(true);

            JLabel result = new JLabel("Current Value: 50");

            slider.addChangeListener(e -> {

                int value = slider.getValue();

                result.setText("Current Value: " + value);
            });
            
            //Adding components into the frame
            frame.add(label);
            frame.add(slider);
            frame.add(result);
             
            //setting frame properties
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}