package main;

import utils.TaskRepository;

public class TaskTrackerApp {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: <command> [arguments]");
            return;
        }
        
        TaskTrackerApp.credits();
        TaskRepository repository = new TaskRepository("tasks.json");
        String command = args[0];

        switch (command) {
            case "add":
                if (args.length != 2)
                    System.out.println("Usage: add \"<TaskDescription>\"");
                else 
                    repository.addTask(args[1]);
                break;
            case "update":
                if (args.length != 3)
                    System.out.println("Usage: update <id> \"<NewDescription>\"");
                else
                    repository.updateTask(Long.parseLong(args[1]), args[2]);
                break;
            case "delete":
                if (args.length != 2)
                    System.out.println("Usage: delete <id>");
                else
                    repository.deleteTask(Long.parseLong(args[1]));
                break;
            case "mark-in-progress":
            case "mark-done":
            case "mark-todo":
                if (args.length != 2)
                    System.out.println("""
                        Usage: 
                            mark-in-progress <id>
                            mark-done <id>
                            mark-todo <id>
                            """);
                else {
                    String[] parts = command.trim().split("mark-");
                    repository.markTask(parts[1], Long.parseLong(args[1]));
                }
                break;
            case "list":
                if (args.length == 1) {
                    repository.listAllTasks();
                } else if (args.length == 2) {
                    repository.listMarkedTasks(args[1]);
                }
                break;
            case "clear":
                if (args.length != 1)
                    System.out.println("Usage: clear");
                else
                    repository.clear();
                break;
            case "help":
                TaskTrackerApp.help();
                break;
            default:
                System.out.println("Unknown command.");
                TaskTrackerApp.help();
        }
    }

    public static void credits() {
        System.out.println("""
                                            ----    TaskTrackerCLI    ----
                By: Joseph Salloum
                This CLI (Command Line Interface) application was designed to help you manage and track your tasks,
                you can add new tasks, update and delete them, mark them: todo, in-progress, done.
                """);
    }
    public static void help() {
        System.out.println("""
                Commands list:
                    add task -> java -cp out main.TaskTrackerApp add "<description>"
                    update task -> java -cp out main.TaskTrackerApp update <id> "<newDescription>"
                    delete task -> java -cp out main.TaskTrackerApp delete <id>
                    marking a task:
                        in-progress -> java -cp out main.TaskTrackerApp mark-in-progress <id>
                        done -> java -cp out main.TaskTrackerApp mark-done <id>
                        todo -> java -cp out main.TaskTrackerApp mark-todo <id>
                    listing all tasks -> java -cp out main.TaskTrackerApp list
                    listing tasks with specific mark -> java -cp out main.TaskTrackerApp list <mark>
                    clearing task list -> java -cp out main.TaskTrackerApp clear
                """);
    }
}
