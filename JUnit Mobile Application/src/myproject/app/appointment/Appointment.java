package myproject.app.appointment;

import java.util.Date;

public class Appointment {
	private final String appointmentId;// ID is final, cannot be changed after creation
	private Date appointmentDate; // Date of the appointment (must not be in the past)
	private String description; // Description of the appointment

	// Constructor with validation
	public Appointment(String appointmentId, Date appointmentDate, String description) {
		if (appointmentId == null || appointmentId.length() > 10) { // ID must not be null and max 10 characters
			throw new IllegalArgumentException("Invalid appointment ID");
		}

		if (appointmentDate == null || appointmentDate.before(new Date())) {// Date must not be null or in the past
			throw new IllegalArgumentException("Appointment date cannot be in the past or null");
		}

		if (description == null || description.length() > 50) { // Description must not be null and max 50 characters
			throw new IllegalArgumentException("Invalid description");
		}

		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentDate;
		this.description = description;
	}

	public String getAppointmentId() { // Getter for ID (no setter — ID is final)
		return appointmentId;
	}

	public Date getAppointmentDate() { // Getter for date
		return appointmentDate;
	}

	public String getDescription() { // Getter for description
		return description;
	}

	public void setAppointmentDate(Date appointmentDate) { // Setter for date with validation
		if (appointmentDate == null || appointmentDate.before(new Date())) {
			throw new IllegalArgumentException("Appointment date cannot be in the past or null");
		}
		this.appointmentDate = appointmentDate;
	}

	public void setDescription(String description) { // Setter for description with validation
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException("Invalid description");
		}
		this.description = description;
	}
}
