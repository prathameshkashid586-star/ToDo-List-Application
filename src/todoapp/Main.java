package todoapp;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point for the To-Do List Application.
 * Initializes FileHandler, TaskManager, and launches the Swing GUI.
 */
public class Main {
    private static final String DATA_FILE = "tasks.txt";

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {
            // Fall back to default Look and Feel if unavailable
        }

        SwingUtilities.invokeLater(() -> {
            FileHandler fileHandler = new FileHandler(DATA_FILE);
            TaskManager taskManager = new TaskManager(fileHandler);
            TodoAppFrame frame = new TodoAppFrame(taskManager);
            frame.setVisible(true);
        });
    }
}

