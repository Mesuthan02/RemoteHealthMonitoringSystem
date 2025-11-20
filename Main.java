/**
 * Entry point of the Remote Health Monitoring System simulation.
 * This class demonstrates the full workflow: a wearable device collects
 * data, the system analyzes the readings, generates an alert if necessary,
 * notifies the doctor, and the doctor responds with recommendations and
 * a follow-up appointment. The Main class illustrates how all components
 * interact to form a functioning object-oriented system.
 */

public class Main {

    public static void main(String[] args) {

        Patient patient = new Patient(1, "Ali Veli", 55, "0500 000 00 00");
        WearableDevice device = new WearableDevice(101, "Smart Suit", patient.getPatientId());
        Doctor doctor = new Doctor(10, "Dr. Tuana", "Cardiology");

        System.out.println("Remote Health Monitoring System Simulation Started\n");

        Measurement measurement = device.collectData(1001);
        device.sendData();
        patient.addMeasurement(measurement);
        measurement.store();

        boolean abnormal = measurement.analyze();

        if (abnormal) {
            Alert alert = new Alert(5001, patient.getPatientId(), "HIGH");
            alert.notifyDoctor(doctor);

            doctor.reviewAlert(alert);

            Recommendation rec = doctor.createRecommendation(alert);
            rec.sendToPatient(patient);

            Appointment appointment = doctor.scheduleAppointment(patient);
        } else {
            System.out.println("All values are normal. No alert generated.");
        }

        patient.viewMeasurements();

        System.out.println("\nSimulation Ended.");
    }
}
