package myproject.app.appointment;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Calendar;
import java.util.Date;

import org.junit.Test;

public class AppointmentTest {

	@Test
	public void testValidAppointment() {
	    Calendar calendar = Calendar.getInstance();
	    calendar.add(Calendar.DAY_OF_MONTH, 1); // Future date
	    Date futureDate = calendar.getTime();

	    Appointment appt = new Appointment("123", futureDate, "Checkup");

	    assertEquals("123", appt.getAppointmentId()); 
	    assertEquals(futureDate, appt.getAppointmentDate());
	    assertEquals("Checkup", appt.getDescription());
	}


	@Test
	public void testInvalidId() {
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_MONTH, 1);
		Date futureDate = calendar.getTime();

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment(null, futureDate, "Test");
		});

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("12345678901", futureDate, "Test"); // Too long ID
		});
	}


	@Test
	public void testInvalidDescription() {
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_MONTH, 1);
		Date futureDate = calendar.getTime();

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("123", futureDate, null);
		});
 
		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("123", futureDate, "A".repeat(51)); // Too long description
		});
	}
	
	@Test
	public void testSettersWithValidData() {
	    Calendar calendar = Calendar.getInstance();
	    calendar.add(Calendar.DAY_OF_MONTH, 1);
	    Date initialDate = calendar.getTime();

	    Appointment appt = new Appointment("999", initialDate, "Initial");

	    // Change to new valid date
	    calendar.add(Calendar.DAY_OF_MONTH, 1);
	    Date newDate = calendar.getTime();
	    appt.setAppointmentDate(newDate);
	    assertEquals(newDate, appt.getAppointmentDate());

	    // Change to new valid description
	    String newDescription = "Updated Description";
	    appt.setDescription(newDescription);
	    assertEquals(newDescription, appt.getDescription());
	}

}
