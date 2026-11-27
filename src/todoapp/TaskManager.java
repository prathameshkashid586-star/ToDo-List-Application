package todoapp;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages all task operations: adding, editing, deleting, updating status,
 * filtering views, and computing dashboard statistics.
 */
public class TaskManager {
    private final List<Task> tasks;
    private final FileHandler fileHandler;
    private int nextId;

    public TaskManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.tasks = new ArrayList<>();
        this.nextId = 1;
        loadFromFile();
    }

    private void loadFromFile() {
        try {
            List<Task> loaded = fileHandler.loadTasks();
            tasks.clear();
            tasks.addAll(loaded);
            int maxId = 0;
            for (Task t : tasks) {
                if (t.getId() > maxId) {
                    maxId = t.getId();
                }
            }
            nextId = maxId + 1;
        } catch (IOException | RuntimeException e) {
            // Start with an empty list if the file cannot be read or is corrupted
            tasks.clear();
            nextId = 1;
        }
    }

    private void saveToFile() {
        try {
            fileHandler.saveTasks(tasks);
        } catch (IOException e) {
            System.err.println("Failed to save tasks: " + e.getMessage());
        }
    }

    public Task addTask(String title, String description, String priority, LocalDate dueDate) {
        Task task = new Task(nextId++, title, description, priority, Task.STATUS_PENDING, dueDate);
        tasks.add(task);
        saveToFile();
        return task;
    }

    public boolean updateTask(int id, String title, String description, String priority, String status, LocalDate dueDate) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);
        task.setStatus(status);
        task.setDueDate(dueDate);
        saveToFile();
        return true;
    }

    public boolean deleteTask(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        tasks.remove(task);
        saveToFile();
        return true;
    }

    public boolean updateTaskStatus(int id, String newStatus) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        task.setStatus(newStatus);
        saveToFile();
        return true;
    }

    public boolean toggleTaskStatus(int id) {
        Task task = findTaskById(id);
        if (task == null) {
            return false;
        }
        if (task.isCompleted()) {
            task.setStatus(Task.STATUS_PENDING);
        } else {
            task.setStatus(Task.STATUS_COMPLETED);
        }
        saveToFile();
        return true;
    }

    public Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public List<Task> getPendingTasks() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (!task.isCompleted()) {
                result.add(task);
            }
        }
        return result;
    }

    public List<Task> getCompletedTasks() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.isCompleted()) {
                result.add(task);
            }
        }
        return result;
    }

    public List<Task> getUpcomingTasks() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.isUpcoming()) {
                result.add(task);
            }
        }
        return result;
    }

    public List<Task> getOverdueTasks() {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            if (task.isOverdue()) {
                result.add(task);
            }
        }
        return result;
    }

    public int getTotalCount() {
        return tasks.size();
    }

    public int getCompletedCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getPendingCount() {
        int count = 0;
        for (Task task : tasks) {
            if (!task.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getOverdueCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isOverdue()) {
                count++;
            }
        }
        return count;
    }
}

