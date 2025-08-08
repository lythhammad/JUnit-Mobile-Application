package myproject.app.appointment;

import java.util.Date;
import java.util.Calendar;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class AppointmentServiceTest {

    private AppointmentService service;
    private Date futureDate;

    @BeforeEach
    public void setUp() {
        service = new AppointmentService();

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, 1);  // Always a future date
        futureDate = calendar.getTime();
    }

    @Test
    public void testAddValidAppointment() {
        Appointment appt = new Appointment("001", futureDate, "Dental");
        service.addAppointment(appt);

        assertEquals(appt, service.getAppointment("001"));
    }

    @Test
    public void testAddDuplicateId() {
        Appointment appt1 = new Appointment("001", futureDate, "Dental");
        Appointment appt2 = new Appointment("001", futureDate, "Eye Exam");

        service.addAppointment(appt1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(appt2);
        });
    }

    @Test
    public void testDeleteAppointment() {
        Appointment appt = new Appointment("002", futureDate, "Surgery");
        service.addAppointment(appt);
        service.deleteAppointment("002");

        assertNull(service.getAppointment("002"));
    }

    @Test
    public void testDeleteNonexistentAppointment() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteAppointment("999");
        });
    }
}
