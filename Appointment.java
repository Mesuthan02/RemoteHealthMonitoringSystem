import java.time.LocalDateTime;

/**
 * Represents a scheduled follow-up appointment for a patient.
 * Appointments include the date, location, and current status
 * (e.g., scheduled or cancelled). They are typically created by doctors
 * after reviewing an alert in the Remote Health Monitoring System.
 */

public class Appointment {

    private int appointmentId;
    private LocalDateTime dateTime;
    private String location;
    private String status; 

    public Appointment(int appointmentId, LocalDateTime dateTime, String location) {
        this.appointmentId = appointmentId;
        this.dateTime = dateTime;
        this.location = location;
        this.status = "SCHEDULED";
    }

    public void confirm() {
        System.out.println("Appointment " + appointmentId + " confirmed at "
                + dateTime + " in " + location);
    }

    public void cancel() {
        status = "CANCELLED";
        System.out.println("Appointment " + appointmentId + " cancelled.");
    }
}
