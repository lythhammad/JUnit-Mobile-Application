package myproject.app.task;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

// Class for unit testing Task class functionality
class TaskTest {

    // Test successful creation of a Task object
    @Test
    void testTaskCreation() {
        Task task = new Task("12345", "Test Task", "This is a test description.");
        assertNotNull(task);
        assertEquals("12345", task.getTaskId());
        assertEquals("Test Task", task.getTaskName());
        assertEquals("This is a test description.", task.getTaskDescription());
    }

    // Test invalid task ID scenarios
    @Test 
    void testInvalidTaskId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Task Name", "Task Description");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Task Name", "Task Description");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Task("", "Task Name", "Task Description");
        });
    }

    // Test invalid task name scenarios in constructor
    @Test
    void testInvalidTaskNameConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", null, "Task Description");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "ThisIsAVeryVeryLongTaskNameIndeed", "Task Description");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "", "Task Description");
        });
    }

    // Test invalid task description scenarios in constructor
    @Test
    void testInvalidTaskDescriptionConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Task Name", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Task Name", "This is a very very very very very very very long task description that exceeds the fifty character limit.");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Task Name", "");
        });
    }

    // Test setting valid and invalid task names
    @Test
    void testSetTaskName() {
        Task task = new Task("1", "Old Name", "Description");
        task.setTaskName("New Name");
        assertEquals("New Name", task.getTaskName());

        assertThrows(IllegalArgumentException.class, () -> {
            task.setTaskName(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            task.setTaskName("ThisNameIsWayTooLongForThisField");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            task.setTaskName("");
        });
    }

    // Test setting valid and invalid task descriptions
    @Test
    void testSetTaskDescription() {
        Task task = new Task("1", "Name", "Old Description");
        task.setTaskDescription("New Description");
        assertEquals("New Description", task.getTaskDescription());

        assertThrows(IllegalArgumentException.class, () -> {
            task.setTaskDescription(null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            task.setTaskDescription("This is a ridiculously long description that definitely exceeds the fifty character limit for the task field, so it should throw an error.");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            task.setTaskDescription("");
        });
    }
}
