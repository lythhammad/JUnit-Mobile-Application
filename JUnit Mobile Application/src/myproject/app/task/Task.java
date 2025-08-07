package myproject.app.task;

//Class representing a Task with an ID, name, and description
public class Task {

 // Private fields for task attributes
 private final String taskId;
 private String taskName;
 private String taskDescription; 

 // Constructor to initialize a Task with validation
 public Task(String taskId, String taskName, String taskDescription) { 
     if (taskId == null || taskId.length() == 0 || taskId.length() > 10) {
         throw new IllegalArgumentException("Invalid Task ID length must be 10 characters or more."); 
     }

     if (taskName == null || taskName.length() == 0 || taskName.length() > 20) { 
         throw new IllegalArgumentException("Invalid Task Name length must be 20 characters or more.");
     }

     if (taskDescription == null || taskDescription.length() == 0 || taskDescription.length() > 50) {
         throw new IllegalArgumentException("Invalid Task Description length must be 50 characters or more."); 
     }

     this.taskId = taskId;
     this.taskName = taskName;
     this.taskDescription = taskDescription; 
 }

 // Getter for task ID
 public String getTaskId() {
     return taskId;
 }

 // Getter for task name
 public String getTaskName() {
     return taskName;
 }

 // Getter for task description
 public String getTaskDescription() { 
     return taskDescription; 
 }

 // Setter for task name with validation
 public void setTaskName(String taskName) {
     if (taskName == null || taskName.length() == 0 || taskName.length() > 20) {
         throw new IllegalArgumentException("Invalid Task Name length must be 20 characters or more.");
     }
     this.taskName = taskName;
 }

 // Setter for task description with validation
 public void setTaskDescription(String taskDescription) {
     if (taskDescription == null || taskDescription.length() == 0 || taskDescription.length() > 50) { 
         throw new IllegalArgumentException("Invalid Task Description length must be 50 characters or more.");
     }
     this.taskDescription = taskDescription;
 }
}
