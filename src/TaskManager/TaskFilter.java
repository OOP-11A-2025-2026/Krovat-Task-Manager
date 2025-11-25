package TaskManager;

import java.util.List;
import java.util.stream.Collectors;

public class TaskFilter {

    public static List<Task> filter(
            List<Task> tasks,
            TaskStatus status,
            TaskCategory category,
            TeamMember manager,
            String keyword
    ) {
        if (tasks == null) {
            throw new IllegalArgumentException("Task list cannot be null.");
        }

        if (keyword != null && keyword.trim().isEmpty()) {
            keyword = null;
        }

        String search = keyword == null ? null : keyword.toLowerCase();

        return tasks.stream()
                .filter(task -> status == null || task.getStatus() == status)
                .filter(task -> category == null || task.getCategories().contains(category))
                .filter(task -> manager == null || task.getHeadOfTask()  == manager)
                .filter(task -> {
                    if (search == null) return true;
                    return task.getTitle().toLowerCase().contains(search)
                            || task.getDescription().toLowerCase().contains(search);
                })
                .collect(Collectors.toList());
    }

    // Wrapper for TaskManager
    public static List<Task> filter(TaskManager tasks, TaskStatus status, TaskCategory category, TeamMember manager, String keyword) {
        return filter(tasks.getTasks(), status, category, manager, keyword);
    }
}
