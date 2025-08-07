package myproject.app.appointment;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Calendar;
import java.util.Date;

import org.junit.Test;

public class AppointmentTest {

	private Appointment appt;

	public void testValidAppointment() {
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_MONTH, 1); // Future date
		Date futureDate = calendar.getTime();

		assertEquals("123", appt.getAppointmentId()); // ID test
		assertEquals(futureDate, appt.getAppointmentDate()); // Date test
		assertEquals("Checkup", appt.getDescription()); // Description test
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
	public void testInvalidDate() {
		Date pastDate = new Date(System.currentTimeMillis() - 100000); // Past date

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("123", null, "Test");
		});

		assertThrows(IllegalArgumentException.class, () -> {
			new Appointment("123", pastDate, "Test");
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
}
