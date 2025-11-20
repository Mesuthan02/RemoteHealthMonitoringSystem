import java.util.ArrayList;
import java.util.List;

/**
 * Represents a patient monitored by the Remote Health Monitoring System.
 * Stores basic personal information and maintains a history of all
 * Measurements associated with the patient. The class also provides
 * methods for viewing measurements and receiving recommendations from doctors.
 */

public class Patient {

    private int patientId;
    private String name;
    private int age;
    private String contactInfo;
    private List<Measurement> measurements = new ArrayList<>();

    public Patient(int patientId, String name, int age, String contactInfo) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.contactInfo = contactInfo;
    }

    public void addMeasurement(Measurement measurement) {
        measurements.add(measurement);
    }

    public void viewMeasurements() {
        System.out.println("\nMeasurements for patient " + name + ":");
        for (Measurement m : measurements) {
            System.out.println("- " + m.getTimestamp() + " (" + m.getVitalSigns().size() + " vital signs)");
        }
    }

    public void viewRecommendation(Recommendation recommendation) {
        System.out.println(">> Recommendation for " + name + ": " + recommendation.getText());
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }
}
