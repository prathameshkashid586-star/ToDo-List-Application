package todoapp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles saving tasks to and loading tasks from a local text file (tasks.txt).
 * Uses simple pipe-separated values with basic character escaping so tasks
 * persist across application restarts.
 */
public class FileHandler {
    private final String filePath;

    public FileHandler(String filePath) {
        this.filePath = filePath;
    }

    public void saveTasks(List<Task> tasks) throws IOException {
        File file = new File(filePath);
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Task task : tasks) {
                String line = task.getId() + "|"
                        + escape(task.getTitle()) + "|"
                        + escape(task.getDescription()) + "|"
                        + escape(task.getPriority()) + "|"
                        + escape(task.getStatus()) + "|"
                        + task.getDueDate().toString();
                writer.write(line);
                writer.newLine();
            }
        }
    }

    public List<Task> loadTasks() throws IOException {
        List<Task> tasks = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return tasks;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = splitLine(line);
                if (parts.length == 6) {
                    int id = Integer.parseInt(parts[0]);
                    String title = unescape(parts[1]);
                    String description = unescape(parts[2]);
                    String priority = unescape(parts[3]);
                    String status = unescape(parts[4]);
                    LocalDate dueDate = LocalDate.parse(parts[5]);
                    tasks.add(new Task(id, title, description, priority, status, dueDate));
                }
            }
        }
        return tasks;
    }

    private String escape(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("\\", "\\\\")
                   .replace("|", "\\p")
                   .replace("\n", "\\n")
                   .replace("\r", "");
    }

    private String unescape(String text) {
        if (text == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '\\' && i + 1 < text.length()) {
                char next = text.charAt(i + 1);
                if (next == '\\') {
                    sb.append('\\');
                    i++;
                } else if (next == 'p') {
                    sb.append('|');
                    i++;
                } else if (next == 'n') {
                    sb.append('\n');
                    i++;
                } else {
                    sb.append(c);
                }
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private String[] splitLine(String line) {
        return line.split("\\|", -1);
    }
}

