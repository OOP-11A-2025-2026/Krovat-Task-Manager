package TaskManager;

import java.util.List;
import java.util.stream.Collectors;

public class TaskFilter {

    public static List<Task> filter(
            List<Task> tasks,
            TaskStatus status,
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
                .filter(task -> manager == null || task.getHeadOfTask()  == manager)
                .filter(task -> {
                    if (search == null) return true;
                    return task.getTitle().toLowerCase().contains(search)
                            || task.getDescription().toLowerCase().contains(search);
                })
                .collect(Collectors.toList());
    }
}
