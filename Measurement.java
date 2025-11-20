import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a set of vital signs recorded at a specific moment for a patient.
 * A Measurement contains multiple VitalSign objects, a timestamp, and
 * the patient ID it belongs to. The class includes methods to store the
 * measurement and to analyze whether any of the included vital signs
 * indicate abnormal health conditions.
 */

public class Measurement {

    private int measurementId;
    private LocalDateTime timestamp;
    private int patientId;
    private List<VitalSign> vitalSigns = new ArrayList<>();

    public Measurement(int measurementId, int patientId) {
        this.measurementId = measurementId;
        this.patientId = patientId;
        this.timestamp = LocalDateTime.now();
    }

    public void addVitalSign(VitalSign vitalSign) {
        vitalSigns.add(vitalSign);
    }

    public boolean analyze() {
        for (VitalSign vs : vitalSigns) {
            if (vs.isAbnormal()) {
                return true;
            }
        }
        return false;
    }

    public void store() {
        System.out.println("Measurement stored for patient " + patientId);
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public List<VitalSign> getVitalSigns() {
        return vitalSigns;
    }

    public int getPatientId() {
        return patientId;
    }
}
