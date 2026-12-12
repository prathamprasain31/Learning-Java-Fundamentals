//Creating a dropdown menu for all the semesters
import java.awt.*;
import java.awt.event.*;

public class ChoiceExample extends Frame {

    ChoiceExample() {

        setTitle("Semester Selection");
        setSize(350, 200);
        setLayout(new FlowLayout());

        Label heading = new Label("Select Your Semester:");

        Choice semester = new Choice();

        semester.add("First Semester");
        semester.add("Second Semester");
        semester.add("Third Semester");
        semester.add("Fourth Semester");
        semester.add("Fifth Semester");
        semester.add("Sixth Semester");
        semester.add("Seventh Semester");
        semester.add("Eighth Semester");

        Button submit = new Button("Submit");

        add(heading);
        add(semester);
        add(submit);

        submit.addActionListener(e -> {
            System.out.println("Selected: " + semester.getSelectedItem());
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ChoiceExample();
    }
}
