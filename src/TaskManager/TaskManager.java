package TaskManager;

import java.util.ArrayList;

public class TaskManager {
     ArrayList<Task> tasks;


    public Task create(String title, String description, TeamMember headOfTask) {
        Task task = new Task(title, description, headOfTask);
        tasks.add(task);
        return task;
    }

    public Task read(int id) {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        return null;
    }




    public void update(int id, String title, String description) {
        validateString("title", title);
        validateString("description", description);
        for (Task task : tasks) {
            if (task.getId() == id) {
                if (task.getTitle().equals(title) && task.getDescription().equals(description)) return;
                task.setTitle(title);
                task.setDescription(description);
                return;
            }
        }
    }

    public void delete(int id) {
        tasks.removeIf(task -> task.getId() == id);
    }

    public void delete(String title) {
        tasks.removeIf(task -> task.getTitle().equals(title));
    }

    private void validateString(String field, String input) {
        if(input == null || input.isEmpty()) {
            throw new IllegalArgumentException(field + " is null or empty");
        }
    }
}
