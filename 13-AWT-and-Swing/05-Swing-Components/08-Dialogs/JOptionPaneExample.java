//Display different types of dialog boxes
import javax.swing.*;

public class JOptionPaneExample {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Information Dialog
            JOptionPane.showMessageDialog(
                null,
                "Welcome to Java Swing!",
                "Information",
                JOptionPane.INFORMATION_MESSAGE
            );

            // Warning Dialog
            JOptionPane.showMessageDialog(
                null,
                "Please check your input!",
                "Warning",
                JOptionPane.WARNING_MESSAGE
            );

            // Error Dialog
            JOptionPane.showMessageDialog(
                null,
                "Something went wrong!",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

            // Input Dialog
            String name = JOptionPane.showInputDialog(
                null,
                "Enter Your Name:"
            );

            if (name != null) {
                JOptionPane.showMessageDialog(
                    null,
                    "Welcome, " + name
                );
            }

            // Confirmation Dialog
            int choice = JOptionPane.showConfirmDialog(
                null,
                "Do you want to continue?",
                "Confirmation",
                JOptionPane.YES_NO_CANCEL_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "You selected YES");
            } else if (choice == JOptionPane.NO_OPTION) {
                JOptionPane.showMessageDialog(null, "You selected NO");
            } else if (choice == JOptionPane.CANCEL_OPTION) {
                JOptionPane.showMessageDialog(null, "You selected CANCEL");
            }
        });
    }
}