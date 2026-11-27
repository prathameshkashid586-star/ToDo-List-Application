package todoapp;

/**
 * Base class representing a general item with an ID, title, and description.
 * Demonstrates Encapsulation (private fields with getters/setters) and
 * serves as the parent class for Task (Inheritance).
 */
public class BaseItem {
    private int id;
    private String title;
    private String description;

    public BaseItem() {
        this.id = 0;
        this.title = "";
        this.description = "";
    }

    public BaseItem(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSummary() {
        return "#" + id + " - " + title;
    }
}
