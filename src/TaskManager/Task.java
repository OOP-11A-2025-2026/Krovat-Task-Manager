package TaskManager;

import java.util.ArrayList;

public class Task {
    private static int nextId = 1;  // static ID generator

    private final int id;
    private String title;
    private String description;
    private TaskStatus status;
    private ArrayList<TaskCategory> categories = new ArrayList<>();
    private TeamMember headOfTask;

    public Task(String title, String description, TeamMember headOfTask) {
        this.id = nextId;
        nextId++;

        validateString("title", title);
        this.title = title;

        validateString("description", description);
        this.description = description;

        this.status = TaskStatus.TO_DO;  // default

        if(headOfTask == null) throw new NullPointerException("headOfTask is null");
        this.headOfTask = headOfTask;

        categories.add(TaskCategory.NONE);
    }

    public Task(String title, String description, TeamMember headOfTask, TaskCategory... categories) {
        this.id = nextId;
        nextId++;

        validateString("title", title);
        this.title = title;

        validateString("description", description);
        this.description = description;

        this.status = TaskStatus.TO_DO;  // default

        if(headOfTask == null) throw new NullPointerException("headOfTask is null");
        this.headOfTask = headOfTask;

//        this.categories.addAll(Arrays.asList(categories));
        for(TaskCategory category : categories) {
            if(category == null) throw new NullPointerException("category is null");
            this.categories.add(category);
        }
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
        if(newStatus == null) throw new NullPointerException("newStatus is null");
        this.status = newStatus;
    }

    public void complete() {
        this.status = TaskStatus.DONE;
    }

    public TeamMember getHeadOfTask() { return headOfTask; }

    public void setHeadOfTask(TeamMember headOfTask) {
        if(headOfTask == null) throw new NullPointerException("headOfTask is null");
        this.headOfTask = headOfTask;
    }

    // Returns a copy, that if modified does not change the original
    public ArrayList<TaskCategory> getCategories() {
        return new ArrayList<TaskCategory>(categories);
    }

    public void setCategories(ArrayList<TaskCategory> categories) {
        for(TaskCategory category : categories) {
            if(category == null) throw new NullPointerException("category is null");
            this.categories.add(category);
        }
    }

    @Override
    public String toString() {
        return "Task #" + id + " [" + title + "] - " + status + " - " + headOfTask.getName();
    }

    private void validateString(String field, String input) {
        if(input == null || input.isEmpty()) {
            throw new IllegalArgumentException(field + " is null or empty");
        }
    }
}
