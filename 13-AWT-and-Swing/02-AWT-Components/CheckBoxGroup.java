//creating a Gender selection from using a CheckBoxGroup
import java.awt.*;
import java.awt.event.*;

public class CheckBoxGroup extends Frame {

    CheckBoxGroup() {

        setTitle("Gender Selection");
        setSize(350, 200);
        setLayout(new FlowLayout());

        Label heading = new Label("Select Your Gender:");

        CheckboxGroup genderGroup = new CheckboxGroup();

        Checkbox male = new Checkbox("Male", genderGroup, false);
        Checkbox female = new Checkbox("Female", genderGroup, false);
        Checkbox other = new Checkbox("Other", genderGroup, false);

        Button submit = new Button("Submit");

        add(heading);
        add(male);
        add(female);
        add(other);
        add(submit);

        submit.addActionListener(e -> {
            Checkbox selected = genderGroup.getSelectedCheckbox();

            if (selected != null) {
                System.out.println("Selected Gender: " + selected.getLabel());
            } else {
                System.out.println("Please select your gender.");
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
        new CheckBoxGroup();
    }
}
