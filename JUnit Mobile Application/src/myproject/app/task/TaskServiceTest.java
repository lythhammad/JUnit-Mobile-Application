package myproject.app.task;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Class for unit testing TaskService functionality
class TaskServiceTest {
    // TaskService instance for testing
    private TaskService service; 

    // Setup method to initialize TaskService before each test
    @BeforeEach
    void setUp() {
        service = new TaskService();
    }

    // Test adding a task successfully
    @Test
    void testAddTask() {
        Task task = new Task("1", "Task Alpha", "Description for Alpha");
        service.addTask(task);
        assertNotNull(service.getTask("1"));
        assertEquals("Task Alpha", service.getTask("1").getTaskName());
    }

    // Test adding a task with a duplicate ID
    @Test
    void testAddDuplicateTask() {
        Task task1 = new Task("1", "Task Alpha", "Description Alpha");
        Task task2 = new Task("1", "Task Beta", "Description Beta");
        service.addTask(task1);
        assertThrows(IllegalArgumentException.class, () -> service.addTask(task2));
    }

    // Test adding a null task
    @Test
    void testAddNullTask() {
        assertThrows(IllegalArgumentException.class, () -> service.addTask(null));
    }

    // Test deleting an existing task
    @Test
    void testDeleteExistingTask() {
        Task task = new Task("1", "Task To Delete", "Description");
        service.addTask(task);
        assertNotNull(service.getTask("1"));
        service.deleteTask("1");
        assertNull(service.getTask("1"));
    }

    // Test deleting a non-existent task
    @Test
    void testDeleteNonExistentTask() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask("nonexistentId"));
    }

    // Test deleting with invalid task IDs
    @Test
    void testDeleteTaskInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask(null));
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteTask(""));
    }

    // Test updating a task's name
    @Test
    void testUpdateTaskName() {
        Task task = new Task("1", "Old Name", "Old Description");
        service.addTask(task);
        service.updateTask("1", "New Name", null);
        assertEquals("New Name", service.getTask("1").getTaskName());
        assertEquals("Old Description", service.getTask("1").getTaskDescription());
    }

    // Test updating a task's description
    @Test
    void testUpdateTaskDescription() {
        Task task = new Task("1", "Old Name", "Old Description");
        service.addTask(task);
        service.updateTask("1", null, "New Description");
        assertEquals("Old Name", service.getTask("1").getTaskName());
        assertEquals("New Description", service.getTask("1").getTaskDescription());
    }

    // Test updating both task name and description
    @Test
    void testUpdateTaskNameAndDescription() {
        Task task = new Task("1", "Old Name", "Old Description");
        service.addTask(task);
        service.updateTask("1", "Updated Name", "Updated Description");
        assertEquals("Updated Name", service.getTask("1").getTaskName());
        assertEquals("Updated Description", service.getTask("1").getTaskDescription());
    }

    // Test updating a non-existent task
    @Test
    void testUpdateNonExistentTask() {
        Task task = new Task("1", "Valid Task", "Description");
        service.addTask(task);
        assertThrows(IllegalArgumentException.class, () -> service.updateTask("nonexistentId", "New Name", "New Desc"));
    }

    // Test updating with invalid task IDs
    @Test
    void testUpdateTaskInvalidId() {
        Task task = new Task("1", "Valid Task", "Description");
        service.addTask(task);
        assertThrows(IllegalArgumentException.class, () -> service.updateTask(null, "New Name", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateTask("12345678901", "New Name", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateTask("", "New Name", null));
    }

    // Test updating with invalid name or description values
    @Test
    void testUpdateTaskWithInvalidNewValues() {
        Task task = new Task("1", "Valid Name", "Valid Description");
        service.addTask(task);

        assertThrows(IllegalArgumentException.class, () ->
            service.updateTask("1", "NameThatIsTooLongForThisField", null));

        assertThrows(IllegalArgumentException.class, () ->
            service.updateTask("1", null, "DescriptionThatIsVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryVeryLong"));
    }
}
