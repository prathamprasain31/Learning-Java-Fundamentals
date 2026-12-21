# 04 - Swing Basics

## 1. Introduction to Java Swing

**Swing** is a Java GUI (Graphical User Interface) toolkit used to develop desktop applications with graphical components such as windows, buttons, labels, text fields, tables, and menus.

Swing is part of Java's **JFC (Java Foundation Classes)** and is built on top of AWT.

### Why Swing?

- Provides platform-independent GUI components.
- Offers a richer set of components than AWT.
- Supports customizable look and feel.
- Provides lightweight components (most Swing components do not depend on native OS GUI components).
- Supports event-driven programming.

### Swing vs AWT

| Feature | AWT | Swing |
|---|---|---|
| Package | `java.awt` | `javax.swing` |
| Components | Heavyweight | Mostly lightweight |
| Appearance | Native OS appearance | Pluggable Look and Feel |
| Components | Limited | Rich collection |
| Customization | Limited | Highly customizable |
| Examples | `Frame`, `Button` | `JFrame`, `JButton` |

**Important:** Swing uses AWT internally for basic window management, graphics, and event handling.

---

## 2. Swing Architecture

Swing follows a modified **MVC (Model-View-Controller)** architecture.

The three main parts are:

1. **Model:** Stores the data and state of a component.
2. **View:** Represents how the component appears on the screen.
3. **Controller:** Handles user interactions and updates the component's state.

Swing uses a modified MVC architecture called a *separable model architecture*, where the view and controller responsibilities are often combined in the UI delegate.

### Swing Component Hierarchy

Most Swing components inherit from `JComponent`.

```text
Object
  |
Component (AWT)
  |
Container
  |
JComponent
  |
  |-- JPanel
  |-- JLabel
  |-- JButton
  |-- JTextField
  |-- JCheckBox
  |-- JTable
```

**Important:** `JFrame` is not a subclass of `JComponent`. It extends AWT's `Frame` class and acts as a top-level container.

---

## 3. Important Swing Components

| Component | Purpose |
|---|---|
| `JFrame` | Main application window |
| `JPanel` | Container used to group components |
| `JLabel` | Displays text or images |
| `JButton` | Creates a clickable button |
| `JTextField` | Accepts single-line text |
| `JTextArea` | Accepts multiple lines of text |
| `JCheckBox` | Provides multiple independent selections |
| `JRadioButton` | Provides selectable options |
| `JComboBox` | Creates a dropdown list |
| `JTable` | Displays tabular data |

### JFrame vs JPanel

- `JFrame` represents the main application window.
- `JPanel` represents a section or area inside a window.
- A `JFrame` can contain multiple `JPanel` objects.
- A `JPanel` can contain other Swing components.

---

## 4. Understanding JFrame

`JFrame` is a top-level Swing container used to create desktop application windows.

### Creating a JFrame

```java
JFrame frame = new JFrame();
```

### Important JFrame Methods

| Method | Purpose |
|---|---|
| `setTitle("Title")` | Sets the window title |
| `setSize(width, height)` | Sets window dimensions |
| `setLocation(x, y)` | Sets window position |
| `setLocationRelativeTo(null)` | Centers the window on the screen |
| `setVisible(true)` | Displays the window |
| `setResizable(false)` | Prevents resizing |
| `setDefaultCloseOperation()` | Defines closing behavior |
| `add(component)` | Adds a component to the frame |
| `setLayout()` | Sets the layout manager |
| `pack()` | Sizes the frame according to preferred component sizes |

### Default Close Operation

Swing provides different closing behaviors:

| Constant | Description |
|---|---|
| `JFrame.EXIT_ON_CLOSE` | Terminates the application |
| `JFrame.DISPOSE_ON_CLOSE` | Closes and disposes of the current window |
| `JFrame.HIDE_ON_CLOSE` | Hides the window |
| `JFrame.DO_NOTHING_ON_CLOSE` | Does nothing when the close button is clicked |

Example syntax:

```java
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
```

### Window Positioning

The `setLocation(x, y)` method specifies the position of a window.

- `x`: Horizontal position.
- `y`: Vertical position.

To center a window:

```java
frame.setLocationRelativeTo(null);
```

---

## 5. Understanding JPanel

`JPanel` is a general-purpose container used to organize and group components inside a Swing window.

### Creating a JPanel

```java
JPanel panel = new JPanel();
```

### Important JPanel Features

- Groups multiple GUI components.
- Can contain buttons, labels, text fields, and other panels.
- Supports different layout managers.
- Can be added to a `JFrame`.
- Supports background color customization.

### Important JPanel Methods

| Method | Purpose |
|---|---|
| `add(component)` | Adds a component |
| `setBackground(color)` | Changes background color |
| `setLayout(manager)` | Sets the layout manager |
| `setPreferredSize()` | Specifies preferred dimensions |
| `setBorder()` | Sets a border around the panel |

### Multiple Panels in a JFrame

A single `JFrame` can contain multiple panels.

For example:

- Header panel: Application title.
- Main panel: Main content.
- Footer panel: Additional information.

This approach makes GUI applications easier to organize and maintain.

---

## 6. JFrame and AWT Frame Comparison

AWT and Swing both provide classes for creating application windows.

### AWT Frame

```java
Frame frame = new Frame("AWT Window");
```

Required import:

```java
import java.awt.*;
```

### Swing JFrame

```java
JFrame frame = new JFrame("Swing Window");
```

Required import:

```java
import javax.swing.*;
```

### Key Differences

| Feature | Frame | JFrame |
|---|---|---|
| Library | AWT | Swing |
| Type | Heavyweight | Top-level Swing container |
| UI | Native OS components | Swing UI |
| Customization | Limited | More flexible |
| Components | AWT components | Swing components |

Both can create application windows, but Swing provides more advanced GUI functionality.

---

## 7. SwingUtilities and Event Dispatch Thread (EDT)

Swing is not generally thread-safe. Most Swing component creation and modification should happen on the **Event Dispatch Thread (EDT)**.

The EDT is responsible for:

- Processing GUI events.
- Handling button clicks and other user interactions.
- Updating Swing components.
- Painting and refreshing the interface.

### What is SwingUtilities?

`SwingUtilities` is a utility class that provides methods for working with Swing applications.

One of its most important methods is:

```java
SwingUtilities.invokeLater();
```

### Understanding invokeLater()

`invokeLater()` schedules a task to execute on the Event Dispatch Thread.

Syntax:

```java
SwingUtilities.invokeLater(() -> {
    // Swing GUI creation code
});
```

### Why use invokeLater()?

- Ensures GUI creation happens on the EDT.
- Helps prevent thread-related GUI problems.
- Keeps Swing operations on the correct thread.
- Follows standard Swing application development practices.

### What is a Lambda Expression?

The syntax `() -> { }` represents a Java lambda expression.

It provides a concise way to implement a functional interface.

In this example, it passes a task to `invokeLater()` for execution on the EDT.

### invokeLater() vs invokeAndWait()

| Method | Description |
|---|---|
| `invokeLater()` | Schedules a task and returns immediately |
| `invokeAndWait()` | Schedules a task and waits until it finishes |

**Important:** Do not call `invokeAndWait()` from the EDT itself because it can cause a deadlock.

---

## 8. Essential Imports

Common imports used while learning Swing:

```java
import javax.swing.*;
import java.awt.*;
```

| Import | Purpose |
|---|---|
| `javax.swing.*` | Provides Swing classes |
| `java.awt.*` | Provides AWT classes, colors, layouts, and graphics |
| `java.awt.event.*` | Provides event-handling classes and interfaces |

---

## 9. Important Points to Remember

- Swing classes are mainly available in `javax.swing`.
- `JFrame` is a top-level container.
- `JPanel` is used to organize GUI components.
- `JFrame` extends AWT's `Frame`.
- `JComponent` is the base class for most Swing components.
- `JFrame` uses `BorderLayout` by default in its content pane.
- `JPanel` uses `FlowLayout` by default.
- `setVisible(true)` displays the window.
- `setDefaultCloseOperation()` controls closing behavior.
- `pack()` sizes the frame according to its components' preferred sizes.
- `SwingUtilities.invokeLater()` schedules GUI work on the EDT.
- Prefer layout managers over absolute positioning.
- Create and update Swing components on the EDT.
