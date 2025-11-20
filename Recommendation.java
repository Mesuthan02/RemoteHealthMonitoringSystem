import java.time.LocalDateTime;

/**
 * Represents a medical recommendation written by a doctor in response
 * to an alert. Recommendations contain text-based advice and a timestamp,
 * and they can be forwarded directly to the associated patient. 
 */

public class Recommendation {

    private int recommendationId;
    private String text;
    private LocalDateTime createdAt;

    public Recommendation(int recommendationId, String text) {
        this.recommendationId = recommendationId;
        this.text = text;
        this.createdAt = LocalDateTime.now();
    }

    public void sendToPatient(Patient patient) {
        System.out.println("Sending recommendation to patient " + patient.getName());
        patient.viewRecommendation(this);
    }

    public String getText() {
        return text;
    }
}
