// Creating a form using multiple layout managers and panels.

import javax.swing.*;
import java.awt.*;

public class CombinedLayoutExample {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Combined Layout Example");

        // Main frame uses BorderLayout
        frame.setLayout(new BorderLayout(10, 10));

        // ---------------- HEADER PANEL ----------------

        JPanel headerPanel = new JPanel(new FlowLayout());

        JLabel title = new JLabel("REGISTRATION FORM");

        headerPanel.add(title);

        // ---------------- FORM PANEL ----------------

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JLabel genderLabel = new JLabel("Gender:");

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        ButtonGroup genderGroup = new ButtonGroup();

        genderGroup.add(male);
        genderGroup.add(female);

        genderPanel.add(male);
        genderPanel.add(female);

        JLabel addressLabel = new JLabel("Address:");
        JTextField addressField = new JTextField();

        // Adding components to GridLayout
        formPanel.add(nameLabel);
        formPanel.add(nameField);

        formPanel.add(emailLabel);
        formPanel.add(emailField);

        formPanel.add(passwordLabel);
        formPanel.add(passwordField);

        formPanel.add(genderLabel);
        formPanel.add(genderPanel);

        formPanel.add(addressLabel);
        formPanel.add(addressField);

        // ---------------- BUTTON PANEL ----------------

        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton submitButton = new JButton("Submit");
        JButton resetButton = new JButton("Reset");

        buttonPanel.add(submitButton);
        buttonPanel.add(resetButton);

        // ---------------- CENTER PANEL ----------------

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(formPanel, BorderLayout.CENTER);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ---------------- FOOTER PANEL ----------------

        JPanel footerPanel = new JPanel(new FlowLayout());

        JLabel footerLabel = new JLabel("Registration System");

        footerPanel.add(footerLabel);

        // ---------------- ADDING PANELS TO FRAME ----------------

        frame.add(headerPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(footerPanel, BorderLayout.SOUTH);

        // ---------------- BUTTON ACTIONS ----------------

        submitButton.addActionListener(e -> {

            String name = nameField.getText();
            String email = emailField.getText();

            String gender = "";

            if (male.isSelected()) {
                gender = "Male";
            } else if (female.isSelected()) {
                gender = "Female";
            }

            JOptionPane.showMessageDialog(
                frame,
                "Name: " + name +
                "\nEmail: " + email +
                "\nGender: " + gender,
                "Registration Details",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        resetButton.addActionListener(e -> {

            nameField.setText("");
            emailField.setText("");
            passwordField.setText("");
            addressField.setText("");

            genderGroup.clearSelection();
        });

        // Frame settings
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
