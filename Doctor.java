import java.time.LocalDateTime;

/**
 * Represents a doctor responsible for reviewing alerts and managing
 * follow-up actions for patients. The class provides functionality to
 * review alerts, generate medical recommendations, and schedule appointments.
 * Doctors play a central role in responding to abnormal patient data.
 */

public class Doctor {

    private int doctorId;
    private String name;
    private String specialty;

    public Doctor(int doctorId, String name, String specialty) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialty = specialty;
    }

    public void reviewAlert(Alert alert) {
        System.out.println("Doctor " + name + " is reviewing alert " + alert.getAlertId()
                + " for patient " + alert.getPatientId());
    }

    public Recommendation createRecommendation(Alert alert) {
        String text = "Reduce salt intake, monitor blood pressure twice daily, and follow up.";
        System.out.println("Doctor " + name + " created a recommendation.");
        return new Recommendation(1, text);
    }

    public Appointment scheduleAppointment(Patient patient) {
        Appointment appointment = new Appointment(
                1,
                LocalDateTime.now().plusDays(1),
                "Near East University Hospital"
        );
        appointment.confirm();
        return appointment;
    }

    public String getName() {
        return name;
    }
}
