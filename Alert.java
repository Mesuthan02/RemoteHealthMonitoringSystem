import java.time.LocalDateTime;

/**
 * Represents an alert generated when abnormal health metrics are detected.
 * Each Alert includes a patient ID, a creation timestamp, a priority level,
 * and a notification method to forward the alert to the responsible doctor.
 * Alerts serve as the main trigger for doctor intervention within the system.
 */

public class Alert {

    private int alertId;
    private LocalDateTime createdAt;
    private String status;  
    private String priority; 
    private int patientId;

    public Alert(int alertId, int patientId, String priority) {
        this.alertId = alertId;
        this.patientId = patientId;
        this.priority = priority;
        this.status = "NEW";
        this.createdAt = LocalDateTime.now();
    }

    public void notifyDoctor(Doctor doctor) {
        System.out.println("\n[ALERT] Notifying doctor " + doctor.getName()
                + " about patient " + patientId
                + " (priority: " + priority + ")");
    }

    public int getAlertId() {
        return alertId;
    }

    public int getPatientId() {
        return patientId;
    }
}
