# 05 - Swing Components

## 1. Introduction to Swing Components

Swing provides built-in GUI components for developing interactive desktop applications in Java.

These components are available mainly in the `javax.swing` package.

Common Swing components include:

- `JLabel` – Displays text or images.
- `JButton` – Creates clickable buttons.
- `JTextField` – Accepts single-line text.
- `JPasswordField` – Accepts password input.
- `JTextArea` – Accepts multiline text.
- `JCheckBox` – Allows multiple selections.
- `JRadioButton` – Allows single selection when grouped.
- `JComboBox` – Provides a dropdown menu.
- `JList` – Displays a list of selectable items.
- `JTable` – Displays data in rows and columns.
- `JSlider` – Selects a numerical value using a slider.
- `JOptionPane` – Displays standard dialog boxes.

## 2. Common Component Properties and Methods

Most Swing components inherit common methods from `JComponent`.

| Method | Purpose |
|---|---|
| `setText()` | Sets component text |
| `getText()` | Retrieves component text |
| `setBackground()` | Sets background color |
| `setForeground()` | Sets text or foreground color |
| `setFont()` | Changes font style and size |
| `setEnabled()` | Enables or disables a component |
| `setVisible()` | Shows or hides a component |
| `setToolTipText()` | Sets tooltip information |
| `setBorder()` | Sets component border |
| `setPreferredSize()` | Sets preferred dimensions |
| `setOpaque()` | Controls background painting |

### Font Customization

Syntax:

```java
component.setFont(new Font("Arial", Font.BOLD, 18));
```

Font styles:

- `Font.PLAIN`
- `Font.BOLD`
- `Font.ITALIC`

### Color Customization

```java
component.setBackground(Color.BLUE);
component.setForeground(Color.WHITE);
```

Common colors:

- `Color.RED`
- `Color.GREEN`
- `Color.BLUE`
- `Color.BLACK`
- `Color.WHITE`
- `Color.YELLOW`
- `Color.GRAY`

### Preferred Size

```java
component.setPreferredSize(new Dimension(200, 40));
```

`Dimension(width, height)` specifies the preferred width and height.

**Note:** Preferred size is a sizing hint to the layout manager, not a guarantee of the actual size.

### Borders

```java
component.setBorder(BorderFactory.createLineBorder(Color.BLACK));
```

Other useful borders:

```java
BorderFactory.createEmptyBorder(10, 10, 10, 10);

BorderFactory.createTitledBorder("Student Details");

BorderFactory.createEtchedBorder();
```

Required import:

```java
import javax.swing.border.*;
```

## 3. JLabel

`JLabel` is used to display non-editable text or images.

### Constructor

```java
JLabel label = new JLabel("Student Name");
```

Other constructors:

```java
JLabel label = new JLabel();

JLabel label = new JLabel("Student Name", SwingConstants.CENTER);
```

### Important Methods

| Method | Purpose |
|---|---|
| `setText()` | Changes label text |
| `getText()` | Retrieves label text |
| `setIcon()` | Sets an image icon |
| `setHorizontalAlignment()` | Sets horizontal alignment |
| `setVerticalAlignment()` | Sets vertical alignment |

Example:

```java
label.setText("Pratham");
label.setForeground(Color.BLUE);
```

## 4. JButton

`JButton` creates a clickable button that performs an action when clicked.

### Constructor

```java
JButton button = new JButton("Submit");
```

### ActionListener

An `ActionListener` handles button click events.

Syntax:

```java
button.addActionListener(e -> {
    // Action to perform
});
```

Example:

```java
button.addActionListener(e -> {
    System.out.println("Button Clicked");
});
```

### Important Methods

| Method | Purpose |
|---|---|
| `setText()` | Changes button text |
| `getText()` | Retrieves button text |
| `setEnabled()` | Enables or disables button |
| `addActionListener()` | Registers an action listener |
| `setIcon()` | Sets button icon |

## 5. JTextField

`JTextField` accepts single-line text input from the user.

### Constructor

```java
JTextField nameField = new JTextField(20);
```

The number represents the preferred column count, not a fixed pixel width.

Other constructor:

```java
JTextField nameField = new JTextField("Enter Name", 20);
```

### Important Methods

| Method | Purpose |
|---|---|
| `getText()` | Retrieves entered text |
| `setText()` | Sets field text |
| `setEditable()` | Controls whether text can be edited |
| `setColumns()` | Sets preferred column count |
| `selectAll()` | Selects all text |

Example:

```java
String name = nameField.getText();

nameField.setText("Pratham");
```

**Important:** `getText()` returns a `String`.

## 6. JPasswordField

`JPasswordField` is used to accept password input.

It behaves similarly to `JTextField`, but masks the entered characters.

### Constructor

```java
JPasswordField passwordField = new JPasswordField(20);
```

### Important Methods

| Method | Purpose |
|---|---|
| `getPassword()` | Retrieves password as a character array |
| `setText()` | Sets password text |
| `setEchoChar()` | Changes masking character |
| `setEditable()` | Controls editing |

Example:

```java
char[] password = passwordField.getPassword();
```

**Important:** Prefer `getPassword()` over `getText()` for retrieving passwords because it returns a `char[]` instead of an immutable `String`.

## 7. JTextArea

`JTextArea` accepts and displays multiple lines of text.

It is useful for feedback forms, descriptions, and comments.

### Constructor

```java
JTextArea feedback = new JTextArea(5, 30);
```

The arguments represent rows and columns.

### Important Methods

| Method | Purpose |
|---|---|
| `getText()` | Retrieves entered text |
| `setText()` | Sets text |
| `append()` | Adds text at the end |
| `setLineWrap()` | Enables automatic line wrapping |
| `setWrapStyleWord()` | Wraps at word boundaries |
| `setEditable()` | Controls editing |

Example:

```java
feedback.setLineWrap(true);
feedback.setWrapStyleWord(true);
```

### JScrollPane

A `JTextArea` does not automatically provide scrollbars.

To add scrollbars:

```java
JScrollPane scrollPane = new JScrollPane(feedback);
```

Add the scroll pane to the frame instead of directly adding the text area.

## 8. JCheckBox

`JCheckBox` allows users to select multiple independent options.

Example: Selecting multiple subjects.

### Constructor

```java
JCheckBox java = new JCheckBox("Java");

JCheckBox cpp = new JCheckBox("C++");

JCheckBox dbms = new JCheckBox("DBMS");
```

### Important Methods

| Method | Purpose |
|---|---|
| `isSelected()` | Checks whether selected |
| `setSelected()` | Selects or deselects |
| `getText()` | Retrieves checkbox text |
| `setText()` | Changes checkbox text |

Example:

```java
if (java.isSelected()) {
    System.out.println("Java Selected");
}
```

**Important:** Multiple checkboxes can be selected simultaneously.

## 9. JRadioButton and ButtonGroup

`JRadioButton` provides selectable options, commonly used when the user must choose one option.

However, multiple radio buttons are not mutually exclusive by default.

To allow only one selection, use `ButtonGroup`.

### Constructors

```java
JRadioButton male = new JRadioButton("Male");

JRadioButton female = new JRadioButton("Female");
```

### ButtonGroup

```java
ButtonGroup group = new ButtonGroup();

group.add(male);
group.add(female);
```

### Important Methods

| Method | Purpose |
|---|---|
| `isSelected()` | Checks selection |
| `setSelected()` | Changes selection |
| `add()` | Adds radio button to group |
| `clearSelection()` | Clears current selection |

**Important:** `ButtonGroup` controls selection but is not a visible GUI component. The radio buttons must separately be added to the container.

## 10. JComboBox

`JComboBox` creates a dropdown menu containing predefined options.

Example: Semester selection.

### Constructor

```java
String[] semesters = {
    "First", "Second", "Third", "Fourth"
};

JComboBox<String> semesterBox = new JComboBox<>(semesters);
```

### Important Methods

| Method | Purpose |
|---|---|
| `getSelectedItem()` | Retrieves selected item |
| `setSelectedItem()` | Selects an item |
| `getSelectedIndex()` | Retrieves selected index |
| `addItem()` | Adds a new option |
| `removeItem()` | Removes an option |
| `removeAllItems()` | Removes all options |

Example:

```java
String semester = (String) semesterBox.getSelectedItem();
```

## 11. JList

`JList` displays a list of items that users can select.

### Constructor

```java
String[] courses = {
    "Java", "Python", "C++", "Database"
};

JList<String> courseList = new JList<>(courses);
```

### Important Methods

| Method | Purpose |
|---|---|
| `getSelectedValue()` | Retrieves selected item |
| `getSelectedValuesList()` | Retrieves all selected items |
| `setSelectionMode()` | Controls selection behavior |
| `setSelectedIndex()` | Selects an item by index |
| `clearSelection()` | Clears selection |

### Selection Modes

```java
ListSelectionModel.SINGLE_SELECTION;

ListSelectionModel.SINGLE_INTERVAL_SELECTION;

ListSelectionModel.MULTIPLE_INTERVAL_SELECTION;
```

Example:

```java
courseList.setSelectionMode(
    ListSelectionModel.MULTIPLE_INTERVAL_SELECTION
);
```

### JScrollPane with JList

```java
JScrollPane scrollPane = new JScrollPane(courseList);
```

A scroll pane is useful when the list contains many items.

## 12. JTable

`JTable` displays structured data in rows and columns.

It is commonly used for student records, employee records, and database results.

### Constructor

```java
String[] columns = {"ID", "Name", "Age"};

Object[][] data = {
    {1, "Ram", 20},
    {2, "Hari", 21},
    {3, "Sita", 19}
};

JTable table = new JTable(data, columns);
```

### Important Methods

| Method | Purpose |
|---|---|
| `getValueAt(row, column)` | Retrieves cell value |
| `setValueAt(value, row, column)` | Updates cell value |
| `getRowCount()` | Retrieves number of rows |
| `getColumnCount()` | Retrieves number of columns |
| `getSelectedRow()` | Retrieves selected row index |
| `getColumnName()` | Retrieves column name |

### JScrollPane with JTable

```java
JScrollPane scrollPane = new JScrollPane(table);
```

**Important:** `JTable` is commonly placed inside a `JScrollPane` to support scrolling and display column headers properly.

## 13. JSlider

`JSlider` allows users to select a numerical value by moving a slider.

### Constructor

```java
JSlider slider = new JSlider(0, 100, 50);
```

Arguments:

1. Minimum value: `0`
2. Maximum value: `100`
3. Initial value: `50`

### Important Methods

| Method | Purpose |
|---|---|
| `getValue()` | Retrieves current value |
| `setValue()` | Changes current value |
| `setMinimum()` | Sets minimum value |
| `setMaximum()` | Sets maximum value |
| `setMajorTickSpacing()` | Sets major tick intervals |
| `setMinorTickSpacing()` | Sets minor tick intervals |
| `setPaintTicks()` | Displays tick marks |
| `setPaintLabels()` | Displays tick labels |

Example:

```java
slider.setMajorTickSpacing(20);
slider.setMinorTickSpacing(5);

slider.setPaintTicks(true);
slider.setPaintLabels(true);
```

### ChangeListener

A `ChangeListener` detects changes in the slider value.

```java
slider.addChangeListener(e -> {
    int value = slider.getValue();
    System.out.println(value);
});
```

## 14. JOptionPane

`JOptionPane` provides ready-made dialog boxes for displaying messages, receiving confirmation, and collecting input.

### Common Dialog Types

**1. Message Dialog**

Displays a message.

```java
JOptionPane.showMessageDialog(
    null,
    "Operation Successful"
);
```

**2. Input Dialog**

Accepts input from the user.

```java
String name = JOptionPane.showInputDialog(
    "Enter your name:"
);
```

**3. Confirm Dialog**

Asks the user to confirm an operation.

```java
int choice = JOptionPane.showConfirmDialog(
    null,
    "Are you sure?"
);
```

**4. Option Dialog**

Displays custom options.

```java
String[] options = {"Yes", "No", "Cancel"};

int choice = JOptionPane.showOptionDialog(
    null,
    "Choose an option",
    "Confirmation",
    JOptionPane.DEFAULT_OPTION,
    JOptionPane.QUESTION_MESSAGE,
    null,
    options,
    options[0]
);
```

### Message Types

| Constant | Purpose |
|---|---|
| `JOptionPane.INFORMATION_MESSAGE` | Information message |
| `JOptionPane.WARNING_MESSAGE` | Warning message |
| `JOptionPane.ERROR_MESSAGE` | Error message |
| `JOptionPane.QUESTION_MESSAGE` | Question message |
| `JOptionPane.PLAIN_MESSAGE` | Plain message |

### Confirm Dialog Return Values

| Constant | Meaning |
|---|---|
| `JOptionPane.YES_OPTION` | Yes selected |
| `JOptionPane.NO_OPTION` | No selected |
| `JOptionPane.CANCEL_OPTION` | Cancel selected |
| `JOptionPane.CLOSED_OPTION` | Dialog closed |

## 15. Event Handling Essentials

Swing components become interactive through event listeners.

Common listeners:

| Listener | Purpose |
|---|---|
| `ActionListener` | Button clicks and action events |
| `ItemListener` | Checkbox and combo box selection changes |
| `ChangeListener` | Slider value changes |
| `ListSelectionListener` | JList selection changes |
| `MouseListener` | Mouse events |
| `KeyListener` | Keyboard events |

### Common Event Syntax

```java
button.addActionListener(e -> {
    // Handle button click
});
```

```java
checkbox.addItemListener(e -> {
    // Handle selection change
});
```

```java
slider.addChangeListener(e -> {
    // Handle slider change
});
```

## 16. Common Imports

```java
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;
```

These imports provide Swing components, borders, layouts, colors, event listeners, and related classes.

## 17. Important Practical Points

- Use `JLabel` to display information.
- Use `JButton` to trigger actions.
- Use `JTextField` for single-line input.
- Use `JPasswordField` for password input.
- Use `JTextArea` for multiline input.
- Use `JCheckBox` when multiple options can be selected.
- Use `JRadioButton` with `ButtonGroup` for mutually exclusive choices.
- Use `JComboBox` for dropdown selections.
- Use `JList` for displaying selectable lists.
- Use `JTable` for tabular information.
- Use `JSlider` for numerical selection.
- Use `JOptionPane` for standard dialogs.
- Use `JScrollPane` when components need scrolling.
- Use `getText()` to retrieve text and `setText()` to update it.
- Use event listeners to respond to user interactions.
- Prefer creating and updating Swing components on the Event Dispatch Thread.
