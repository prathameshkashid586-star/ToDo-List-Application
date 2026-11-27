# To-Do List Application (Java Swing)

A desktop **To-Do List Application** built with **Java** and **Java Swing** for an S.Y. B.Tech Object-Oriented Programming (OOP) mini project. It provides a dashboard-style GUI with local file persistence so tasks are saved across restarts.

## Features (5 Modules)

1. **Task Management**
   - Add new tasks with a title and description.
   - Edit existing tasks (double-click a row or use the **Edit Task** button).
   - Delete tasks with a confirmation prompt.
   - Input validation for empty titles and invalid dates.

2. **Task Status**
   - Mark tasks as **Completed** or **Pending** using the action buttons or the Edit dialog.
   - Clear status display in the task table and filtered views.

3. **Task Priority**
   - Assign **High**, **Medium**, or **Low** priority to each task.
   - Color-coded priority display in the table.

4. **Due Date Management**
   - Set a due date for each task in `YYYY-MM-DD` format.
   - View **Upcoming Tasks** and **Overdue Tasks** from the left navigation panel.

5. **Dashboard**
   - Live summary cards displaying **Total Tasks**, **Completed**, **Pending**, and **Overdue** counts.
   - Clicking any summary card switches directly to that filtered view.

## OOP Concepts Demonstrated

- **Classes & Objects**: Separate domain, manager, storage, and GUI classes (`BaseItem`, `Task`, `TaskManager`, `FileHandler`, `TaskDialog`, `TodoAppFrame`, `Main`).
- **Encapsulation**: Private fields with public getter and setter methods in `BaseItem` and `Task`.
- **Inheritance**: `Task` extends `BaseItem`; `TodoAppFrame` extends `JFrame`; `TaskDialog` extends `JDialog`.
- **Constructors**: Default and parameterized constructors in `BaseItem` and `Task` using `super(...)`.
- **Polymorphism**: Method overriding (`@Override`) for `getSummary()`, `toString()`, `isCellEditable()`, and custom Swing table cell rendering (`TaskTableCellRenderer`).

## Project Structure

```text
GUI-oop/
├── src/
│   └── todoapp/
│       ├── BaseItem.java       # Parent class with id, title, and description
│       ├── Task.java           # Task model extending BaseItem
│       ├── TaskManager.java    # CRUD operations, filtering, and dashboard counts
│       ├── FileHandler.java    # Reads and writes tasks to tasks.txt
│       ├── TaskDialog.java     # Add/Edit task modal dialog with validation
│       ├── TodoAppFrame.java   # Main Swing dashboard GUI
│       └── Main.java           # Application entry point
├── bin/                        # Compiled .class files
└── README.md
```

## Prerequisites

- Java Development Kit (JDK) 8 or higher (tested with OpenJDK 25).

## How to Compile and Run

Open a terminal in the project root directory (`GUI-oop`):

```powershell
# Compile all source files into bin/
javac -d bin src\todoapp\*.java

# Run the application
java -cp bin todoapp.Main
```

## Data Storage

Tasks are stored locally in `tasks.txt` in the working directory using a simple pipe-delimited format (`id|title|description|priority|status|dueDate`), preserving tasks when the application is closed and reopened.

