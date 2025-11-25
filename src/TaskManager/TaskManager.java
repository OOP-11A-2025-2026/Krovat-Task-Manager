package TaskManager;

import java.util.ArrayList;
import java.util.Objects;

public class TaskManager {
    private ArrayList<Task> tasks = new ArrayList<Task>();


    public Task create(String title, String description, TeamMember headOfTask) {
        Task task = new Task(title, description, headOfTask);
        tasks.add(task);
        return task;
    }

    public Task create(String title, String description, TeamMember headOfTask, TaskCategory... categories) {
        Task task = new Task(title, description, headOfTask, categories);
        tasks.add(task);
        return task;
    }

    public Task read(int id) throws TaskNotFound {
        for (Task t : tasks) {
            if (t.getId() == id) return t;
        }
        throw new TaskNotFound("id does not match any task");
    }




    public void update(int id, String title, String description) throws TaskNotFound {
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
        throw new TaskNotFound("id does not match any task");
    }

    public void delete(int id) throws TaskNotFound {
//        tasks.removeIf(task -> task.getId() == id);
        for (Task task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                return;
            }
        }
        throw new TaskNotFound("id does not match any task");
    }

    public void delete(String title) throws TaskNotFound {
//        tasks.removeIf(task -> task.getTitle().equals(title));
        for (Task task : tasks) {
            if (Objects.equals(task.getTitle(), title)) {
                tasks.remove(task);
                return;
            }
        }
        throw new TaskNotFound("title does not match any task");
    }


    public ArrayList<Task> getTasks() {
        return new ArrayList<Task>(tasks);
    }

    private void validateString(String field, String input) {
        if(input == null || input.isEmpty()) {
            throw new IllegalArgumentException(field + " is null or empty");
        }
    }
}
