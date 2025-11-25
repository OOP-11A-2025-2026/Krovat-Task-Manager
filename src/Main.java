import TaskManager.*;

import java.util.ArrayList;
import java.util.List;

import static TaskManager.TaskCategory.*;

public class Main {
    public static void main(String[] args) throws TaskNotFound {
        System.out.println("------TEAM KROVAT TASK MANAGER PROJECT DEMONSTRATION------");

        System.out.println("\nClass TeamMember:");

        System.out.println("\nTest 1 - Creating objects:");

        ArrayList<TeamMember> teamMembers = new ArrayList<TeamMember>();
        teamMembers.add(new TeamMember("Viktor", "randomemail1@gmail.com"));
        teamMembers.add(new TeamMember("Ivaneta", "randomemail2@gmail.com"));
        teamMembers.add(new TeamMember("Ignat", "randomemail3@gmail.com"));
        teamMembers.add(new TeamMember("Samuil", "randomemai4l@gmail.com"));

        for (TeamMember teamMember : teamMembers) {
            System.out.println("Team member #" + teamMember.getId() + ": " + teamMember.getName()
                    + " - " + teamMember.getEmail());
        }

        System.out.println("\nTest 2 - Creating an object with invalid value");

        TeamMember impostor;
        try {
            impostor = new TeamMember("", "randomemail5@gmail.com");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTest 3 - Setting an invalid value:");

        try {
            teamMembers.get(1).setEmail("");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nClass Task:");

        System.out.println("\nTest 1 - Creating objects:");

        ArrayList<Task> tasks = new ArrayList<Task>();
        tasks.add(new Task("Fix bug", "The program doesn't work", teamMembers.get(0)));
        tasks.add(new Task("Write Main", "The program needs to be tested", teamMembers.get(1), TESTING, HOMEWORK, PROJECT, SCHOOL));
        tasks.add(new Task("CRUD operations", "Work on CRUD", teamMembers.get(2), SCHOOL, HOMEWORK, CREATIVE));
        tasks.add(new Task("Filter tasks", "Work on filter", teamMembers.get(3), PERSONAL));

        for (Task task : tasks) {
            System.out.println(task.toString());
        }

        System.out.println("\nTest 2 - Creating an object with invalid value:");

        Task fakeTask;
        try {
            fakeTask = new Task("Some task", "Work", null);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        try {
            fakeTask = new Task("Some task", "Work", teamMembers.getFirst(), TESTING, HOMEWORK, null, SCHOOL);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTest 3 - Demonstrating getters:");

        System.out.println("Task [" + tasks.getFirst().getTitle() + "] description: " + tasks.getFirst().getDescription());

        System.out.println("\nTest 4 - Demonstrating setters:");

        System.out.println("Before: " + tasks.getFirst().toString());
        tasks.getFirst().setHeadOfTask(teamMembers.get(3));
        System.out.println("After: " + tasks.getFirst().toString());

        System.out.println("\nTest 5 - Setting an invalid value:");

        try {
            tasks.get(1).setDescription(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTest 6 - Changing task status:");

        System.out.println("Before: " + tasks.get(1).toString());
        tasks.get(1).complete();
        System.out.println("After: " + tasks.get(1).toString());

        System.out.println("\nTest 7 - Conform deep copy of categories:");

        ArrayList<TaskCategory> copy = tasks.get(1).getCategories();
        copy.add(OTHER);
        System.out.println("Modified copy: ");
        for (TaskCategory category : copy) {
            System.out.println(category.toString());
        }

        System.out.println("Non-modified copy: ");
        ArrayList<TaskCategory> copy2 = tasks.get(1).getCategories();
        for (TaskCategory category : copy2) {
            System.out.println(category.toString());
        }

        System.out.println("\nClass TaskManager:");

        System.out.println("\nTest 1 - Creating a task:");

        TaskManager manager = new TaskManager();

        Task result = manager.create("Build manager", "Make sure the manager works", teamMembers.getFirst());
        System.out.println(result.toString());

        System.out.println("\nTest 2 - Reading a task:");

        result = manager.read(7);
        System.out.println(result.toString());

        System.out.println("\nTest 3 - Reading a task with invalid ID:");

        try {
            manager.read(50);
        } catch (TaskNotFound e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTest 4 - Updating a task:");

        System.out.println("Before: " + result.toString());
        manager.update(7, "Fix manager", "Find and fix bug in TaskManager");
        System.out.println("After: " + result.toString());

        System.out.println("\nTest 6 - Updating a task with invalid ID:");

        try {
            manager.update(50, "Fix manager", "Find and fix bug in TaskManager");
        } catch (TaskNotFound e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTest 7 - Deleting a task:");

        manager.delete(7);
        System.out.println("After deletion trying to read task 7: ");
        try {
            manager.read(7);
        } catch (TaskNotFound e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nTest 8 - Deleting a task with invalid title:");

        try {
            manager.delete("Invalid title");
        } catch (TaskNotFound e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nClass TaskFilter:");

        System.out.println("\nTest 1 - Filtering a task list by category:");

        System.out.println("Tasks with SCHOOL category:");
        List<Task> resFilter = TaskFilter.filter(tasks, null, SCHOOL, null, null);
        for (Task task : resFilter) {
            System.out.println(task.toString());
        }

        System.out.println("\nTest 2 - Filtering a task list by keyword and headOfTask:");

        System.out.println("Tasks with keyword \"Work\" and headOfTask Samuil category:");
        resFilter = TaskFilter.filter(tasks, null, null, teamMembers.get(3), "Work");
        for (Task task : resFilter) {
            System.out.println(task.toString());
        }

        System.out.println("\n------END OF DEMONSTRATION------");
    }
}