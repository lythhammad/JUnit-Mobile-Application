package myproject.app.appointment;

import java.util.HashMap;
import java.util.Map;  

public class AppointmentService {
	private Map<String, Appointment> appointments = new HashMap<>(); // Stores appointments by ID

	public void addAppointment(Appointment appointment) {
		if (appointment == null) { // Appointment object must not be null
			throw new IllegalArgumentException("Appointment cannot be null");
		}
		String id = appointment.getAppointmentId();
		if (appointments.containsKey(id)) { // ID must be unique
			throw new IllegalArgumentException("Appointment ID already exists");
		}
		appointments.put(id, appointment); // Add to map
	}

	public void deleteAppointment(String appointmentId) {
		if (appointmentId == null || !appointments.containsKey(appointmentId)) {
			throw new IllegalArgumentException("Appointment ID not found"); // ID must exist to delete
		}
		appointments.remove(appointmentId); // Remove from map
	}

	public Appointment getAppointment(String appointmentId) {
		return appointments.get(appointmentId); // Optional: get appointment by ID
	}
}
