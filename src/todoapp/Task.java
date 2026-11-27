package todoapp;

import java.time.LocalDate;

/**
 * Represents a To-Do Task.
 * Inherits id, title, and description from BaseItem and adds priority,
 * status, and dueDate.
 */
public class Task extends BaseItem {
    public static final String STATUS_PENDING = "Pending";
    public static final String STATUS_COMPLETED = "Completed";

    public static final String PRIORITY_HIGH = "High";
    public static final String PRIORITY_MEDIUM = "Medium";
    public static final String PRIORITY_LOW = "Low";

    private String priority;
    private String status;
    private LocalDate dueDate;

    public Task() {
        super();
        this.priority = PRIORITY_MEDIUM;
        this.status = STATUS_PENDING;
        this.dueDate = LocalDate.now();
    }

    public Task(int id, String title, String description, String priority, String status, LocalDate dueDate) {
        super(id, title, description);
        this.priority = priority;
        this.status = status;
        this.dueDate = dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return STATUS_COMPLETED.equalsIgnoreCase(status);
    }

    public boolean isOverdue() {
        if (isCompleted() || dueDate == null) {
            return false;
        }
        return dueDate.isBefore(LocalDate.now());
    }

    public boolean isUpcoming() {
        if (isCompleted() || dueDate == null) {
            return false;
        }
        return !dueDate.isBefore(LocalDate.now());
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " [" + priority + ", " + status + ", Due: " + dueDate + "]";
    }

    @Override
    public String toString() {
        return getSummary();
    }
}

