package myproject.app.task;

import java.util.ArrayList;
import java.util.List;

// Class to manage a collection of Task objects
public class TaskService {
    // List to store Task objects
    private final List<Task> taskList = new ArrayList<>();

    // Method to add a new task to the list
    public void addTask(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null.");
        }
        for (Task existingTask : taskList) {
            if (existingTask.getTaskId().equals(task.getTaskId())) {
                throw new IllegalArgumentException("Task with this ID already exists.");
            }
        }
        taskList.add(task);
    } 

    // Method to delete a task by its ID
    public void deleteTask(String taskId) {
        if (taskId == null || taskId.length() > 10 || taskId.isEmpty()) { 
            throw new IllegalArgumentException("Invalid task ID for deletion.");
        }
        boolean removed = taskList.removeIf(task -> task.getTaskId().equals(taskId));
        if (!removed) {
            throw new IllegalArgumentException("Task not found for deletion.");
        }
    }

    // Method to update a task's name and/or description
    public void updateTask(String taskId, String newName, String newDescription) {
        if (taskId == null || taskId.length() > 10 || taskId.isEmpty()) { 
            throw new IllegalArgumentException("Invalid task ID for update.");
        }

        Task taskToUpdate = null;
        for (Task task : taskList) {
            if (task.getTaskId().equals(taskId)) {
                taskToUpdate = task;
                break;
            }
        }

        if (taskToUpdate == null) {
            throw new IllegalArgumentException("Task not found for update.");
        }

        if (newName != null) {
            taskToUpdate.setTaskName(newName); 
        }
        if (newDescription != null) {
            taskToUpdate.setTaskDescription(newDescription); 
        }
    }

    // Method to retrieve a task by its ID
    public Task getTask(String taskId) {
        for (Task task : taskList) {
            if (task.getTaskId().equals(taskId)) {
                return task;
            }
        }
        return null; 
    }
}