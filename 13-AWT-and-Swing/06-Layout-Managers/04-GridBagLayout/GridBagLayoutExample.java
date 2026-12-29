/*Write a Java program to create a student Registration form using GridBagLayout */
//Note: GridBagLayout is more Flexible than Grid Layout because Components can have different sizes and can occupy multiple rows or columns

import javax.swing.*;
import java.awt.*;

public class GridBagLayoutExample {
  public static void main(String[] args) {
    // Creating a JFrame
    JFrame frame = new JFrame("Student Registration Form");

    // set GridBagLayout
    frame.setLayout(new GridBagLayout());

    // Create GridBagConstraints object
    GridBagConstraints gbc = new GridBagConstraints();

    // Set spacing around components
    gbc.insets = new Insets(8, 8, 8, 8);

    // create form components
    JLabel nameLabel = new JLabel("Name: ");
    JTextField nameField = new JTextField(15);

    JLabel emailLabel = new JLabel("Email: ");
    JTextField emailField = new JTextField(15);

    JLabel phoneLabel = new JLabel("Phone No: ");
    JTextField phoneField = new JTextField(15);

    JLabel genderLabel = new JLabel("Gender: ");
    JRadioButton male = new JRadioButton("Male");
    JRadioButton female = new JRadioButton("Female");

    ButtonGroup genderGroup = new ButtonGroup();
    genderGroup.add(male);
    genderGroup.add(female);

    JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
    genderPanel.add(male);
    genderPanel.add(female);

    JLabel courseLabel = new JLabel("Courses: ");
    String courses[] = { "Software Engineering", "Computer Science", "IT" };
    JComboBox<String> courseBox = new JComboBox<>(courses);

    JButton submit = new JButton("Submit");
    JButton reset = new JButton("Reset");

    JPanel buttonPanel = new JPanel(new FlowLayout());
    buttonPanel.add(submit);
    buttonPanel.add(reset);

    // Row 1: Name
    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.LINE_END;
    gbc.fill = GridBagConstraints.NONE;
    frame.add(nameLabel, gbc);

    gbc.gridx = 1;
    gbc.gridy = 0;
    gbc.anchor = GridBagConstraints.LINE_START;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    frame.add(nameField, gbc);

    // Row 2: Email
    gbc.gridx = 0;
    gbc.gridy = 1;
    gbc.anchor = GridBagConstraints.LINE_END;
    gbc.fill = GridBagConstraints.NONE;
    frame.add(emailLabel, gbc);

    gbc.gridx = 1;
    gbc.gridy = 1;
    gbc.anchor = GridBagConstraints.LINE_START;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    frame.add(emailField, gbc);

    // Row 3: Phone
    gbc.gridx = 0;
    gbc.gridy = 2;
    gbc.anchor = GridBagConstraints.LINE_END;
    gbc.fill = GridBagConstraints.NONE;
    frame.add(phoneLabel, gbc);

    gbc.gridx = 1;
    gbc.gridy = 2;
    gbc.anchor = GridBagConstraints.LINE_START;
    gbc.fill = GridBagConstraints.HORIZONTAL;
    frame.add(phoneField, gbc);

    // Row 4: Gender
    gbc.gridx = 0;
    gbc.gridy = 3;
    gbc.anchor = GridBagConstraints.LINE_END;
    gbc.fill = GridBagConstraints.NONE;
    frame.add(genderLabel, gbc);

    gbc.gridx = 1;
    gbc.gridy = 3;
    gbc.anchor = GridBagConstraints.LINE_START;
    gbc.fill = GridBagConstraints.NONE;
    frame.add(genderPanel, gbc);

    // Row 5: Course
    gbc.gridx = 0;
    gbc.gridy = 4;
    gbc.anchor = GridBagConstraints.LINE_END;
    frame.add(courseLabel, gbc);

    gbc.gridx = 1;
    gbc.gridy = 4;
    gbc.anchor = GridBagConstraints.LINE_START;
    frame.add(courseBox, gbc);

    // Row 6: Buttons occupy two columns
    gbc.gridx = 0;
    gbc.gridy = 5;
    gbc.gridwidth = 2;
    gbc.anchor = GridBagConstraints.CENTER;
    frame.add(buttonPanel, gbc);

    frame.setSize(450, 450);
    frame.setLocationRelativeTo(null);
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setVisible(true);

  }
}

// Important observation: In this program, we haven't assigned weightx or weighty, so their default values are 0.0. The form does not automatically distribute extra space proportionally when the window is enlarged.