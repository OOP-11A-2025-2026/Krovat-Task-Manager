import java.util.ArrayList;

public class Task {
    private static int nextId = 1;  // static ID generator

    private final int id;
    private String title;
    private String description;
    private TaskStatus status;
    private ArrayList<TaskCategory> categories = new ArrayList<>();
    private TeamMember task_manager;

    public Task(String title, String description) {
        this.id = nextId;
        nextId++;

        validateString("title", title);
        this.title = title;

        validateString("description", description);
        this.description = description;

        // How do you validate enums???
        this.status = TaskStatus.TO_DO;  // default
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        validateString("title", title);
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        validateString("description", description);
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void changeStatus(TaskStatus newStatus) {
        // How do you validate enum
        this.status = newStatus;
    }

    public void update(int id, String title, String description) {
        if(this == null) throw new TaskException("Task doesn't exist!");
        if(this.getId() == id) {
            if(this.title.equals(title) && this.description.equals(description))
                return;
            this.title = title;
            this.description = description;
        }
    }

    public Task delete(int id) {
        if(this == null) throw new TaskException("Task doesn't exist!");
        if(this.id == id) {
            this.setTitle(null);
            this.setDescription(null);
        }
        return null;
    }

    public Task delete(String title) {
        if(this == null) throw new TaskException("Task doesn't exist!");
        if(this.title.equals(title)) {
            this.setTitle(null);
            this.setDescription(null);
        }
        return null;
    }

    public void complete() {
        this.status = TaskStatus.DONE;
    }

    @Override
    public String toString() {
        return "Task #" + id + " [" + title + "] - " + status;
    }

    private void validateString(String message, String input) {
        if(input == null || input.isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }
}
