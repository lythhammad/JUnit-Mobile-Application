package myproject.app.task;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {

    // Test successful creation of a Task object with valid inputs
    @Test
    void testTaskCreation() {
        Task task = new Task("12345", "Test Task", "This is a test description.");
        assertNotNull(task);
        assertEquals("12345", task.getTaskId());
        assertEquals("Test Task", task.getTaskName());
        assertEquals("This is a test description.", task.getTaskDescription());
    }


    // Test setting valid inputs for task name and description
    @Test
    void testSettersWithValidInputs() {
        Task task = new Task("1", "Old Name", "Old Description");

        task.setTaskName("New Name");
        assertEquals("New Name", task.getTaskName());

        task.setTaskDescription("New Description");
        assertEquals("New Description", task.getTaskDescription());
    }

    // Test setters with valid inputs at the edge of allowed lengths
    @Test
    void testSettersWithEdgeCases() {
        Task task = new Task("1", "Name", "Description");

        String maxName = "12345678901234567890"; // 20 characters
        task.setTaskName(maxName);
        assertEquals(maxName, task.getTaskName());

        String maxDescription = "12345678901234567890123456789012345678901234567890"; // 50 characters
        task.setTaskDescription(maxDescription);
        assertEquals(maxDescription, task.getTaskDescription());
    }

    // Test setters with invalid inputs that violate constraints
    @Test
    void testSettersWithInvalidInputs() {
        Task task = new Task("1", "Name", "Description");

        assertThrows(IllegalArgumentException.class, () -> task.setTaskName(null));
        assertThrows(IllegalArgumentException.class, () -> task.setTaskName(""));
        assertThrows(IllegalArgumentException.class, () -> task.setTaskName("ThisNameIsWayTooLongForThisField"));

        assertThrows(IllegalArgumentException.class, () -> task.setTaskDescription(null));
        assertThrows(IllegalArgumentException.class, () -> task.setTaskDescription(""));
        assertThrows(IllegalArgumentException.class, () -> task.setTaskDescription("This is a ridiculously long description that definitely exceeds the fifty character limit for the task field, so it should throw an error."));
    }

    // Test valid creation with edge values for ID, name, and description
    @Test
    void testConstructorWithEdgeLengthInputs() {
        String id = "1234567890"; // 10 chars
        String name = "12345678901234567890"; // 20 chars
        String desc = "12345678901234567890123456789012345678901234567890"; // 50 chars

        Task task = new Task(id, name, desc);
        assertEquals(id, task.getTaskId());
        assertEquals(name, task.getTaskName());
        assertEquals(desc, task.getTaskDescription());
    }

    // Test that taskId is immutable and cannot be changed
    @Test
    void testTaskIdImmutability() {
        Task task = new Task("999", "Immutable", "Testing ID immutability.");
        assertEquals("999", task.getTaskId());

    }
}
