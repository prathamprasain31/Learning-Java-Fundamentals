# Java AWT – Components

## 1. Introduction

AWT components are GUI elements used to create interactive desktop applications in Java.

They allow users to enter information, select options, and interact with an application.

## 2. Label

A Label is used to display non-editable text.

### Syntax

```java
Label l = new Label("Enter Your Name:");
```

### Important Methods

- setText()
- getText()
- setAlignment()

## 3. Button

A Button is used to perform an action when clicked.

### Syntax

```java
Button b = new Button("Submit");
```

### Important Methods

- setLabel()
- getLabel()
- setEnabled()

## 4. TextField

A TextField is used to accept single-line text input.

### Syntax

```java
TextField tf = new TextField(20);
```

### Important Methods

- getText()
- setText()
- setEditable()

## 5. TextArea

A TextArea is used to accept or display multiple lines of text.

### Syntax

```java
TextArea ta = new TextArea(5, 30);
```

### Important Methods

- getText()
- setText()
- append()

## 6. Checkbox

A Checkbox allows users to select or deselect an option. Multiple checkboxes can be selected simultaneously.

### Syntax

```java
Checkbox c = new Checkbox("Java");
```

### Important Methods

- getState()
- setState()
- getLabel()

## 7. CheckboxGroup

CheckboxGroup groups checkboxes so that only one option can be selected at a time.

### Syntax

```java
CheckboxGroup cg = new CheckboxGroup();

Checkbox male = new Checkbox("Male", cg, false);
Checkbox female = new Checkbox("Female", cg, false);
```

### Important Methods

- getSelectedCheckbox()
- setSelectedCheckbox()

## 8. Choice

Choice creates a dropdown menu containing selectable items.

### Syntax

```java
Choice ch = new Choice();
ch.add("First Semester");
ch.add("Second Semester");
```

### Important Methods

- add()
- getSelectedItem()
- getSelectedIndex()
- select()

## 9. List

List displays multiple items and allows users to select one or multiple items.

### Syntax

```java
List list = new List(5, true);
list.add("Java");
list.add("Python");
```

### Important Methods

- add()
- getSelectedItem()
- getSelectedItems()
- getSelectedIndex()
- select()

## 10. Scrollbar

Scrollbar allows users to select a value by moving a sliding control.

### Syntax

```java
Scrollbar sb = new Scrollbar(
    Scrollbar.HORIZONTAL, 50, 10, 0, 110
);
```

### Important Methods

- getValue()
- setValue()
- setMinimum()
- setMaximum()

## 11. Panel

Panel is a container used to group related components inside another container.

### Syntax

```java
Panel p = new Panel();
p.add(new Button("Submit"));
```

### Important Methods

- add()
- setLayout()
- setBackground()

## 12. Summary

|   Component    |          Purpose                |
|----------------|---------------------------------|
| Label          |             Displays text       |
| Button         | Performs an action              |
| TextField      | Single-line input               |
| TextArea       | Multiple-line input             |
| Checkbox       | Multiple selections             |
| CheckboxGroup  | Single selection                |
| Choice         | Dropdown selection              |
| List           | Displays selectable items       |
| Scrollbar      | Selects values                  |
| Panel          | Groups components               |