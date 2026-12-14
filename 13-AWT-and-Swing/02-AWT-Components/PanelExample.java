//Demonstrating a frame containing multiple pannels
import java.awt.*;
import java.awt.event.*;
public class PanelExample extends Frame {

    PanelExample() {

        setTitle("Multiple Panels");
        setSize(450, 300);
        setLayout(new GridLayout(3, 2));

        // First Panel
        Panel panel1 = new Panel();
        panel1.setBackground(Color.LIGHT_GRAY);

        Label heading = new Label("Student Information");
        panel1.add(heading);

        // Second Panel
        Panel panel2 = new Panel();
        panel2.setBackground(Color.CYAN);

        Label nameLabel = new Label("Name:");
        TextField nameField = new TextField(15);

        panel2.add(nameLabel);
        panel2.add(nameField);

        // Third Panel
        Panel panel3 = new Panel();
        panel3.setBackground(Color.PINK);

        Button submit = new Button("Submit");
        Button clear = new Button("Clear");

        panel3.add(submit);
        panel3.add(clear);

        clear.addActionListener(e -> nameField.setText(""));

        submit.addActionListener(e -> {
            System.out.println("Student Name: " + nameField.getText());
        });

        // Adding panels to Frame
        add(panel1);
        add(panel2);
        add(panel3);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new PanelExample();
    }
}

