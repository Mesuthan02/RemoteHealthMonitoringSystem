/**
 * Represents a wearable device assigned to a patient. The device collects
 * multiple vital signs and submits them to the monitoring system.
 * Data collection is simulated through predefined values, illustrating how
 * real sensors would operate in the Remote Health Monitoring System (RHMS).
 */

public class WearableDevice {

    private int deviceId;
    private String type;
    private int ownerId; 

    public WearableDevice(int deviceId, String type, int ownerId) {
        this.deviceId = deviceId;
        this.type = type;
        this.ownerId = ownerId;
    }

    public Measurement collectData(int measurementId) {
        System.out.println("Device " + deviceId + " is collecting data...");
        Measurement measurement = new Measurement(measurementId, ownerId);

        measurement.addVitalSign(new VitalSign("heart_rate", 120, "bpm"));
        measurement.addVitalSign(new VitalSign("blood_pressure_systolic", 160, "mmHg"));
        measurement.addVitalSign(new VitalSign("temperature", 38.5, "C"));

        return measurement;
    }

    public void sendData() {
        System.out.println("Device " + deviceId + " sending data to hospital system...");
    }
}
