//demonstrating the list of all available courses
import java.awt.*;
import java.awt.event.*;

public class ListExample extends Frame {

    ListExample() {

        setTitle("Available Courses");
        setSize(350, 300);
        setLayout(new FlowLayout());

        Label heading = new Label("Select Your Courses:");

        List courses = new List(5, true);

        courses.add("Software Engineering");
        courses.add("Computer Science");
        courses.add("Information Technology");
        courses.add("Data Science");
        courses.add("Cyber Security");
        courses.add("Artificial Intelligence");
        courses.add("Computer Engineering");

        Button submit = new Button("Submit");

        add(heading);
        add(courses);
        add(submit);

        submit.addActionListener(e -> {
            String[] selected = courses.getSelectedItems();

            System.out.println("Selected Courses:");

            for (String course : selected) {
                System.out.println(course);
            }
        });

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new ListExample();
    }
}
