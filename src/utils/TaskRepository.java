package utils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import core.Status;
import core.Task;
import exceptions.StorageInitializationException;
import exceptions.TaskNotFoundException;
import jsonParser.JsonParser;

public class TaskRepository {
    private List<Task> tasks;
    private Path taskFile;
    private long globalId = 1;

    public TaskRepository(String fileName){
        tasks = new ArrayList<>();
        initializeStorage(fileName);
        initializeGlobalId();
    }

                        /*  Initializing Methods  */

    private void initializeStorage(String fileName) throws StorageInitializationException{
        try {
            Path taskDir = Files.createDirectories(Path.of("./filesrepo")).toRealPath();
            this.taskFile = taskDir.resolve(fileName);
            if (!Files.exists(taskFile)) {
                Files.createFile(taskFile);
            }
            else {
                StringBuilder tasksJsonBuilder = new StringBuilder();
                try (Stream<String> lines = Files.lines(this.taskFile)) {
                    lines.forEach(line -> {
                        tasksJsonBuilder.append(line);
                    });
                }
                String tasksJson = tasksJsonBuilder.toString();
                Task[] tasksArray = JsonParser.fromJson(tasksJson, Task[].class);
                tasks = new ArrayList<>(Arrays.asList(tasksArray));
            }
        } catch (IOException e) {
            throw new StorageInitializationException("I/O error while initializing storage", e);
        } catch (SecurityException e){
            throw new StorageInitializationException("Permission denied while accessing storage", e);
        }
    }
    private void initializeGlobalId(){
        if (!tasks.isEmpty()){
            globalId = tasks.getLast().getId() + 1;
        }
    }

                        /*  Another Private Methods  */

    private void modifyFile() throws IOException{
        try (BufferedWriter writer = Files.newBufferedWriter(taskFile, StandardCharsets.UTF_8, StandardOpenOption.TRUNCATE_EXISTING)){
            String tasksJson = JsonParser.toJson(tasks);
            writer.write(tasksJson);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

                        /*  Commands Methods  */

    public void addTask(String description){
        Task temp = new Task(description, globalId++);
        try {
            tasks.add(temp);
            modifyFile();
            System.out.println("Task added successfully (ID: " + temp.getId() + ")");
        } catch (IOException e){
            System.err.println("An error occured while writing the task: " + e.getMessage());
        }
    }
    public void updateTask(long taskId, String newDescription){
        try {
            tasks.stream()
                .filter(t -> t.getId() == taskId)
                .findFirst()    //Returns Optional<Task>
                .ifPresentOrElse(task -> {
                    String oldDescription = task.getDescription();
                    task.setDescription(newDescription);
                    try {
                        modifyFile();
                        System.out.println("Task updated successfully.");
                    } catch (IOException e){
                        task.setDescription(oldDescription);
                        throw new RuntimeException("Failed to save changes.", e);
                    }
                }, () -> {
                    throw new TaskNotFoundException("Couldn\'t find a task with the provided id.");
                });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteTask(long taskId){
        boolean removed = tasks.removeIf(task -> task.getId() == taskId);
        if (!removed)
            throw new TaskNotFoundException("Couldn\'t find a task with the provided id.");
        try {
            modifyFile();
            System.out.println("Task deleted successfully.");
        } catch (Exception e){
            e.printStackTrace();
        }
    }
    public void markTask(String newStatus, long taskId){
        try {
            Status s = switch (newStatus){
                case "in-progress" -> Status.INPROGRESS;
                case "done" -> Status.DONE;
                case "todo" -> Status.TODO;
                default -> throw new IllegalArgumentException("No such status available.");
            };
            tasks.stream()
                .filter(t -> t.getId() == taskId)
                .findFirst()
                .ifPresentOrElse(task -> {
                    Status previousStatus = task.getStatus();
                    task.setStatus(s);
                    try {
                        modifyFile();
                        System.out.println("Task status updated successfully.");
                    } catch (IOException e){
                        task.setStatus(previousStatus);
                        throw new RuntimeException("Failed to save changes.", e);
                    }
                }, () -> {
                    throw new TaskNotFoundException("Couldn\'t find task with the provided id.");
                });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void listAllTasks(){
        if (tasks.isEmpty()){
            System.out.println("The task list is empty!");
            return;
        }
        System.out.println("\t\t\t    ----    Found "
            + tasks.size()
            + ((tasks.size() != 1) ? " tasks    ----" : " task    ----"));
        tasks.forEach(Task::printInfo);
    }
    public void listMarkedTasks(String status){
        if (tasks.isEmpty()){
            System.out.println("The task list is empty!");
            return;
        }

        List<Task> filteredTasks = tasks.stream()
            .filter(task -> task.getStatus().compareString().toLowerCase().equals(status))
            .collect(Collectors.toList());
    
        if (filteredTasks.isEmpty()) {
            System.out.println("No tasks found with status: " + status);
            return;
        }
    
        System.out.println("\t\t\t    ----    Found "
            + filteredTasks.size()
            + ((filteredTasks.size() != 1) ? " tasks    ----" : " task    ----"));
        filteredTasks.forEach(Task::printInfo);
    }
    public void clear(){
        if (tasks.isEmpty()){
            System.out.println("\t\t\t    ----    Task list is already empty    ----\n");
            return;
        }

        try {
            Files.delete(taskFile);            
            tasks.clear();
            System.out.println("\t\t\t    ----    Task list is now empty    ----\n");
        } catch (Exception e) {
            System.out.println("Couldn\'t clear tasks list.");
            e.printStackTrace();
        }
    }
}
