# Java AWT – Basics

## 1. Introduction to AWT

AWT (Abstract Window Toolkit) is a part of Java used to develop Graphical User Interface (GUI) applications.

It provides classes and components such as Frame, Button, Label, TextField, Checkbox, and others to create desktop applications.

AWT is platform-dependent in appearance because it uses native operating system components.

## 2. Features of AWT

- Provides GUI components.
- Supports event handling.
- Uses native operating system resources.
- Supports layouts for arranging components.
- Provides containers such as Frame and Panel.
- Supports graphics and colors.

## 3. AWT Class Hierarchy

  ![AWT-Hierarchy](images/image.png)

- Component: Base class for most visual AWT components.
- Container: A component that can contain other components.
- Window: A top-level window without a title bar or border by default.
- Frame: A top-level window with a title bar and border.
- Panel: A container used to group components.

## 4. Important AWT Packages

```java
import java.awt.*;
import java.awt.event.*;
```

- java.awt: Provides GUI components, containers, layouts, and graphics.
- java.awt.event: Provides event handling classes and interfaces.

## 5. Creating a Frame

A Frame is a top-level window used to display GUI components.

### Syntax

```java
Frame f = new Frame("My Application");
f.setSize(400, 300);
f.setVisible(true);
```

### Important Methods

| Method | Description |
|---|---|
| setTitle() | Sets window title |
| setSize() | Sets window dimensions |
| setVisible() | Displays or hides window |
| setLayout() | Sets layout manager |
| add() | Adds components |
| setBackground() | Sets background color |
| dispose() | Closes and releases the window |

## 6. Layout Managers

Layout managers arrange components inside containers.

- FlowLayout
- BorderLayout
- GridLayout
- CardLayout
- GridBagLayout

## 7. Event Handling

Event handling is the mechanism of responding to user actions such as button clicks, mouse movements, and keyboard inputs.

Important concepts:

- Event Source
- Event Object
- Event Listener
- Event Handler

## 8. Window Closing Event

AWT windows can be closed using WindowListener or WindowAdapter.

Example:

```java
addWindowListener(new WindowAdapter() {
    public void windowClosing(WindowEvent e) {
        dispose();
    }
});
```

## 9. Advantages of AWT

- Simple to learn and implement.
- Provides basic GUI components.
- Supports event handling.
- Integrated into Java.

## 10. Limitations of AWT

- Limited number of GUI components compared to Swing.
- Platform-dependent appearance.
- Uses heavyweight components.
- Less flexible for complex GUI applications.