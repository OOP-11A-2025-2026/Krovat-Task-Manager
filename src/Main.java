import TaskManager.*;

import java.util.ArrayList;

import static TaskManager.TaskCategory.*;

public class Main {
    public static void main(String[] args) {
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

        System.out.println("\nTest 4 - Creating objects:");

        ArrayList<Task> tasks = new ArrayList<Task>();
        tasks.add(new Task("Fix bug", "The program doesn't work", teamMembers.get(0)));
        tasks.add(new Task("Write Main", "The program needs to be tested", teamMembers.get(1)));
        tasks.add(new Task("CRUD operations", "Work on CRUD", teamMembers.get(2), WORK, HOMEWORK, HOBBY, HOUSEHOLD));
        tasks.add(new Task("Filter tasks", "Work on filter", teamMembers.get(3)));

        for (Task task : tasks) {
            System.out.println(task.toString());
        }
        
    }
}