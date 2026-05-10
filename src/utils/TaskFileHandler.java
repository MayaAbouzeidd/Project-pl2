package utils;

import model.Task;

import java.io.*;
import java.util.*;

public class TaskFileHandler {

    public static void saveTask(Task task) {
        try {
            FileWriter writer = new FileWriter("data/tasks.txt", true);
            writer.write(
                    task.getTaskId() + "," +
                    task.getTitle() + "," +
                    task.getDescription() + "," +
                    task.getStatus() + "," +
                    task.getPriority() + "," +
                    task.getAssignedEmployee() + "\n"
            );
            writer.close();
            System.out.println("Task saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving task.");
        }
    }

    public static void readTasks() {
        try {
            File file = new File("data/tasks.txt");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String data = reader.nextLine();
                if (!data.trim().isEmpty()) System.out.println(data);
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Tasks file not found.");
        }
    }

    public static List<Task> loadAllTasks() {
        List<Task> tasks = new ArrayList<>();
        try {
            File file = new File("data/tasks.txt");
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String data = reader.nextLine().trim();
                if (data.isEmpty()) continue;
                String[] parts = data.split(",");
                if (parts.length == 6) {
                    Task task = new Task(
                            Integer.parseInt(parts[0]),
                            parts[1],
                            parts[2],
                            parts[3],
                            parts[4],
                            parts[5]
                    );
                    tasks.add(task);
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Tasks file not found.");
        }
        return tasks;
    }

    public static int countTasks() {
        return loadAllTasks().size();
    }

    public static int countByStatus(String status) {
        int count = 0;
        for (Task t : loadAllTasks()) {
            if (t.getStatus().equalsIgnoreCase(status)) count++;
        }
        return count;
    }
}